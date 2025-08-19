package com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CleanStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CleanStrategy[] $VALUES;
    public static final CleanStrategy NONE;
    public static final CleanStrategy REMOVE_VIEWS;
    public static final CleanStrategy REMOVE_WRAP_VIEW;

    public static EnumEntries<CleanStrategy> getEntries() {
        return $ENTRIES;
    }

    public static CleanStrategy[] values() {
        return (CleanStrategy[]) $VALUES.clone();
    }

    static {
        CleanStrategy cleanStrategy = new CleanStrategy("NONE", 0);
        NONE = cleanStrategy;
        CleanStrategy cleanStrategy2 = new CleanStrategy("REMOVE_VIEWS", 1);
        REMOVE_VIEWS = cleanStrategy2;
        CleanStrategy cleanStrategy3 = new CleanStrategy("REMOVE_WRAP_VIEW", 2);
        REMOVE_WRAP_VIEW = cleanStrategy3;
        CleanStrategy[] cleanStrategyArr = {cleanStrategy, cleanStrategy2, cleanStrategy3};
        $VALUES = cleanStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cleanStrategyArr);
    }

    public static CleanStrategy valueOf(String str) {
        return (CleanStrategy) Enum.valueOf(CleanStrategy.class, str);
    }

    public CleanStrategy(String str, int i) {
    }
}
