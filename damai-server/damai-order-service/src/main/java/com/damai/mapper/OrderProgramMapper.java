package com.damai.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.damai.entity.OrderProgram;

public interface OrderProgramMapper extends BaseMapper<OrderProgram> {
    
    /**
     * 真实删除订单节目数据
     * @return 结果
     * */
    Integer relDelOrderProgram();
}
