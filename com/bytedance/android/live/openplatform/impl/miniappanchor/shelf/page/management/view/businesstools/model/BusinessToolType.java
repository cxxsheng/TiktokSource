package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class BusinessToolType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BusinessToolType[] $VALUES;
    public static final BusinessToolType Coupon;
    public static final BusinessToolType PrivateMsg;

    public static EnumEntries<BusinessToolType> getEntries() {
        return $ENTRIES;
    }

    public static BusinessToolType[] values() {
        return (BusinessToolType[]) $VALUES.clone();
    }

    static {
        BusinessToolType businessToolType = new BusinessToolType("Coupon", 0);
        Coupon = businessToolType;
        BusinessToolType businessToolType2 = new BusinessToolType("PrivateMsg", 1);
        PrivateMsg = businessToolType2;
        BusinessToolType[] businessToolTypeArr = {businessToolType, businessToolType2};
        $VALUES = businessToolTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessToolTypeArr);
    }

    public static BusinessToolType valueOf(String str) {
        return (BusinessToolType) Enum.valueOf(BusinessToolType.class, str);
    }

    public BusinessToolType(String str, int i) {
    }
}
