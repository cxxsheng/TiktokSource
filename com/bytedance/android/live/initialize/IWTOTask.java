package com.bytedance.android.live.initialize;

import java.util.List;

/* loaded from: classes37.dex */
public interface IWTOTask {
    boolean cancelable();

    boolean isEffective();

    void run();

    String taskBusinessInfo();

    List<Integer> taskCategoryList();

    WTOExecutePeriod taskExecutePeriod();

    int taskID();

    WTOPriorityType taskPriorityType();

    WTOThreadType taskThreadType();
}
