package com.example.fragmentmvvmexample.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.fragmentmvvmexample.model.User

class HomeViewModel : ViewModel() {

    private val _user = MutableLiveData(User("Sunil", 99))
    val user: LiveData<User> = _user
}