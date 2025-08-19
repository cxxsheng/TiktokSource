package com.bytedance.android.live.broadcast.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class IndicatorTitleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IndicatorTitleType[] $VALUES;
    public static final IndicatorTitleType LEFT_TITLE;
    public static final IndicatorTitleType RIGHT_TITLE;
    public final int index;

    public static EnumEntries<IndicatorTitleType> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static IndicatorTitleType[] values() {
        return (IndicatorTitleType[]) $VALUES.clone();
    }

    static {
        IndicatorTitleType indicatorTitleType = new IndicatorTitleType("LEFT_TITLE", 0, 0);
        LEFT_TITLE = indicatorTitleType;
        IndicatorTitleType indicatorTitleType2 = new IndicatorTitleType("RIGHT_TITLE", 1, 1);
        RIGHT_TITLE = indicatorTitleType2;
        IndicatorTitleType[] indicatorTitleTypeArr = {indicatorTitleType, indicatorTitleType2};
        $VALUES = indicatorTitleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(indicatorTitleTypeArr);
    }

    public static IndicatorTitleType valueOf(String str) {
        return (IndicatorTitleType) Enum.valueOf(IndicatorTitleType.class, str);
    }

    public IndicatorTitleType(String str, int i, int i2) {
        this.index = i2;
    }
}
