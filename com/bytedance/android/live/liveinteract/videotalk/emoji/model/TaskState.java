package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class TaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskState[] $VALUES;
    public static final TaskState CANCEL;
    public static final TaskState COMPLETE;
    public static final TaskState START;

    public static EnumEntries<TaskState> getEntries() {
        return $ENTRIES;
    }

    public static TaskState[] values() {
        return (TaskState[]) $VALUES.clone();
    }

    static {
        TaskState taskState = new TaskState("START", 0);
        START = taskState;
        TaskState taskState2 = new TaskState("COMPLETE", 1);
        COMPLETE = taskState2;
        TaskState taskState3 = new TaskState("CANCEL", 2);
        CANCEL = taskState3;
        TaskState[] taskStateArr = {taskState, taskState2, taskState3};
        $VALUES = taskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskStateArr);
    }

    public static TaskState valueOf(String str) {
        return (TaskState) Enum.valueOf(TaskState.class, str);
    }

    public TaskState(String str, int i) {
    }
}
