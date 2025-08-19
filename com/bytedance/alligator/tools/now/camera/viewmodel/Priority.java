package com.bytedance.alligator.tools.now.camera.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class Priority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Priority[] $VALUES;
    public static final Priority HIGHEST;
    public static final Priority LOWEST;
    public static final Priority NORMAL;

    public static EnumEntries<Priority> getEntries() {
        return $ENTRIES;
    }

    public static Priority[] values() {
        return (Priority[]) $VALUES.clone();
    }

    static {
        Priority priority = new Priority("HIGHEST", 0);
        HIGHEST = priority;
        Priority priority2 = new Priority("NORMAL", 1);
        NORMAL = priority2;
        Priority priority3 = new Priority("LOWEST", 2);
        LOWEST = priority3;
        Priority[] priorityArr = {priority, priority2, priority3};
        $VALUES = priorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(priorityArr);
    }

    public static Priority valueOf(String str) {
        return (Priority) Enum.valueOf(Priority.class, str);
    }

    public Priority(String str, int i) {
    }
}
