package com.bytedance.android.live.recharge.order.aio;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class OrderResultCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderResultCode[] $VALUES;
    public static final OrderResultCode Cancelled;
    public static final OrderResultCode Failure;
    public static final OrderResultCode Submitted;
    public static final OrderResultCode Success;
    public static final OrderResultCode Unknown;
    public final int value;

    public static EnumEntries<OrderResultCode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrderResultCode[] values() {
        return (OrderResultCode[]) $VALUES.clone();
    }

    static {
        OrderResultCode orderResultCode = new OrderResultCode("Unknown", 0, 0);
        Unknown = orderResultCode;
        OrderResultCode orderResultCode2 = new OrderResultCode("Success", 1, 1);
        Success = orderResultCode2;
        OrderResultCode orderResultCode3 = new OrderResultCode("Failure", 2, 2);
        Failure = orderResultCode3;
        OrderResultCode orderResultCode4 = new OrderResultCode("Cancelled", 3, 3);
        Cancelled = orderResultCode4;
        OrderResultCode orderResultCode5 = new OrderResultCode("Submitted", 4, 4);
        Submitted = orderResultCode5;
        OrderResultCode[] orderResultCodeArr = {orderResultCode, orderResultCode2, orderResultCode3, orderResultCode4, orderResultCode5};
        $VALUES = orderResultCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderResultCodeArr);
    }

    public static OrderResultCode valueOf(String str) {
        return (OrderResultCode) Enum.valueOf(OrderResultCode.class, str);
    }

    public OrderResultCode(String str, int i, int i2) {
        this.value = i2;
    }
}
