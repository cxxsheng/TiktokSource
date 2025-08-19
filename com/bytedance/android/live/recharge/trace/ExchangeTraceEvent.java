package com.bytedance.android.live.recharge.trace;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ExchangeTraceEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExchangeTraceEvent[] $VALUES;
    public static final ExchangeTraceEvent CLIENT_RECHARGE;
    public static final ExchangeTraceEvent DIAMOND_AUTO_EXCHANGE;
    public static final ExchangeTraceEvent DIAMOND_EXCHANGE;
    public static final ExchangeTraceEvent INCOME_EXCHANGE_SUCCESS;
    public final String eventType;

    public static EnumEntries<ExchangeTraceEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public static ExchangeTraceEvent[] values() {
        return (ExchangeTraceEvent[]) $VALUES.clone();
    }

    static {
        ExchangeTraceEvent exchangeTraceEvent = new ExchangeTraceEvent("DIAMOND_AUTO_EXCHANGE", 0, "diamond_automatic_exchange");
        DIAMOND_AUTO_EXCHANGE = exchangeTraceEvent;
        ExchangeTraceEvent exchangeTraceEvent2 = new ExchangeTraceEvent("INCOME_EXCHANGE_SUCCESS", 1, "income_exchange_success");
        INCOME_EXCHANGE_SUCCESS = exchangeTraceEvent2;
        ExchangeTraceEvent exchangeTraceEvent3 = new ExchangeTraceEvent("DIAMOND_EXCHANGE", 2, "diamond_exchange");
        DIAMOND_EXCHANGE = exchangeTraceEvent3;
        ExchangeTraceEvent exchangeTraceEvent4 = new ExchangeTraceEvent("CLIENT_RECHARGE", 3, "client_recharge");
        CLIENT_RECHARGE = exchangeTraceEvent4;
        ExchangeTraceEvent[] exchangeTraceEventArr = {exchangeTraceEvent, exchangeTraceEvent2, exchangeTraceEvent3, exchangeTraceEvent4};
        $VALUES = exchangeTraceEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exchangeTraceEventArr);
    }

    public static ExchangeTraceEvent valueOf(String str) {
        return (ExchangeTraceEvent) Enum.valueOf(ExchangeTraceEvent.class, str);
    }

    public ExchangeTraceEvent(String str, int i, String str2) {
        this.eventType = str2;
    }
}
