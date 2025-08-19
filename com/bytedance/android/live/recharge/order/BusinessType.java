package com.bytedance.android.live.recharge.order;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BusinessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BusinessType[] $VALUES;
    public static final BusinessType ExchangeOnly;
    public static final BusinessType Generic;

    public static EnumEntries<BusinessType> getEntries() {
        return $ENTRIES;
    }

    public static BusinessType[] values() {
        return (BusinessType[]) $VALUES.clone();
    }

    static {
        BusinessType businessType = new BusinessType("Generic", 0);
        Generic = businessType;
        BusinessType businessType2 = new BusinessType("ExchangeOnly", 1);
        ExchangeOnly = businessType2;
        BusinessType[] businessTypeArr = {businessType, businessType2};
        $VALUES = businessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessTypeArr);
    }

    public static BusinessType valueOf(String str) {
        return (BusinessType) Enum.valueOf(BusinessType.class, str);
    }

    public BusinessType(String str, int i) {
    }
}
