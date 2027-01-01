
package com.suzukiairline.captain

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*
import android.os.Handler
import android.os.Looper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {

    private val gold = Color.rgb(218, 177, 105)
    private val white = Color.WHITE
    private val muted = Color.rgb(155, 155, 155)
    private val bg = Color.rgb(9, 11, 15)
    private lateinit var clock: TextView

    private val handler = Handler(Looper.getMainLooper())

    private val updateClock = object : Runnable {
        override fun run() {
            if (::clock.isInitialized) {
                clock.text = SimpleDateFormat(
                    "hh:mm a",
                    Locale.getDefault()
                ).format(Date())
            }
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY

        showSplash()
        handler.post(updateClock)
    }

    private fun panel(color: Int, radius: Float = 20f): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
            setStroke(1, Color.rgb(91, 72, 45))
        }
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }
    }
private fun showSplash() {
    val root = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER
        setBackgroundColor(Color.rgb(5, 7, 11))
    }

    root.addView(text("✦", 65f, gold, true))
    root.addView(text("SUZUKI AIRLINE", 32f, gold, true))
    root.addView(text(
        "CAPTAIN'S EDITION • ALTO 2021",
        12f, muted
    ))

    root.addView(text(
        "WELCOME ABOARD",
        18f, white, true
    ))

    root.addView(text(
        "CAPTAIN TALHA",
        30f, gold, true
    ))

    root.addView(text(
        "YOUR JOURNEY. YOUR COMMAND.",
        11f, muted
    ))

    setContentView(root)

    handler.postDelayed({
        showDashboard()
    }, 3500)
}


    private fun showDashboard() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(20, 14, 20, 12)
        }

        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            orientation = LinearLayout.HORIZONTAL
        }

        val brand = text("✦  SUZUKI AIRLINE", 22f, gold, true)
        header.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))

        clock = text("--:--", 25f, white, true)
        header.addView(clock)

        root.addView(header)

        val subtitle = text(
            "CAPTAIN'S EDITION     •     ALTO 2021",
            10f, muted, true
        )
        subtitle.setPadding(4, 5, 0, 14)
        root.addView(subtitle)

        val welcome = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = panel(Color.rgb(22, 23, 26), 24f)
            setPadding(16, 20, 16, 20)
        }

        welcome.addView(text(
            "WELCOME ABOARD",
            13f, gold, true
        ))

        val captain = text(
            "CAPTAIN TALHA",
            30f, white, true
        )
        captain.setPadding(0, 8, 0, 5)
        welcome.addView(captain)

        welcome.addView(text(
            "YOUR JOURNEY. YOUR COMMAND.",
            10f, muted
        ))

        root.addView(welcome, LinearLayout.LayoutParams(
            -1, 0, 1.1f
        ).apply {
            bottomMargin = 12
        })

        val stats = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        val info = listOf(
            "LOCATION" to "GPS READY",
            "VEHICLE" to "ALTO 2021",
            "SYSTEM" to "ONLINE"
        )

        info.forEach { item ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                background = panel(Color.rgb(19, 21, 25))
                setPadding(5, 12, 5, 12)
            }

            card.addView(text(item.first, 9f, muted, true))
            card.addView(text(item.second, 12f, gold, true))

            stats.addView(card, LinearLayout.LayoutParams(
                0, -1, 1f
            ).apply {
                marginEnd = 8
            })
        }

        root.addView(stats, LinearLayout.LayoutParams(-1, 65).apply {
            bottomMargin = 12
        })

        val shortcuts = listOf(
            "NAVIGATION", "MUSIC", "BLUETOOTH",
            "RADIO", "VEHICLE", "SETTINGS"
        )

        val grid = GridLayout(this).apply {
            columnCount = 3
        }

        shortcuts.forEach { name ->
            val button = TextView(this).apply {
                text = "◆\n$name"
                textSize = 12f
                gravity = Gravity.CENTER
                setTextColor(gold)
                background = panel(Color.rgb(23, 24, 28))
                setPadding(5, 12, 5, 12)
                setOnClickListener {
    if (name == "MUSIC") {
        showMusic()
    } else {
        Toast.makeText(
            this@MainActivity,
            "$name selected",
            Toast.LENGTH_SHORT
        ).show()
    }
}
                }
            }

            grid.addView(button, GridLayout.LayoutParams().apply {
                width = 0
                height = 0
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                rowSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(3, 3, 3, 3)
            })
        }

        root.addView(grid, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))

        val footer = text(
            "SUZUKI AIRLINE   •   CAPTAIN'S PRIVATE COCKPIT",
            9f, muted
        )
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, 12, 0, 0)
        root.addView(footer)

        setContentView(root)
    }

    override fun onDestroy() {
        handler.removeCallbacks(updateClock)
        super.onDestroy()
    }

private fun showMusic() {
    val root = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER
        setPadding(25, 20, 25, 20)
        setBackgroundColor(bg)
    }

    root.addView(text("SUZUKI AIRLINE", 24f, gold, true))
    root.addView(text("ENTERTAINMENT", 12f, muted))

    val cover = TextView(this).apply {
        text = "♫"
        textSize = 100f
        gravity = Gravity.CENTER
        setTextColor(gold)
        background = panel(Color.rgb(25, 23, 20), 30f)
    }

    root.addView(cover, LinearLayout.LayoutParams(220, 160).apply {
        setMargins(0, 25, 0, 20)
    })

    root.addView(text("NOW PLAYING", 12f, muted, true))
    root.addView(text("Your Music", 28f, white, true))
    root.addView(text("Choose music from your device", 13f, gold))

    val back = Button(this).apply {
        text = "BACK TO COCKPIT"
        setOnClickListener { showDashboard() }
    }

    root.addView(back)
    setContentView(root)
}
}
