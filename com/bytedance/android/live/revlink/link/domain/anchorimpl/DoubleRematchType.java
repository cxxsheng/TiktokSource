package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class DoubleRematchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DoubleRematchType[] $VALUES;
    public static final DoubleRematchType Anchor;
    public static final DoubleRematchType Guest;
    public static final DoubleRematchType None;

    public static EnumEntries<DoubleRematchType> getEntries() {
        return $ENTRIES;
    }

    public static DoubleRematchType[] values() {
        return (DoubleRematchType[]) $VALUES.clone();
    }

    static {
        DoubleRematchType doubleRematchType = new DoubleRematchType("None", 0);
        None = doubleRematchType;
        DoubleRematchType doubleRematchType2 = new DoubleRematchType("Anchor", 1);
        Anchor = doubleRematchType2;
        DoubleRematchType doubleRematchType3 = new DoubleRematchType("Guest", 2);
        Guest = doubleRematchType3;
        DoubleRematchType[] doubleRematchTypeArr = {doubleRematchType, doubleRematchType2, doubleRematchType3};
        $VALUES = doubleRematchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(doubleRematchTypeArr);
    }

    public static DoubleRematchType valueOf(String str) {
        return (DoubleRematchType) Enum.valueOf(DoubleRematchType.class, str);
    }

    public DoubleRematchType(String str, int i) {
    }
}
