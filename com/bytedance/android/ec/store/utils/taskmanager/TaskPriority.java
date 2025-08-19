package com.bytedance.android.ec.store.utils.taskmanager;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TaskPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskPriority[] $VALUES;
    public static final TaskPriority AFTER_FIRST_SCREEN;
    public static final TaskPriority AFTER_FIRST_SCREEN_IDLE;
    public static final TaskPriority DO_EVERYTHING;
    public static final TaskPriority RIGHT_NOW;
    public final int value;

    public static EnumEntries<TaskPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TaskPriority[] values() {
        return (TaskPriority[]) $VALUES.clone();
    }

    static {
        TaskPriority taskPriority = new TaskPriority("RIGHT_NOW", 0, 0);
        RIGHT_NOW = taskPriority;
        TaskPriority taskPriority2 = new TaskPriority("AFTER_FIRST_SCREEN", 1, 1);
        AFTER_FIRST_SCREEN = taskPriority2;
        TaskPriority taskPriority3 = new TaskPriority("AFTER_FIRST_SCREEN_IDLE", 2, 2);
        AFTER_FIRST_SCREEN_IDLE = taskPriority3;
        TaskPriority taskPriority4 = new TaskPriority("DO_EVERYTHING", 3, UserPublishActiveness.INVALID_VALUE);
        DO_EVERYTHING = taskPriority4;
        TaskPriority[] taskPriorityArr = {taskPriority, taskPriority2, taskPriority3, taskPriority4};
        $VALUES = taskPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskPriorityArr);
    }

    public static TaskPriority valueOf(String str) {
        return (TaskPriority) Enum.valueOf(TaskPriority.class, str);
    }

    public TaskPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
