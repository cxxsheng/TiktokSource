package com.bytedance.android.live.revenue.platform.trace.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ProductId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProductId[] $VALUES;
    public static final ProductId MULTI_SCENE;
    public static final ProductId RECHARGE;
    public static final ProductId RED_PACKET;
    public static final ProductId REVENUE_GIFT_PANEL_SEND_ACTION;
    public static final ProductId REVENUE_LINK;
    public static final ProductId REVENUE_PROFIT_CHECK;
    public static final ProductId REVENUE_SEND_GIFT;
    public static final ProductId TASK_CENTER;
    public final String string;

    public static EnumEntries<ProductId> getEntries() {
        return $ENTRIES;
    }

    public final String getString() {
        return this.string;
    }

    public static ProductId[] values() {
        return (ProductId[]) $VALUES.clone();
    }

    static {
        ProductId productId = new ProductId("REVENUE_LINK", 0, "webcast_client_revenue_interact");
        REVENUE_LINK = productId;
        ProductId productId2 = new ProductId("REVENUE_SEND_GIFT", 1, "webcast_client_revenue_gift");
        REVENUE_SEND_GIFT = productId2;
        ProductId productId3 = new ProductId("REVENUE_GIFT_PANEL_SEND_ACTION", 2, "webcast_client_revenue_gift_panel");
        REVENUE_GIFT_PANEL_SEND_ACTION = productId3;
        ProductId productId4 = new ProductId("REVENUE_PROFIT_CHECK", 3, "webcast_client_profit_check");
        REVENUE_PROFIT_CHECK = productId4;
        ProductId productId5 = new ProductId("RED_PACKET", 4, "webcast_client_red_packet");
        RED_PACKET = productId5;
        ProductId productId6 = new ProductId("TASK_CENTER", 5, "webcast_client_revenue_task_center");
        TASK_CENTER = productId6;
        ProductId productId7 = new ProductId("RECHARGE", 6, "webcast_client_recharge");
        RECHARGE = productId7;
        ProductId productId8 = new ProductId("MULTI_SCENE", 7, "webcast_client_multi_scene");
        MULTI_SCENE = productId8;
        ProductId[] productIdArr = {productId, productId2, productId3, productId4, productId5, productId6, productId7, productId8};
        $VALUES = productIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(productIdArr);
    }

    public static ProductId valueOf(String str) {
        return (ProductId) Enum.valueOf(ProductId.class, str);
    }

    public ProductId(String str, int i, String str2) {
        this.string = str2;
    }
}
