package com.bytedance.android.live.recharge.platform.core.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TaskGoldRewardReqFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskGoldRewardReqFrom[] $VALUES;
    public static final TaskGoldRewardReqFrom ExchangePopup;
    public static final TaskGoldRewardReqFrom GoldToolBar;
    public static final TaskGoldRewardReqFrom ReqFromUndefine;
    public final int value;

    public static EnumEntries<TaskGoldRewardReqFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TaskGoldRewardReqFrom[] values() {
        return (TaskGoldRewardReqFrom[]) $VALUES.clone();
    }

    static {
        TaskGoldRewardReqFrom taskGoldRewardReqFrom = new TaskGoldRewardReqFrom("ReqFromUndefine", 0, 0);
        ReqFromUndefine = taskGoldRewardReqFrom;
        TaskGoldRewardReqFrom taskGoldRewardReqFrom2 = new TaskGoldRewardReqFrom("GoldToolBar", 1, 1);
        GoldToolBar = taskGoldRewardReqFrom2;
        TaskGoldRewardReqFrom taskGoldRewardReqFrom3 = new TaskGoldRewardReqFrom("ExchangePopup", 2, 2);
        ExchangePopup = taskGoldRewardReqFrom3;
        TaskGoldRewardReqFrom[] taskGoldRewardReqFromArr = {taskGoldRewardReqFrom, taskGoldRewardReqFrom2, taskGoldRewardReqFrom3};
        $VALUES = taskGoldRewardReqFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskGoldRewardReqFromArr);
    }

    public static TaskGoldRewardReqFrom valueOf(String str) {
        return (TaskGoldRewardReqFrom) Enum.valueOf(TaskGoldRewardReqFrom.class, str);
    }

    public TaskGoldRewardReqFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
