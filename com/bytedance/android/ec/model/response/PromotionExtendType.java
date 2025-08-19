package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PromotionExtendType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionExtendType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final PromotionExtendType COMBINATION;

    @SerializedName("3")
    public static final PromotionExtendType GENERAL_BANNER;

    @SerializedName("2")
    public static final PromotionExtendType GIVEN;

    public static EnumEntries<PromotionExtendType> getEntries() {
        return $ENTRIES;
    }

    public static PromotionExtendType[] values() {
        return (PromotionExtendType[]) $VALUES.clone();
    }

    static {
        PromotionExtendType promotionExtendType = new PromotionExtendType("COMBINATION", 0);
        COMBINATION = promotionExtendType;
        PromotionExtendType promotionExtendType2 = new PromotionExtendType("GIVEN", 1);
        GIVEN = promotionExtendType2;
        PromotionExtendType promotionExtendType3 = new PromotionExtendType("GENERAL_BANNER", 2);
        GENERAL_BANNER = promotionExtendType3;
        PromotionExtendType[] promotionExtendTypeArr = {promotionExtendType, promotionExtendType2, promotionExtendType3};
        $VALUES = promotionExtendTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionExtendTypeArr);
    }

    public static PromotionExtendType valueOf(String str) {
        return (PromotionExtendType) Enum.valueOf(PromotionExtendType.class, str);
    }

    public PromotionExtendType(String str, int i) {
    }
}
