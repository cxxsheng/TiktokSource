package com.bytedance.android.ec.store.common.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class BubbleShowStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BubbleShowStrategy[] $VALUES;
    public static final BubbleShowStrategy ALL_ONCE;
    public static final BubbleShowStrategy ONE_BY_ONE;
    public static final BubbleShowStrategy ONLY_ONE_ONCE;

    public static EnumEntries<BubbleShowStrategy> getEntries() {
        return $ENTRIES;
    }

    public static BubbleShowStrategy[] values() {
        return (BubbleShowStrategy[]) $VALUES.clone();
    }

    static {
        BubbleShowStrategy bubbleShowStrategy = new BubbleShowStrategy("ONLY_ONE_ONCE", 0);
        ONLY_ONE_ONCE = bubbleShowStrategy;
        BubbleShowStrategy bubbleShowStrategy2 = new BubbleShowStrategy("ALL_ONCE", 1);
        ALL_ONCE = bubbleShowStrategy2;
        BubbleShowStrategy bubbleShowStrategy3 = new BubbleShowStrategy("ONE_BY_ONE", 2);
        ONE_BY_ONE = bubbleShowStrategy3;
        BubbleShowStrategy[] bubbleShowStrategyArr = {bubbleShowStrategy, bubbleShowStrategy2, bubbleShowStrategy3};
        $VALUES = bubbleShowStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bubbleShowStrategyArr);
    }

    public static BubbleShowStrategy valueOf(String str) {
        return (BubbleShowStrategy) Enum.valueOf(BubbleShowStrategy.class, str);
    }

    public BubbleShowStrategy(String str, int i) {
    }
}
