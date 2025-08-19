package com.bytedance.android.live.browser;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LynxThreadStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxThreadStrategy[] $VALUES;
    public static final LynxThreadStrategy ALL_ON_UI;
    public static final LynxThreadStrategy MOST_ON_TASM;
    public static final LynxThreadStrategy MULTI_THREADS;
    public static final LynxThreadStrategy PART_ON_LAYOUT;

    public static EnumEntries<LynxThreadStrategy> getEntries() {
        return $ENTRIES;
    }

    public static LynxThreadStrategy[] values() {
        return (LynxThreadStrategy[]) $VALUES.clone();
    }

    static {
        LynxThreadStrategy lynxThreadStrategy = new LynxThreadStrategy("ALL_ON_UI", 0);
        ALL_ON_UI = lynxThreadStrategy;
        LynxThreadStrategy lynxThreadStrategy2 = new LynxThreadStrategy("MOST_ON_TASM", 1);
        MOST_ON_TASM = lynxThreadStrategy2;
        LynxThreadStrategy lynxThreadStrategy3 = new LynxThreadStrategy("PART_ON_LAYOUT", 2);
        PART_ON_LAYOUT = lynxThreadStrategy3;
        LynxThreadStrategy lynxThreadStrategy4 = new LynxThreadStrategy("MULTI_THREADS", 3);
        MULTI_THREADS = lynxThreadStrategy4;
        LynxThreadStrategy[] lynxThreadStrategyArr = {lynxThreadStrategy, lynxThreadStrategy2, lynxThreadStrategy3, lynxThreadStrategy4};
        $VALUES = lynxThreadStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxThreadStrategyArr);
    }

    public static LynxThreadStrategy valueOf(String str) {
        return (LynxThreadStrategy) Enum.valueOf(LynxThreadStrategy.class, str);
    }

    public LynxThreadStrategy(String str, int i) {
    }
}
