package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class OverLengthStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OverLengthStrategy[] $VALUES;
    public static final OverLengthStrategy ALLHIDE;
    public static final OverLengthStrategy ALL_SHOW;
    public static final OverLengthStrategy FIXED_WIDTH_ALL_SHOW;
    public static final OverLengthStrategy HIDE;
    public static final OverLengthStrategy SCALE;
    public static final OverLengthStrategy SCALE_LOWEST_PRIORITY;
    public static final OverLengthStrategy TRUNCATE;
    public final int strategy;

    public static EnumEntries<OverLengthStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public static OverLengthStrategy[] values() {
        return (OverLengthStrategy[]) $VALUES.clone();
    }

    static {
        OverLengthStrategy overLengthStrategy = new OverLengthStrategy("SCALE", 0, 1);
        SCALE = overLengthStrategy;
        OverLengthStrategy overLengthStrategy2 = new OverLengthStrategy("HIDE", 1, 2);
        HIDE = overLengthStrategy2;
        OverLengthStrategy overLengthStrategy3 = new OverLengthStrategy("SCALE_LOWEST_PRIORITY", 2, 3);
        SCALE_LOWEST_PRIORITY = overLengthStrategy3;
        OverLengthStrategy overLengthStrategy4 = new OverLengthStrategy("TRUNCATE", 3, 4);
        TRUNCATE = overLengthStrategy4;
        OverLengthStrategy overLengthStrategy5 = new OverLengthStrategy("ALLHIDE", 4, 5);
        ALLHIDE = overLengthStrategy5;
        OverLengthStrategy overLengthStrategy6 = new OverLengthStrategy("ALL_SHOW", 5, 6);
        ALL_SHOW = overLengthStrategy6;
        OverLengthStrategy overLengthStrategy7 = new OverLengthStrategy("FIXED_WIDTH_ALL_SHOW", 6, 7);
        FIXED_WIDTH_ALL_SHOW = overLengthStrategy7;
        OverLengthStrategy[] overLengthStrategyArr = {overLengthStrategy, overLengthStrategy2, overLengthStrategy3, overLengthStrategy4, overLengthStrategy5, overLengthStrategy6, overLengthStrategy7};
        $VALUES = overLengthStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(overLengthStrategyArr);
    }

    public static OverLengthStrategy valueOf(String str) {
        return (OverLengthStrategy) Enum.valueOf(OverLengthStrategy.class, str);
    }

    public OverLengthStrategy(String str, int i, int i2) {
        this.strategy = i2;
    }
}
