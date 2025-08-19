package com.bytedance.android.live.revenue.platform.container.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class CenterServiceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CenterServiceType[] $VALUES;
    public static final CenterServiceType ALL_SERVICE;
    public static final CenterServiceType BUSINESS_SERVICE;
    public static final CenterServiceType CENTER_SERVICE;
    public static final CenterServiceType PRE_CENTER_SERVICE;

    public static EnumEntries<CenterServiceType> getEntries() {
        return $ENTRIES;
    }

    public static CenterServiceType[] values() {
        return (CenterServiceType[]) $VALUES.clone();
    }

    static {
        CenterServiceType centerServiceType = new CenterServiceType("PRE_CENTER_SERVICE", 0);
        PRE_CENTER_SERVICE = centerServiceType;
        CenterServiceType centerServiceType2 = new CenterServiceType("CENTER_SERVICE", 1);
        CENTER_SERVICE = centerServiceType2;
        CenterServiceType centerServiceType3 = new CenterServiceType("BUSINESS_SERVICE", 2);
        BUSINESS_SERVICE = centerServiceType3;
        CenterServiceType centerServiceType4 = new CenterServiceType("ALL_SERVICE", 3);
        ALL_SERVICE = centerServiceType4;
        CenterServiceType[] centerServiceTypeArr = {centerServiceType, centerServiceType2, centerServiceType3, centerServiceType4};
        $VALUES = centerServiceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(centerServiceTypeArr);
    }

    public static CenterServiceType valueOf(String str) {
        return (CenterServiceType) Enum.valueOf(CenterServiceType.class, str);
    }

    public CenterServiceType(String str, int i) {
    }
}
