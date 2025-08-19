package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PriceDescriptionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PriceDescriptionType[] $VALUES;

    @SerializedName("3")
    public static final PriceDescriptionType EXCLUSIVE;

    @SerializedName("2")
    public static final PriceDescriptionType REGULAR_PRICE;

    @SerializedName(ProfileManager.VERSION)
    public static final PriceDescriptionType TEXT;

    public static EnumEntries<PriceDescriptionType> getEntries() {
        return $ENTRIES;
    }

    public static PriceDescriptionType[] values() {
        return (PriceDescriptionType[]) $VALUES.clone();
    }

    static {
        PriceDescriptionType priceDescriptionType = new PriceDescriptionType("TEXT", 0);
        TEXT = priceDescriptionType;
        PriceDescriptionType priceDescriptionType2 = new PriceDescriptionType("REGULAR_PRICE", 1);
        REGULAR_PRICE = priceDescriptionType2;
        PriceDescriptionType priceDescriptionType3 = new PriceDescriptionType("EXCLUSIVE", 2);
        EXCLUSIVE = priceDescriptionType3;
        PriceDescriptionType[] priceDescriptionTypeArr = {priceDescriptionType, priceDescriptionType2, priceDescriptionType3};
        $VALUES = priceDescriptionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(priceDescriptionTypeArr);
    }

    public static PriceDescriptionType valueOf(String str) {
        return (PriceDescriptionType) Enum.valueOf(PriceDescriptionType.class, str);
    }

    public PriceDescriptionType(String str, int i) {
    }
}
