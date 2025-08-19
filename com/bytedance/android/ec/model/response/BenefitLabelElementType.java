package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class BenefitLabelElementType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BenefitLabelElementType[] $VALUES;

    @SerializedName("3")
    public static final BenefitLabelElementType COUNT_DOWN;

    @SerializedName("2")
    public static final BenefitLabelElementType IMAGE;

    @SerializedName(ProfileManager.VERSION)
    public static final BenefitLabelElementType TEXT;

    public static EnumEntries<BenefitLabelElementType> getEntries() {
        return $ENTRIES;
    }

    public static BenefitLabelElementType[] values() {
        return (BenefitLabelElementType[]) $VALUES.clone();
    }

    static {
        BenefitLabelElementType benefitLabelElementType = new BenefitLabelElementType("TEXT", 0);
        TEXT = benefitLabelElementType;
        BenefitLabelElementType benefitLabelElementType2 = new BenefitLabelElementType("IMAGE", 1);
        IMAGE = benefitLabelElementType2;
        BenefitLabelElementType benefitLabelElementType3 = new BenefitLabelElementType("COUNT_DOWN", 2);
        COUNT_DOWN = benefitLabelElementType3;
        BenefitLabelElementType[] benefitLabelElementTypeArr = {benefitLabelElementType, benefitLabelElementType2, benefitLabelElementType3};
        $VALUES = benefitLabelElementTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(benefitLabelElementTypeArr);
    }

    public static BenefitLabelElementType valueOf(String str) {
        return (BenefitLabelElementType) Enum.valueOf(BenefitLabelElementType.class, str);
    }

    public BenefitLabelElementType(String str, int i) {
    }
}
