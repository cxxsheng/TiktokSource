package com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ConflictStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConflictStrategy[] $VALUES;
    public static final ConflictStrategy DISCARD;
    public static final ConflictStrategy INTERRUPT;
    public static final ConflictStrategy QUEUE;

    public static EnumEntries<ConflictStrategy> getEntries() {
        return $ENTRIES;
    }

    public static ConflictStrategy[] values() {
        return (ConflictStrategy[]) $VALUES.clone();
    }

    static {
        ConflictStrategy conflictStrategy = new ConflictStrategy("DISCARD", 0);
        DISCARD = conflictStrategy;
        ConflictStrategy conflictStrategy2 = new ConflictStrategy("QUEUE", 1);
        QUEUE = conflictStrategy2;
        ConflictStrategy conflictStrategy3 = new ConflictStrategy("INTERRUPT", 2);
        INTERRUPT = conflictStrategy3;
        ConflictStrategy[] conflictStrategyArr = {conflictStrategy, conflictStrategy2, conflictStrategy3};
        $VALUES = conflictStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(conflictStrategyArr);
    }

    public static ConflictStrategy valueOf(String str) {
        return (ConflictStrategy) Enum.valueOf(ConflictStrategy.class, str);
    }

    public ConflictStrategy(String str, int i) {
    }
}
