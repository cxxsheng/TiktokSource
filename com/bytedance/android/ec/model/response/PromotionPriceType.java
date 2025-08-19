package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PromotionPriceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionPriceType[] $VALUES;

    @SerializedName("2")
    public static final PromotionPriceType COUNT_DOWN;

    @SerializedName(ProfileManager.VERSION)
    public static final PromotionPriceType SHOW_PRICE;

    @SerializedName("3")
    public static final PromotionPriceType SHOW_TEXT;

    public static EnumEntries<PromotionPriceType> getEntries() {
        return $ENTRIES;
    }

    public static PromotionPriceType[] values() {
        return (PromotionPriceType[]) $VALUES.clone();
    }

    static {
        PromotionPriceType promotionPriceType = new PromotionPriceType("SHOW_PRICE", 0);
        SHOW_PRICE = promotionPriceType;
        PromotionPriceType promotionPriceType2 = new PromotionPriceType("COUNT_DOWN", 1);
        COUNT_DOWN = promotionPriceType2;
        PromotionPriceType promotionPriceType3 = new PromotionPriceType("SHOW_TEXT", 2);
        SHOW_TEXT = promotionPriceType3;
        PromotionPriceType[] promotionPriceTypeArr = {promotionPriceType, promotionPriceType2, promotionPriceType3};
        $VALUES = promotionPriceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionPriceTypeArr);
    }

    public static PromotionPriceType valueOf(String str) {
        return (PromotionPriceType) Enum.valueOf(PromotionPriceType.class, str);
    }

    public PromotionPriceType(String str, int i) {
    }
}
