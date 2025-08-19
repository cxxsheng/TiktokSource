package com.bytedance.android.live.recharge.exchange.trace;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ExchangeTraceGiftSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExchangeTraceGiftSource[] $VALUES;
    public static final ExchangeTraceGiftSource EXCHANGE_SOURCE_FANS_CLUB;
    public static final ExchangeTraceGiftSource EXCHANGE_SOURCE_FANS_CLUB_SEND_GIFT;
    public static final ExchangeTraceGiftSource EXCHANGE_SOURCE_LOTTERY;
    public static final ExchangeTraceGiftSource EXCHANGE_SOURCE_LOTTERY_FANS_CLUB;
    public static final ExchangeTraceGiftSource EXCHANGE_SOURCE_OTHER;
    public static final ExchangeTraceGiftSource EXCHANGE_SOURCE_RED_PACKET;
    public final String value;

    public static EnumEntries<ExchangeTraceGiftSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ExchangeTraceGiftSource[] values() {
        return (ExchangeTraceGiftSource[]) $VALUES.clone();
    }

    static {
        ExchangeTraceGiftSource exchangeTraceGiftSource = new ExchangeTraceGiftSource("EXCHANGE_SOURCE_FANS_CLUB", 0, "fans_club");
        EXCHANGE_SOURCE_FANS_CLUB = exchangeTraceGiftSource;
        ExchangeTraceGiftSource exchangeTraceGiftSource2 = new ExchangeTraceGiftSource("EXCHANGE_SOURCE_RED_PACKET", 1, "red_packet");
        EXCHANGE_SOURCE_RED_PACKET = exchangeTraceGiftSource2;
        ExchangeTraceGiftSource exchangeTraceGiftSource3 = new ExchangeTraceGiftSource("EXCHANGE_SOURCE_LOTTERY", 2, "lottery");
        EXCHANGE_SOURCE_LOTTERY = exchangeTraceGiftSource3;
        ExchangeTraceGiftSource exchangeTraceGiftSource4 = new ExchangeTraceGiftSource("EXCHANGE_SOURCE_FANS_CLUB_SEND_GIFT", 3, "fans_club_send_gift");
        EXCHANGE_SOURCE_FANS_CLUB_SEND_GIFT = exchangeTraceGiftSource4;
        ExchangeTraceGiftSource exchangeTraceGiftSource5 = new ExchangeTraceGiftSource("EXCHANGE_SOURCE_LOTTERY_FANS_CLUB", 4, "lottery_fans_club");
        EXCHANGE_SOURCE_LOTTERY_FANS_CLUB = exchangeTraceGiftSource5;
        ExchangeTraceGiftSource exchangeTraceGiftSource6 = new ExchangeTraceGiftSource("EXCHANGE_SOURCE_OTHER", 5, "other");
        EXCHANGE_SOURCE_OTHER = exchangeTraceGiftSource6;
        ExchangeTraceGiftSource[] exchangeTraceGiftSourceArr = {exchangeTraceGiftSource, exchangeTraceGiftSource2, exchangeTraceGiftSource3, exchangeTraceGiftSource4, exchangeTraceGiftSource5, exchangeTraceGiftSource6};
        $VALUES = exchangeTraceGiftSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exchangeTraceGiftSourceArr);
    }

    public static ExchangeTraceGiftSource valueOf(String str) {
        return (ExchangeTraceGiftSource) Enum.valueOf(ExchangeTraceGiftSource.class, str);
    }

    public ExchangeTraceGiftSource(String str, int i, String str2) {
        this.value = str2;
    }
}
