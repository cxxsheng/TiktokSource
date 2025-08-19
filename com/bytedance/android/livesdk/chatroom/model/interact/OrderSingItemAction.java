package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class OrderSingItemAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderSingItemAction[] $VALUES;
    public static final OrderSingItemAction ORDER_SING_ACTION_UNKNOWN;
    public static final OrderSingItemAction ORDER_SING_ADD_ITEM;
    public static final OrderSingItemAction ORDER_SING_DEL_ALL_ITEM;
    public static final OrderSingItemAction ORDER_SING_DEL_ITEM;
    public static final OrderSingItemAction ORDER_SING_END_ITEM;
    public static final OrderSingItemAction ORDER_SING_PIN_ITEM;
    public static final OrderSingItemAction ORDER_SING_START_ITEM;
    public final int value;

    public static EnumEntries<OrderSingItemAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrderSingItemAction[] values() {
        return (OrderSingItemAction[]) $VALUES.clone();
    }

    static {
        OrderSingItemAction orderSingItemAction = new OrderSingItemAction("ORDER_SING_ACTION_UNKNOWN", 0, 0);
        ORDER_SING_ACTION_UNKNOWN = orderSingItemAction;
        OrderSingItemAction orderSingItemAction2 = new OrderSingItemAction("ORDER_SING_START_ITEM", 1, 1);
        ORDER_SING_START_ITEM = orderSingItemAction2;
        OrderSingItemAction orderSingItemAction3 = new OrderSingItemAction("ORDER_SING_END_ITEM", 2, 2);
        ORDER_SING_END_ITEM = orderSingItemAction3;
        OrderSingItemAction orderSingItemAction4 = new OrderSingItemAction("ORDER_SING_PIN_ITEM", 3, 3);
        ORDER_SING_PIN_ITEM = orderSingItemAction4;
        OrderSingItemAction orderSingItemAction5 = new OrderSingItemAction("ORDER_SING_DEL_ITEM", 4, 4);
        ORDER_SING_DEL_ITEM = orderSingItemAction5;
        OrderSingItemAction orderSingItemAction6 = new OrderSingItemAction("ORDER_SING_DEL_ALL_ITEM", 5, 5);
        ORDER_SING_DEL_ALL_ITEM = orderSingItemAction6;
        OrderSingItemAction orderSingItemAction7 = new OrderSingItemAction("ORDER_SING_ADD_ITEM", 6, 6);
        ORDER_SING_ADD_ITEM = orderSingItemAction7;
        OrderSingItemAction[] orderSingItemActionArr = {orderSingItemAction, orderSingItemAction2, orderSingItemAction3, orderSingItemAction4, orderSingItemAction5, orderSingItemAction6, orderSingItemAction7};
        $VALUES = orderSingItemActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderSingItemActionArr);
    }

    public static OrderSingItemAction valueOf(String str) {
        return (OrderSingItemAction) Enum.valueOf(OrderSingItemAction.class, str);
    }

    public OrderSingItemAction(String str, int i, int i2) {
        this.value = i2;
    }
}
