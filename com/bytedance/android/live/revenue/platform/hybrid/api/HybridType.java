package com.bytedance.android.live.revenue.platform.hybrid.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class HybridType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HybridType[] $VALUES;
    public static final HybridType H5;
    public static final HybridType LYNX;

    public static EnumEntries<HybridType> getEntries() {
        return $ENTRIES;
    }

    public static HybridType[] values() {
        return (HybridType[]) $VALUES.clone();
    }

    static {
        HybridType hybridType = new HybridType("H5", 0);
        H5 = hybridType;
        HybridType hybridType2 = new HybridType("LYNX", 1);
        LYNX = hybridType2;
        HybridType[] hybridTypeArr = {hybridType, hybridType2};
        $VALUES = hybridTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hybridTypeArr);
    }

    public static HybridType valueOf(String str) {
        return (HybridType) Enum.valueOf(HybridType.class, str);
    }

    public HybridType(String str, int i) {
    }
}
