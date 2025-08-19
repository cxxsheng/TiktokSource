package com.bytedance.android.livesdk.gift.platform.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class GiftPluginType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftPluginType[] $VALUES;
    public static final GiftPluginType DEFAULT;
    public static final GiftPluginType TYPE_AIRDROP_GIFT;
    public static final GiftPluginType TYPE_BANNER;
    public static final GiftPluginType TYPE_BIG_GIFT;
    public static final GiftPluginType TYPE_BLIND_BOX;
    public static final GiftPluginType TYPE_DEFAULT_BANNER;
    public static final GiftPluginType TYPE_DS;
    public static final GiftPluginType TYPE_FAST_GIFT;
    public static final GiftPluginType TYPE_GAME_GIFT;
    public static final GiftPluginType TYPE_GIFT_DOODLE;
    public static final GiftPluginType TYPE_GIFT_RELAY;
    public static final GiftPluginType TYPE_GOODS;
    public static final GiftPluginType TYPE_INTERACT_GIFT;
    public static final GiftPluginType TYPE_LYNX_BANNER;
    public static final GiftPluginType TYPE_MSGBOARD_GIFT;
    public static final GiftPluginType TYPE_PERIOD_CARD;
    public static final GiftPluginType TYPE_PK_PROP;
    public static final GiftPluginType TYPE_POPULAR_BOX;
    public static final GiftPluginType TYPE_PROP_POPULAR_CARD;
    public static final GiftPluginType TYPE_RECHARGE_COUPON;
    public static final GiftPluginType TYPE_RED_PACKET;

    public static EnumEntries<GiftPluginType> getEntries() {
        return $ENTRIES;
    }

    public static GiftPluginType[] values() {
        return (GiftPluginType[]) $VALUES.clone();
    }

    static {
        GiftPluginType giftPluginType = new GiftPluginType("TYPE_BANNER", 0);
        TYPE_BANNER = giftPluginType;
        GiftPluginType giftPluginType2 = new GiftPluginType("TYPE_RED_PACKET", 1);
        TYPE_RED_PACKET = giftPluginType2;
        GiftPluginType giftPluginType3 = new GiftPluginType("TYPE_POPULAR_BOX", 2);
        TYPE_POPULAR_BOX = giftPluginType3;
        GiftPluginType giftPluginType4 = new GiftPluginType("TYPE_GIFT_RELAY", 3);
        TYPE_GIFT_RELAY = giftPluginType4;
        GiftPluginType giftPluginType5 = new GiftPluginType("TYPE_PROP_POPULAR_CARD", 4);
        TYPE_PROP_POPULAR_CARD = giftPluginType5;
        GiftPluginType giftPluginType6 = new GiftPluginType("TYPE_GIFT_DOODLE", 5);
        TYPE_GIFT_DOODLE = giftPluginType6;
        GiftPluginType giftPluginType7 = new GiftPluginType("TYPE_GAME_GIFT", 6);
        TYPE_GAME_GIFT = giftPluginType7;
        GiftPluginType giftPluginType8 = new GiftPluginType("TYPE_BLIND_BOX", 7);
        TYPE_BLIND_BOX = giftPluginType8;
        GiftPluginType giftPluginType9 = new GiftPluginType("TYPE_PERIOD_CARD", 8);
        TYPE_PERIOD_CARD = giftPluginType9;
        GiftPluginType giftPluginType10 = new GiftPluginType("TYPE_DEFAULT_BANNER", 9);
        TYPE_DEFAULT_BANNER = giftPluginType10;
        GiftPluginType giftPluginType11 = new GiftPluginType("TYPE_LYNX_BANNER", 10);
        TYPE_LYNX_BANNER = giftPluginType11;
        GiftPluginType giftPluginType12 = new GiftPluginType("TYPE_FAST_GIFT", 11);
        TYPE_FAST_GIFT = giftPluginType12;
        GiftPluginType giftPluginType13 = new GiftPluginType("TYPE_AIRDROP_GIFT", 12);
        TYPE_AIRDROP_GIFT = giftPluginType13;
        GiftPluginType giftPluginType14 = new GiftPluginType("TYPE_INTERACT_GIFT", 13);
        TYPE_INTERACT_GIFT = giftPluginType14;
        GiftPluginType giftPluginType15 = new GiftPluginType("TYPE_BIG_GIFT", 14);
        TYPE_BIG_GIFT = giftPluginType15;
        GiftPluginType giftPluginType16 = new GiftPluginType("TYPE_MSGBOARD_GIFT", 15);
        TYPE_MSGBOARD_GIFT = giftPluginType16;
        GiftPluginType giftPluginType17 = new GiftPluginType("TYPE_GOODS", 16);
        TYPE_GOODS = giftPluginType17;
        GiftPluginType giftPluginType18 = new GiftPluginType("TYPE_DS", 17);
        TYPE_DS = giftPluginType18;
        GiftPluginType giftPluginType19 = new GiftPluginType("TYPE_PK_PROP", 18);
        TYPE_PK_PROP = giftPluginType19;
        GiftPluginType giftPluginType20 = new GiftPluginType("TYPE_RECHARGE_COUPON", 19);
        TYPE_RECHARGE_COUPON = giftPluginType20;
        GiftPluginType giftPluginType21 = new GiftPluginType("DEFAULT", 20);
        DEFAULT = giftPluginType21;
        GiftPluginType[] giftPluginTypeArr = {giftPluginType, giftPluginType2, giftPluginType3, giftPluginType4, giftPluginType5, giftPluginType6, giftPluginType7, giftPluginType8, giftPluginType9, giftPluginType10, giftPluginType11, giftPluginType12, giftPluginType13, giftPluginType14, giftPluginType15, giftPluginType16, giftPluginType17, giftPluginType18, giftPluginType19, giftPluginType20, giftPluginType21};
        $VALUES = giftPluginTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftPluginTypeArr);
    }

    public static GiftPluginType valueOf(String str) {
        return (GiftPluginType) Enum.valueOf(GiftPluginType.class, str);
    }

    public GiftPluginType(String str, int i) {
    }
}
