package com.example.nexus

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)


        findViewById<Button>(R.id.button).setOnClickListener {
            val intent = Intent(this, ThirdActivity::class.java)
            startActivity(intent)
        }


        findViewById<Button>(R.id.button78).setOnClickListener {
            val intent = Intent(this, FourthActivity::class.java)
            startActivity(intent)
        }


        findViewById<Button>(R.id.button79).setOnClickListener {
            val intent = Intent(this, FiveActivity::class.java)
            startActivity(intent)
        }
        findViewById<Button>(R.id.button89).setOnClickListener {
            val intent = Intent(this, SixActivity::class.java)
            startActivity(intent)
        }
    }
}



