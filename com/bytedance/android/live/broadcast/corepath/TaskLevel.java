package com.bytedance.android.live.broadcast.corepath;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TaskLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskLevel[] $VALUES;
    public static final TaskLevel Normal;
    public static final TaskLevel System;

    public static EnumEntries<TaskLevel> getEntries() {
        return $ENTRIES;
    }

    public static TaskLevel[] values() {
        return (TaskLevel[]) $VALUES.clone();
    }

    static {
        TaskLevel taskLevel = new TaskLevel("System", 0);
        System = taskLevel;
        TaskLevel taskLevel2 = new TaskLevel("Normal", 1);
        Normal = taskLevel2;
        TaskLevel[] taskLevelArr = {taskLevel, taskLevel2};
        $VALUES = taskLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskLevelArr);
    }

    public static TaskLevel valueOf(String str) {
        return (TaskLevel) Enum.valueOf(TaskLevel.class, str);
    }

    public TaskLevel(String str, int i) {
    }
}
