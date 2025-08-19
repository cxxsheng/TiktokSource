package com.bytedance.android.livesdk.arch.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TaskId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskId[] $VALUES;
    public static final TaskId CheckShow;
    public static final TaskId HandleBehavior;
    public static final TaskId LoadContent;
    public static final TaskId LogRecord;
    public static final TaskId MarkOnCreate;
    public static final TaskId MarkOnDestroy;
    public static final TaskId MarkOnStart;
    public static final TaskId PreloadContent;
    public static final TaskId Record;
    public static final TaskId SlotPk;
    public static final TaskId WakeUp;
    public final String desc;

    public static EnumEntries<TaskId> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static TaskId[] values() {
        return (TaskId[]) $VALUES.clone();
    }

    static {
        TaskId taskId = new TaskId("MarkOnCreate", 0, "回调组件onCreate任务");
        MarkOnCreate = taskId;
        TaskId taskId2 = new TaskId("MarkOnStart", 1, "回调组件onStart任务");
        MarkOnStart = taskId2;
        TaskId taskId3 = new TaskId("PreloadContent", 2, "组件内容预加载");
        PreloadContent = taskId3;
        TaskId taskId4 = new TaskId("CheckShow", 3, "检查组件是否可以展示");
        CheckShow = taskId4;
        TaskId taskId5 = new TaskId("SlotPk", 4, "槽位挤占逻辑");
        SlotPk = taskId5;
        TaskId taskId6 = new TaskId("Record", 5, "存档管理");
        Record = taskId6;
        TaskId taskId7 = new TaskId("LogRecord", 6, "打印record列表");
        LogRecord = taskId7;
        TaskId taskId8 = new TaskId("LoadContent", 7, "加载内容");
        LoadContent = taskId8;
        TaskId taskId9 = new TaskId("HandleBehavior", 8, "操作behavior");
        HandleBehavior = taskId9;
        TaskId taskId10 = new TaskId("MarkOnDestroy", 9, "回调组件onDestroy任务");
        MarkOnDestroy = taskId10;
        TaskId taskId11 = new TaskId("WakeUp", 10, "唤醒任务，取出等待队列中的组件展示");
        WakeUp = taskId11;
        TaskId[] taskIdArr = {taskId, taskId2, taskId3, taskId4, taskId5, taskId6, taskId7, taskId8, taskId9, taskId10, taskId11};
        $VALUES = taskIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskIdArr);
    }

    public static TaskId valueOf(String str) {
        return (TaskId) Enum.valueOf(TaskId.class, str);
    }

    public TaskId(String str, int i, String str2) {
        this.desc = str2;
    }
}
