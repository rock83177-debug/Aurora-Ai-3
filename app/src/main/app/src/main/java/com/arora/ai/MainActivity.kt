package com.arora.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*
import android.content.Context

class MainActivity : Activity() {

    private val dark = Color.rgb(5, 8, 18)
    private val blue = Color.rgb(40, 145, 255)
    private lateinit var messages: LinearLayout
    private lateinit var input: EditText

    private fun background(color: Int, radius: Float): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
            setStroke(1, Color.rgb(35, 75, 115))
        }
    }

    private fun label(
        text: String,
        size: Float,
        color: Int
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 18, 20, 14)
            setBackgroundColor(dark)
        }

        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
        }

        header.addView(
            label("ARORA", 25f, Color.WHITE),
            LinearLayout.LayoutParams(0, 65, 1f)
        )

        header.addView(label("● ONLINE", 12f, blue))

        root.addView(header)

        val orb = TextView(this).apply {
            text = "✧"
            textSize = 85f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(100, 190, 255))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(12, 48, 90),
                    Color.rgb(5, 12, 30),
                    Color.rgb(20, 65, 110)
                )
            ).apply {
                shape = GradientDrawable.OVAL
                setStroke(2, blue)
            }
            elevation = 18f
        }

        val orbArea = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 18)
        }

        orbArea.addView(orb, LinearLayout.LayoutParams(155, 155))
        root.addView(orbArea)

        root.addView(
            label("Hello, I'm ARORA", 22f, Color.WHITE)
        )

        root.addView(
            label("Your personal AI assistant", 14f,
                Color.LTGRAY)
        )

        val historyScroll = ScrollView(this).apply {
            isFillViewport = true
            setPadding(0, 18, 0, 10)
        }

        messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        historyScroll.addView(messages)

        root.addView(
            historyScroll,
            LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        )

        addMessage("ARORA", "Hello! How can I help you today?")

        val inputRow = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            setPadding(8, 8, 8, 8)
            background = background(
                Color.rgb(17, 27, 43), 35f
            )
        }

        input = EditText(this).apply {
            hint = "Message ARORA..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 15f
            background = null
            singleLine = true
            setPadding(12, 8, 8, 8)
        }

        inputRow.addView(
            input,
            LinearLayout.LayoutParams(0, 55, 1f)
        )

        val send = Button(this).apply {
            text = "SEND"
            setTextColor(Color.WHITE)
            background = background(blue, 30f)
            setOnClickListener {
                val text = input.text.toString().trim()
                if (text.isNotEmpty()) {
                    addMessage("YOU", text)
                    input.text.clear()
                    addMessage("ARORA", "Connect the server to start AI chat.")
                }
            }
        }

        inputRow.addView(send)
        root.addView(inputRow)

        setContentView(root)
    }

    private fun addMessage(who: String, text: String) {
        val message = TextView(this).apply {
            this.text = "$who\n$text"
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(15, 13, 15, 13)
            background = background(
                if (who == "YOU")
                    Color.rgb(20, 50, 85)
                else
                    Color.rgb(19, 29, 45),
                22f
            )
        }

        messages.addView(
            message,
            LinearLayout.LayoutParams(
                -1,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 7, 0, 7)
            }
        )
    }
}
