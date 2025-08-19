package com.bytedance.android.ec.model.live.ligo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class DynamicType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicType[] $VALUES;
    public static final DynamicType LYNX;
    public static final DynamicType NATIVE;
    public static final DynamicType UNKNOWN;
    public final int value;

    public static EnumEntries<DynamicType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DynamicType[] values() {
        return (DynamicType[]) $VALUES.clone();
    }

    static {
        DynamicType dynamicType = new DynamicType("UNKNOWN", 0, -1);
        UNKNOWN = dynamicType;
        DynamicType dynamicType2 = new DynamicType("LYNX", 1, 1);
        LYNX = dynamicType2;
        DynamicType dynamicType3 = new DynamicType("NATIVE", 2, 2);
        NATIVE = dynamicType3;
        DynamicType[] dynamicTypeArr = {dynamicType, dynamicType2, dynamicType3};
        $VALUES = dynamicTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicTypeArr);
    }

    public static DynamicType valueOf(String str) {
        return (DynamicType) Enum.valueOf(DynamicType.class, str);
    }

    public DynamicType(String str, int i, int i2) {
        this.value = i2;
    }
}
