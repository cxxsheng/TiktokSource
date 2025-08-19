package com.bytedance.android.live.broadcast.api.stable;

import X.C1456000nsp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class TaskLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TaskLevel[] $VALUES;
    public static final C1456000nsp Companion;
    public static final TaskLevel P0;
    public static final TaskLevel P1;
    public static final TaskLevel P2;
    public static final TaskLevel P3;
    public static final TaskLevel P_UNKNOWN;
    public static final Lazy<List<TaskLevel>> aboveP1$delegate;
    public static final Lazy<List<TaskLevel>> aboveP2$delegate;
    public static final Lazy<List<TaskLevel>> aboveP3$delegate;
    public static final Lazy<List<TaskLevel>> levelAll$delegate;
    public static final Lazy<List<List<TaskLevel>>> levelList$delegate;
    public final int level;

    public static EnumEntries<TaskLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static TaskLevel[] values() {
        return (TaskLevel[]) $VALUES.clone();
    }

    static {
        TaskLevel taskLevel = new TaskLevel("P_UNKNOWN", 0, -999);
        P_UNKNOWN = taskLevel;
        TaskLevel taskLevel2 = new TaskLevel("P0", 1, 0);
        P0 = taskLevel2;
        TaskLevel taskLevel3 = new TaskLevel("P1", 2, 1);
        P1 = taskLevel3;
        TaskLevel taskLevel4 = new TaskLevel("P2", 3, 2);
        P2 = taskLevel4;
        TaskLevel taskLevel5 = new TaskLevel("P3", 4, 3);
        P3 = taskLevel5;
        TaskLevel[] taskLevelArr = {taskLevel, taskLevel2, taskLevel3, taskLevel4, taskLevel5};
        $VALUES = taskLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(taskLevelArr);
        Companion = new C1456000nsp();
        levelList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(95));
        levelAll$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(94));
        aboveP1$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(91));
        aboveP2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(92));
        aboveP3$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(93));
    }

    public static TaskLevel valueOf(String str) {
        return (TaskLevel) Enum.valueOf(TaskLevel.class, str);
    }

    public TaskLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
