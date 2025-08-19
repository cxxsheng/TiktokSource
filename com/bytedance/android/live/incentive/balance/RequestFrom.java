package com.bytedance.android.live.incentive.balance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RequestFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestFrom[] $VALUES;
    public static final RequestFrom ExchangePanel;
    public static final RequestFrom Unknown;

    public static EnumEntries<RequestFrom> getEntries() {
        return $ENTRIES;
    }

    public static RequestFrom[] values() {
        return (RequestFrom[]) $VALUES.clone();
    }

    static {
        RequestFrom requestFrom = new RequestFrom("Unknown", 0);
        Unknown = requestFrom;
        RequestFrom requestFrom2 = new RequestFrom("ExchangePanel", 1);
        ExchangePanel = requestFrom2;
        RequestFrom[] requestFromArr = {requestFrom, requestFrom2};
        $VALUES = requestFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestFromArr);
    }

    public static RequestFrom valueOf(String str) {
        return (RequestFrom) Enum.valueOf(RequestFrom.class, str);
    }

    public RequestFrom(String str, int i) {
    }
}
