package com.bytedance.android.live.schema.convert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HybridType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HybridType[] $VALUES;
    public static final HybridType COMMON;
    public static final HybridType H5;
    public static final HybridType Lynx;

    public static EnumEntries<HybridType> getEntries() {
        return $ENTRIES;
    }

    public static HybridType[] values() {
        return (HybridType[]) $VALUES.clone();
    }

    static {
        HybridType hybridType = new HybridType("COMMON", 0);
        COMMON = hybridType;
        HybridType hybridType2 = new HybridType("H5", 1);
        H5 = hybridType2;
        HybridType hybridType3 = new HybridType("Lynx", 2);
        Lynx = hybridType3;
        HybridType[] hybridTypeArr = {hybridType, hybridType2, hybridType3};
        $VALUES = hybridTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hybridTypeArr);
    }

    public static HybridType valueOf(String str) {
        return (HybridType) Enum.valueOf(HybridType.class, str);
    }

    public HybridType(String str, int i) {
    }
}
