package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.mapper.DishMapper;

/*
* 新增菜品和口味
* */
public interface DishService {


    public void saveWithFlavor(DishDTO dishDTO);
}
