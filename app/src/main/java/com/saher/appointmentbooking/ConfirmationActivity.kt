package com.saher.appointmentbooking

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val tvConfirmName = findViewById<TextView>(R.id.tvConfirmName)
        val tvConfirmPhone = findViewById<TextView>(R.id.tvConfirmPhone)
        val tvConfirmEmail = findViewById<TextView>(R.id.tvConfirmEmail)
        val tvConfirmType = findViewById<TextView>(R.id.tvConfirmType)
        val tvConfirmDate = findViewById<TextView>(R.id.tvConfirmDate)
        val tvConfirmTime = findViewById<TextView>(R.id.tvConfirmTime)
        val tvConfirmGender = findViewById<TextView>(R.id.tvConfirmGender)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)

        val name = intent.getStringExtra("NAME") ?: ""
        val phone = intent.getStringExtra("PHONE") ?: ""
        val email = intent.getStringExtra("EMAIL") ?: ""
        val type = intent.getStringExtra("APPT_TYPE") ?: ""
        val date = intent.getStringExtra("DATE") ?: ""
        val time = intent.getStringExtra("TIME") ?: ""
        val gender = intent.getStringExtra("GENDER") ?: ""

        tvConfirmName.text = getString(R.string.name_format, name)
        tvConfirmPhone.text = getString(R.string.phone_format, phone)
        tvConfirmEmail.text = getString(R.string.email_format, email)
        tvConfirmType.text = getString(R.string.type_format, type)
        tvConfirmDate.text = getString(R.string.date_format, date)
        tvConfirmTime.text = getString(R.string.time_format, time)
        tvConfirmGender.text = getString(R.string.gender_format, gender)

        btnBackHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}