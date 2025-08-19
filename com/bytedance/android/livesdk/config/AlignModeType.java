package com.bytedance.android.livesdk.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class AlignModeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlignModeType[] $VALUES;
    public static final AlignModeType BOTTOM_ALIGN;
    public static final AlignModeType HORIZONTAL_CENTER_ALIGN;
    public static final AlignModeType LEFT_ALIGN;
    public static final AlignModeType RIGHT_ALIGN;
    public static final AlignModeType TOP_ALIGN;
    public static final AlignModeType VERTICAL_CENTER_ALIGN;
    public final int value;

    public static EnumEntries<AlignModeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlignModeType[] values() {
        return (AlignModeType[]) $VALUES.clone();
    }

    static {
        AlignModeType alignModeType = new AlignModeType("LEFT_ALIGN", 0, 3);
        LEFT_ALIGN = alignModeType;
        AlignModeType alignModeType2 = new AlignModeType("HORIZONTAL_CENTER_ALIGN", 1, 4);
        HORIZONTAL_CENTER_ALIGN = alignModeType2;
        AlignModeType alignModeType3 = new AlignModeType("RIGHT_ALIGN", 2, 5);
        RIGHT_ALIGN = alignModeType3;
        AlignModeType alignModeType4 = new AlignModeType("TOP_ALIGN", 3, 1);
        TOP_ALIGN = alignModeType4;
        AlignModeType alignModeType5 = new AlignModeType("VERTICAL_CENTER_ALIGN", 4, 4);
        VERTICAL_CENTER_ALIGN = alignModeType5;
        AlignModeType alignModeType6 = new AlignModeType("BOTTOM_ALIGN", 5, 7);
        BOTTOM_ALIGN = alignModeType6;
        AlignModeType[] alignModeTypeArr = {alignModeType, alignModeType2, alignModeType3, alignModeType4, alignModeType5, alignModeType6};
        $VALUES = alignModeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alignModeTypeArr);
    }

    public static AlignModeType valueOf(String str) {
        return (AlignModeType) Enum.valueOf(AlignModeType.class, str);
    }

    public AlignModeType(String str, int i, int i2) {
        this.value = i2;
    }
}
