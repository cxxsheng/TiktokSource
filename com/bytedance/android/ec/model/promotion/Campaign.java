package com.bytedance.android.ec.model.promotion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class Campaign {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Campaign[] $VALUES;
    public static final Campaign AUCTION;
    public static final Campaign BILLION_SUBSIDIES;
    public static final Campaign ENOUGH_CUT;
    public static final Campaign GROUP;
    public static final Campaign LIMIT_BUY;
    public static final Campaign LIMIT_QUANTITY_BUY;
    public static final Campaign MULTI_GROUP_BUY;
    public static final Campaign PLATFORM;
    public static final Campaign PREHEAT;
    public static final Campaign PRE_SALE;
    public static final Campaign SECKILL;
    public static final Campaign SHOP_VIP_PRODUCT;
    public final int raw;

    public static EnumEntries<Campaign> getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }

    public static Campaign[] values() {
        return (Campaign[]) $VALUES.clone();
    }

    static {
        Campaign campaign = new Campaign("SECKILL", 0, 0);
        SECKILL = campaign;
        Campaign campaign2 = new Campaign("GROUP", 1, 1);
        GROUP = campaign2;
        Campaign campaign3 = new Campaign("PRE_SALE", 2, 2);
        PRE_SALE = campaign3;
        Campaign campaign4 = new Campaign("AUCTION", 3, 3);
        AUCTION = campaign4;
        Campaign campaign5 = new Campaign("PREHEAT", 4, 4);
        PREHEAT = campaign5;
        Campaign campaign6 = new Campaign("PLATFORM", 5, 5);
        PLATFORM = campaign6;
        Campaign campaign7 = new Campaign("BILLION_SUBSIDIES", 6, 6);
        BILLION_SUBSIDIES = campaign7;
        Campaign campaign8 = new Campaign("SHOP_VIP_PRODUCT", 7, 7);
        SHOP_VIP_PRODUCT = campaign8;
        Campaign campaign9 = new Campaign("ENOUGH_CUT", 8, 8);
        ENOUGH_CUT = campaign9;
        Campaign campaign10 = new Campaign("LIMIT_BUY", 9, 9);
        LIMIT_BUY = campaign10;
        Campaign campaign11 = new Campaign("LIMIT_QUANTITY_BUY", 10, 10);
        LIMIT_QUANTITY_BUY = campaign11;
        Campaign campaign12 = new Campaign("MULTI_GROUP_BUY", 11, 11);
        MULTI_GROUP_BUY = campaign12;
        Campaign[] campaignArr = {campaign, campaign2, campaign3, campaign4, campaign5, campaign6, campaign7, campaign8, campaign9, campaign10, campaign11, campaign12};
        $VALUES = campaignArr;
        $ENTRIES = EnumEntriesKt.enumEntries(campaignArr);
    }

    public static Campaign valueOf(String str) {
        return (Campaign) Enum.valueOf(Campaign.class, str);
    }

    public Campaign(String str, int i, int i2) {
        this.raw = i2;
    }
}
