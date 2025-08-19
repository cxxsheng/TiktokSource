package com.bytedance.android.ec.store.repository.vo;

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
    public static final OverLengthStrategy DEFAULT;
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
        OverLengthStrategy overLengthStrategy = new OverLengthStrategy("DEFAULT", 0, 0);
        DEFAULT = overLengthStrategy;
        OverLengthStrategy overLengthStrategy2 = new OverLengthStrategy("SCALE", 1, 1);
        SCALE = overLengthStrategy2;
        OverLengthStrategy overLengthStrategy3 = new OverLengthStrategy("HIDE", 2, 2);
        HIDE = overLengthStrategy3;
        OverLengthStrategy overLengthStrategy4 = new OverLengthStrategy("SCALE_LOWEST_PRIORITY", 3, 3);
        SCALE_LOWEST_PRIORITY = overLengthStrategy4;
        OverLengthStrategy overLengthStrategy5 = new OverLengthStrategy("TRUNCATE", 4, 4);
        TRUNCATE = overLengthStrategy5;
        OverLengthStrategy overLengthStrategy6 = new OverLengthStrategy("ALLHIDE", 5, 5);
        ALLHIDE = overLengthStrategy6;
        OverLengthStrategy overLengthStrategy7 = new OverLengthStrategy("ALL_SHOW", 6, 6);
        ALL_SHOW = overLengthStrategy7;
        OverLengthStrategy overLengthStrategy8 = new OverLengthStrategy("FIXED_WIDTH_ALL_SHOW", 7, 7);
        FIXED_WIDTH_ALL_SHOW = overLengthStrategy8;
        OverLengthStrategy[] overLengthStrategyArr = {overLengthStrategy, overLengthStrategy2, overLengthStrategy3, overLengthStrategy4, overLengthStrategy5, overLengthStrategy6, overLengthStrategy7, overLengthStrategy8};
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
