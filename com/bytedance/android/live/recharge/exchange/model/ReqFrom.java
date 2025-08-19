package com.bytedance.android.live.recharge.exchange.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ReqFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReqFrom[] $VALUES;
    public static final ReqFrom GiftPanel;
    public static final ReqFrom TaskCenter;
    public static final ReqFrom UnKnown;
    public final int value;

    public static EnumEntries<ReqFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ReqFrom[] values() {
        return (ReqFrom[]) $VALUES.clone();
    }

    static {
        ReqFrom reqFrom = new ReqFrom("UnKnown", 0, 0);
        UnKnown = reqFrom;
        ReqFrom reqFrom2 = new ReqFrom("TaskCenter", 1, 1);
        TaskCenter = reqFrom2;
        ReqFrom reqFrom3 = new ReqFrom("GiftPanel", 2, 2);
        GiftPanel = reqFrom3;
        ReqFrom[] reqFromArr = {reqFrom, reqFrom2, reqFrom3};
        $VALUES = reqFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reqFromArr);
    }

    public static ReqFrom valueOf(String str) {
        return (ReqFrom) Enum.valueOf(ReqFrom.class, str);
    }

    public ReqFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
