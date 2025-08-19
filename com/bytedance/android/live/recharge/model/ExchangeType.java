package com.bytedance.android.live.recharge.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ExchangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExchangeType[] $VALUES;
    public static final ExchangeType EXCHANGE_TYPE_BARRAGE;
    public static final ExchangeType EXCHANGE_TYPE_FANS;
    public static final ExchangeType EXCHANGE_TYPE_FANS_SEND_GIFT;
    public static final ExchangeType EXCHANGE_TYPE_FAST_GIFT;
    public static final ExchangeType EXCHANGE_TYPE_GIFT;
    public static final ExchangeType EXCHANGE_TYPE_GIFT_GUIDE;
    public static final ExchangeType EXCHANGE_TYPE_LOTTERY;
    public static final ExchangeType EXCHANGE_TYPE_LOTTERY_JOIN_FANS;
    public static final ExchangeType EXCHANGE_TYPE_RED_PACKET;

    public static EnumEntries<ExchangeType> getEntries() {
        return $ENTRIES;
    }

    public static ExchangeType[] values() {
        return (ExchangeType[]) $VALUES.clone();
    }

    static {
        ExchangeType exchangeType = new ExchangeType("EXCHANGE_TYPE_GIFT", 0);
        EXCHANGE_TYPE_GIFT = exchangeType;
        ExchangeType exchangeType2 = new ExchangeType("EXCHANGE_TYPE_FAST_GIFT", 1);
        EXCHANGE_TYPE_FAST_GIFT = exchangeType2;
        ExchangeType exchangeType3 = new ExchangeType("EXCHANGE_TYPE_GIFT_GUIDE", 2);
        EXCHANGE_TYPE_GIFT_GUIDE = exchangeType3;
        ExchangeType exchangeType4 = new ExchangeType("EXCHANGE_TYPE_FANS", 3);
        EXCHANGE_TYPE_FANS = exchangeType4;
        ExchangeType exchangeType5 = new ExchangeType("EXCHANGE_TYPE_RED_PACKET", 4);
        EXCHANGE_TYPE_RED_PACKET = exchangeType5;
        ExchangeType exchangeType6 = new ExchangeType("EXCHANGE_TYPE_LOTTERY", 5);
        EXCHANGE_TYPE_LOTTERY = exchangeType6;
        ExchangeType exchangeType7 = new ExchangeType("EXCHANGE_TYPE_BARRAGE", 6);
        EXCHANGE_TYPE_BARRAGE = exchangeType7;
        ExchangeType exchangeType8 = new ExchangeType("EXCHANGE_TYPE_LOTTERY_JOIN_FANS", 7);
        EXCHANGE_TYPE_LOTTERY_JOIN_FANS = exchangeType8;
        ExchangeType exchangeType9 = new ExchangeType("EXCHANGE_TYPE_FANS_SEND_GIFT", 8);
        EXCHANGE_TYPE_FANS_SEND_GIFT = exchangeType9;
        ExchangeType[] exchangeTypeArr = {exchangeType, exchangeType2, exchangeType3, exchangeType4, exchangeType5, exchangeType6, exchangeType7, exchangeType8, exchangeType9};
        $VALUES = exchangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exchangeTypeArr);
    }

    public static ExchangeType valueOf(String str) {
        return (ExchangeType) Enum.valueOf(ExchangeType.class, str);
    }

    public ExchangeType(String str, int i) {
    }
}
