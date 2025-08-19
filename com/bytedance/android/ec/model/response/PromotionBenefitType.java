package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PromotionBenefitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionBenefitType[] $VALUES;

    @SerializedName("3")
    public static final PromotionBenefitType BENEFIT_LABEL;

    @SerializedName("6")
    public static final PromotionBenefitType CUSTOM_TAG;

    @SerializedName(ProfileManager.VERSION)
    public static final PromotionBenefitType ELASTIC_TITLE;

    @SerializedName("4")
    public static final PromotionBenefitType PROGRESS_BAR;

    @SerializedName("2")
    public static final PromotionBenefitType TAG;

    @SerializedName("5")
    public static final PromotionBenefitType TAG_PLATFORM;

    public static EnumEntries<PromotionBenefitType> getEntries() {
        return $ENTRIES;
    }

    public static PromotionBenefitType[] values() {
        return (PromotionBenefitType[]) $VALUES.clone();
    }

    static {
        PromotionBenefitType promotionBenefitType = new PromotionBenefitType("ELASTIC_TITLE", 0);
        ELASTIC_TITLE = promotionBenefitType;
        PromotionBenefitType promotionBenefitType2 = new PromotionBenefitType("TAG", 1);
        TAG = promotionBenefitType2;
        PromotionBenefitType promotionBenefitType3 = new PromotionBenefitType("BENEFIT_LABEL", 2);
        BENEFIT_LABEL = promotionBenefitType3;
        PromotionBenefitType promotionBenefitType4 = new PromotionBenefitType("PROGRESS_BAR", 3);
        PROGRESS_BAR = promotionBenefitType4;
        PromotionBenefitType promotionBenefitType5 = new PromotionBenefitType("TAG_PLATFORM", 4);
        TAG_PLATFORM = promotionBenefitType5;
        PromotionBenefitType promotionBenefitType6 = new PromotionBenefitType("CUSTOM_TAG", 5);
        CUSTOM_TAG = promotionBenefitType6;
        PromotionBenefitType[] promotionBenefitTypeArr = {promotionBenefitType, promotionBenefitType2, promotionBenefitType3, promotionBenefitType4, promotionBenefitType5, promotionBenefitType6};
        $VALUES = promotionBenefitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionBenefitTypeArr);
    }

    public static PromotionBenefitType valueOf(String str) {
        return (PromotionBenefitType) Enum.valueOf(PromotionBenefitType.class, str);
    }

    public PromotionBenefitType(String str, int i) {
    }
}
