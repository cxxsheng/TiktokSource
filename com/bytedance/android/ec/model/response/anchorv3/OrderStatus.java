package com.bytedance.android.ec.model.response.anchorv3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderStatus[] $VALUES;
    public final int STATUS;
    public static final OrderStatus UN_BUY = new OrderStatus("UN_BUY", 0, 1);
    public static final OrderStatus UN_PAY = new OrderStatus("UN_PAY", 1, 2);
    public static final OrderStatus CAN_EXPERIENCE = new OrderStatus("CAN_EXPERIENCE", 2, 3);
    public static final OrderStatus CAN_NOT_EXPERIENCE = new OrderStatus("CAN_NOT_EXPERIENCE", 3, 4);

    public static final /* synthetic */ OrderStatus[] $values() {
        return new OrderStatus[]{UN_BUY, UN_PAY, CAN_EXPERIENCE, CAN_NOT_EXPERIENCE};
    }

    public static EnumEntries<OrderStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getSTATUS() {
        return this.STATUS;
    }

    public static OrderStatus[] values() {
        return (OrderStatus[]) $VALUES.clone();
    }

    static {
        OrderStatus[] orderStatusArr$values = $values();
        $VALUES = orderStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(orderStatusArr$values);
    }

    public static OrderStatus valueOf(String str) {
        return (OrderStatus) Enum.valueOf(OrderStatus.class, str);
    }

    public OrderStatus(String str, int i, int i2) {
        this.STATUS = i2;
    }
}
