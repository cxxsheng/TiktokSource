package com.bytedance.android.livesdk.gamesticker.hok.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskState[] $VALUES;
    public static final TaskState CREATE;
    public static final TaskState END;
    public static final TaskState START;

    public static EnumEntries<TaskState> getEntries() {
        return $ENTRIES;
    }

    public static TaskState[] values() {
        return (TaskState[]) $VALUES.clone();
    }

    static {
        TaskState taskState = new TaskState("CREATE", 0);
        CREATE = taskState;
        TaskState taskState2 = new TaskState("START", 1);
        START = taskState2;
        TaskState taskState3 = new TaskState("END", 2);
        END = taskState3;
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
