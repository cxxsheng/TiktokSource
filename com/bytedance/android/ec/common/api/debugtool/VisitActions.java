package com.bytedance.android.ec.common.api.debugtool;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class VisitActions {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VisitActions[] $VALUES;
    public static final VisitActions BUY_NOW_REQUEST_BUY_RENDER;
    public static final VisitActions BUY_NOW_REQUEST_BUY_RENDER_EDIT;
    public static final VisitActions BUY_NOW_REQUEST_ORDER_CREATE;
    public static final VisitActions PDP_GUL_TO_PDP;
    public static final VisitActions PDP_IN;
    public static final VisitActions PDP_IN_MOCK_NEW_URL;
    public static final VisitActions PDP_IN_NEW_URL;
    public static final VisitActions PDP_IN_URL;
    public static final VisitActions PDP_OUT_ADD_CART;
    public static final VisitActions PDP_OUT_CART;
    public static final VisitActions PDP_OUT_IM;
    public static final VisitActions PDP_OUT_ORDER;
    public static final VisitActions PDP_OUT_SHOP;
    public static final VisitActions PDP_OUT_SKU;
    public static final VisitActions PDP_PRELOAD;
    public static final VisitActions PDP_REQ_GUL;
    public static final VisitActions PDP_REQ_PACK;
    public static final VisitActions SKU_REQ_ADD_CART;
    public static final VisitActions SKU_REQ_CHECK_ANCHOR;
    public static final VisitActions SKU_REQ_CHECK_LIVE;
    public static final VisitActions SKU_REQ_COMMON_SKU;
    public final String key;
    public final String title;

    public static EnumEntries<VisitActions> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTitle() {
        return this.title;
    }

    public static VisitActions[] values() {
        return (VisitActions[]) $VALUES.clone();
    }

    static {
        VisitActions visitActions = new VisitActions("PDP_PRELOAD", 0, "预加载商详", "action_pdp_preload");
        PDP_PRELOAD = visitActions;
        VisitActions visitActions2 = new VisitActions("PDP_IN", 1, "进入商详", "action_pdp_in");
        PDP_IN = visitActions2;
        VisitActions visitActions3 = new VisitActions("PDP_IN_URL", 2, "商详URL", "action_pdp_in_url");
        PDP_IN_URL = visitActions3;
        VisitActions visitActions4 = new VisitActions("PDP_IN_NEW_URL", 3, "商详新Schema", "action_pdp_new_schema");
        PDP_IN_NEW_URL = visitActions4;
        VisitActions visitActions5 = new VisitActions("PDP_IN_MOCK_NEW_URL", 4, "商详新Schema桥接", "action_mock_pdp_new_schema");
        PDP_IN_MOCK_NEW_URL = visitActions5;
        VisitActions visitActions6 = new VisitActions("PDP_REQ_PACK", 5, "Pack请求", "request_pdp_pack");
        PDP_REQ_PACK = visitActions6;
        VisitActions visitActions7 = new VisitActions("PDP_OUT_IM", 6, "商详跳IM", "action_pdp_out_im");
        PDP_OUT_IM = visitActions7;
        VisitActions visitActions8 = new VisitActions("PDP_OUT_CART", 7, "商详跳购物车", "action_pdp_out_cart");
        PDP_OUT_CART = visitActions8;
        VisitActions visitActions9 = new VisitActions("PDP_OUT_SHOP", 8, "商详跳橱窗", "action_pdp_out_store");
        PDP_OUT_SHOP = visitActions9;
        VisitActions visitActions10 = new VisitActions("PDP_OUT_ADD_CART", 9, "商详一步加购", "action_pdp_out_add_cart");
        PDP_OUT_ADD_CART = visitActions10;
        VisitActions visitActions11 = new VisitActions("PDP_OUT_ORDER", 10, "商详一步提单", "action_pdp_out_order");
        PDP_OUT_ORDER = visitActions11;
        VisitActions visitActions12 = new VisitActions("PDP_OUT_SKU", 11, "商详跳SKU", "action_pdp_out_sku");
        PDP_OUT_SKU = visitActions12;
        VisitActions visitActions13 = new VisitActions("PDP_REQ_GUL", 12, "请求猜你喜欢", "request_pdp_gul");
        PDP_REQ_GUL = visitActions13;
        VisitActions visitActions14 = new VisitActions("PDP_GUL_TO_PDP", 13, "猜喜跳转商详", "pdp_gul_to_pdp");
        PDP_GUL_TO_PDP = visitActions14;
        VisitActions visitActions15 = new VisitActions("SKU_REQ_COMMON_SKU", 14, "SKU信息请求", "request_sku_common");
        SKU_REQ_COMMON_SKU = visitActions15;
        VisitActions visitActions16 = new VisitActions("SKU_REQ_CHECK_LIVE", 15, "SKU直播check请求", "request_sku_check_live");
        SKU_REQ_CHECK_LIVE = visitActions16;
        VisitActions visitActions17 = new VisitActions("SKU_REQ_CHECK_ANCHOR", 16, "SKUAnchorCheck请求", "request_sku_check_anchor");
        SKU_REQ_CHECK_ANCHOR = visitActions17;
        VisitActions visitActions18 = new VisitActions("SKU_REQ_ADD_CART", 17, "SKU加购", "request_sku_add_cart");
        SKU_REQ_ADD_CART = visitActions18;
        VisitActions visitActions19 = new VisitActions("BUY_NOW_REQUEST_BUY_RENDER", 18, "提单页 BuyRender", "request_buy_now_buy_render");
        BUY_NOW_REQUEST_BUY_RENDER = visitActions19;
        VisitActions visitActions20 = new VisitActions("BUY_NOW_REQUEST_BUY_RENDER_EDIT", 19, "提单页 BuyRenderEdit", "request_buy_now_buy_render_edit");
        BUY_NOW_REQUEST_BUY_RENDER_EDIT = visitActions20;
        VisitActions visitActions21 = new VisitActions("BUY_NOW_REQUEST_ORDER_CREATE", 20, "提单页创建订单接口", "requst_buy_now_order_create");
        BUY_NOW_REQUEST_ORDER_CREATE = visitActions21;
        VisitActions[] visitActionsArr = {visitActions, visitActions2, visitActions3, visitActions4, visitActions5, visitActions6, visitActions7, visitActions8, visitActions9, visitActions10, visitActions11, visitActions12, visitActions13, visitActions14, visitActions15, visitActions16, visitActions17, visitActions18, visitActions19, visitActions20, visitActions21};
        $VALUES = visitActionsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(visitActionsArr);
    }

    public static VisitActions valueOf(String str) {
        return (VisitActions) Enum.valueOf(VisitActions.class, str);
    }

    public VisitActions(String str, int i, String str2, String str3) {
        this.title = str2;
        this.key = str3;
    }
}
