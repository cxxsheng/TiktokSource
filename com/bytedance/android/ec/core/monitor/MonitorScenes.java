package com.bytedance.android.ec.core.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class MonitorScenes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MonitorScenes[] $VALUES;
    public final String sceneName;
    public static final MonitorScenes EC_SKU_CHECK_API_DURATION = new MonitorScenes("EC_SKU_CHECK_API_DURATION", 0, "ec_sku_check_api_duration");
    public static final MonitorScenes EC_SKU_COUPON_APPLY_API_DURATION = new MonitorScenes("EC_SKU_COUPON_APPLY_API_DURATION", 1, "ec_sku_coupon_apply_api_duration");
    public static final MonitorScenes EC_OD_PRE_IDL_DURATION = new MonitorScenes("EC_OD_PRE_IDL_DURATION", 2, "ec_od_pre_idl_duration");
    public static final MonitorScenes EC_OD_REAL_RENDER_DURATION = new MonitorScenes("EC_OD_REAL_RENDER_DURATION", 3, "ec_od_real_render_duration");
    public static final MonitorScenes EC_BUY_NOW_FIRST_SCREEN_FROM_SCHEMA_DURATION = new MonitorScenes("EC_BUY_NOW_FIRST_SCREEN_FROM_SCHEMA_DURATION", 4, "ec_buy_now_from_schema_duration");
    public static final MonitorScenes EC_OD_BUYRENDER_DURATION = new MonitorScenes("EC_OD_BUYRENDER_DURATION", 5, "ec_od_buyrender_duration");
    public static final MonitorScenes EC_JSON_DEAL_DURATION = new MonitorScenes("EC_JSON_DEAL_DURATION", 6, "ec_json_deal_duration");
    public static final MonitorScenes EC_STORE_MONITOR = new MonitorScenes("EC_STORE_MONITOR", 7, "ec_store_new");
    public static final MonitorScenes EC_SHOP_MONITOR = new MonitorScenes("EC_SHOP_MONITOR", 8, "ec_shop_new");
    public static final MonitorScenes EC_WINDOW_NEW_MONITOR = new MonitorScenes("EC_WINDOW_NEW_MONITOR", 9, "ec_window_new");
    public static final MonitorScenes EC_STORE_LIVE_FIRST_FRAME_MONITOR = new MonitorScenes("EC_STORE_LIVE_FIRST_FRAME_MONITOR", 10, "ec_store_live_first_frame");
    public static final MonitorScenes EC_STORE_LIVE_FAIL_MONITOR = new MonitorScenes("EC_STORE_LIVE_FAIL_MONITOR", 11, "ec_store_live_fail");
    public static final MonitorScenes EC_SHOP_HEADER = new MonitorScenes("EC_SHOP_HEADER", 12, "ec_shop_header");
    public static final MonitorScenes EC_SHOP_PRODUCTS = new MonitorScenes("EC_SHOP_PRODUCTS", 13, "ec_shop_products");
    public static final MonitorScenes EC_SHOP_WINDOW_FPS = new MonitorScenes("EC_SHOP_WINDOW_FPS", 14, "ec_shop_window_fps");
    public static final MonitorScenes EC_HYBRID_WINDOW_FPS = new MonitorScenes("EC_HYBRID_WINDOW_FPS", 15, "ec_hybrid_window_fps");
    public static final MonitorScenes EC_AGGREGATE_PRODUCTS_FPS = new MonitorScenes("EC_AGGREGATE_PRODUCTS_FPS", 16, "ec_aggregate_products_fps");
    public static final MonitorScenes EC_STORE_FPS = new MonitorScenes("EC_STORE_FPS", 17, "ec_store_fps");
    public static final MonitorScenes EC_SHOP_FPS = new MonitorScenes("EC_SHOP_FPS", 18, "ec_shop");
    public static final MonitorScenes EC_ENTER_STORE = new MonitorScenes("EC_ENTER_STORE", 19, "ec_enter_store");
    public static final MonitorScenes EC_PERF_PAGE_START_STORE = new MonitorScenes("EC_PERF_PAGE_START_STORE", 20, "ec_perf_page_start_store");
    public static final MonitorScenes EC_PERF_PAGE_SHOW_STORE = new MonitorScenes("EC_PERF_PAGE_SHOW_STORE", 21, "ec_perf_page_show_store");
    public static final MonitorScenes EC_SHOP_CONTAINER_PRELOAD = new MonitorScenes("EC_SHOP_CONTAINER_PRELOAD", 22, "ec_shop_container_preload");
    public static final MonitorScenes EC_SHOP_CONTAINER_PRELOAD_MATCH = new MonitorScenes("EC_SHOP_CONTAINER_PRELOAD_MATCH", 23, "ec_shop_container_preload_match");
    public static final MonitorScenes EC_SHOP_CONTAINER_PREHOT_MATCH = new MonitorScenes("EC_SHOP_CONTAINER_PREHOT_MATCH", 24, "ec_shop_container_prehot_match");
    public static final MonitorScenes EC_TABKIT_FPS_MONITOR = new MonitorScenes("EC_TABKIT_FPS_MONITOR", 25, "ec_tabkit_fps");
    public static final MonitorScenes EC_SKU_PANEL_DURATION = new MonitorScenes("EC_SKU_PANEL_DURATION", 26, "ec_sku_panel_duration");
    public static final MonitorScenes FPS_SCENE_YATA_SKU = new MonitorScenes("FPS_SCENE_YATA_SKU", 27, "fps_scene_yata_sku");
    public static final MonitorScenes FPS_SCENE_COLLECT = new MonitorScenes("FPS_SCENE_COLLECT", 28, "fps_scene_collect");
    public static final MonitorScenes EC_PRODUCT_FEED_PAGE = new MonitorScenes("EC_PRODUCT_FEED_PAGE", 29, "ec_product_feed_page");
    public static final MonitorScenes EC_PRODUCT_COMMENT_PAGE = new MonitorScenes("EC_PRODUCT_COMMENT_PAGE", 30, "ec_anchor_v3_goods_comment_page");
    public static final MonitorScenes EC_SHOP_COMMENT_PAGE = new MonitorScenes("EC_SHOP_COMMENT_PAGE", 31, "ec_anchor_v3_shop_comment_page");
    public static final MonitorScenes FLUENCY_SCENE_PROMOTIONS_FRAGMENT = new MonitorScenes("FLUENCY_SCENE_PROMOTIONS_FRAGMENT", 32, "live_ec_promotions_fragment");
    public static final MonitorScenes FPS_SCENE_ANCHOR_V3_SIMILAR_PRODUCT_SCREEN = new MonitorScenes("FPS_SCENE_ANCHOR_V3_SIMILAR_PRODUCT_SCREEN", 33, "ec_similar+product_page");
    public static final MonitorScenes MALL_MIXINFLOW_FEED = new MonitorScenes("MALL_MIXINFLOW_FEED", 34, "mall_mixInflow_feed");
    public static final MonitorScenes DURATION_LIVE_EC_PROMOTION_LIST = new MonitorScenes("DURATION_LIVE_EC_PROMOTION_LIST", 35, "live_ec_promotion_list_duration");
    public static final MonitorScenes DURATION_LIVE_EC_ROOM_ENTER_AUTO_POP = new MonitorScenes("DURATION_LIVE_EC_ROOM_ENTER_AUTO_POP", 36, "live_ec_room_enter_auto_pop");
    public static final MonitorScenes FPS_SCENE_ANCHOR_V3_DETAIL_HALF_SCREEN_FEED = new MonitorScenes("FPS_SCENE_ANCHOR_V3_DETAIL_HALF_SCREEN_FEED", 37, "ec_anchor_v3_detail");
    public static final MonitorScenes FPS_SCENE_ANCHOR_V3_DETAIL_FULL_SCREEN = new MonitorScenes("FPS_SCENE_ANCHOR_V3_DETAIL_FULL_SCREEN", 38, "ec_anchor_v3_detail_full_screen");
    public static final MonitorScenes FPS_SCENE_ANCHOR_V3_DETAIL_HALF_SCREEN_LIVE = new MonitorScenes("FPS_SCENE_ANCHOR_V3_DETAIL_HALF_SCREEN_LIVE", 39, "ec_anchor_v3_detail_half_screen_live");
    public static final MonitorScenes FPS_SCENE_EC_PRODUCT_DETAIL_FULL_SCREEN = new MonitorScenes("FPS_SCENE_EC_PRODUCT_DETAIL_FULL_SCREEN", 40, "ec_product_detail_full_screen");
    public static final MonitorScenes FPS_SCENE_EC_PRODUCT_DETAIL_HALF_SCREEN_LIVE = new MonitorScenes("FPS_SCENE_EC_PRODUCT_DETAIL_HALF_SCREEN_LIVE", 41, "ec_product_detail_half_screen_live");
    public static final MonitorScenes FPS_SCENE_EC_PRODUCT_DETAIL_HALF_SCREEN = new MonitorScenes("FPS_SCENE_EC_PRODUCT_DETAIL_HALF_SCREEN", 42, "ec_product_detail_half_screen");
    public static final MonitorScenes FPS_SCENE_EC_CART_LIST = new MonitorScenes("FPS_SCENE_EC_CART_LIST", 43, "ec_cart_list");
    public static final MonitorScenes FPS_SCENE_EC_CART_GUL = new MonitorScenes("FPS_SCENE_EC_CART_GUL", 44, "ec_cart_gul");
    public static final MonitorScenes FPS_SCENE_MALL_INFLOW_PRODUCT_FEED = new MonitorScenes("FPS_SCENE_MALL_INFLOW_PRODUCT_FEED", 45, "mall_mixInflow_feed");
    public static final MonitorScenes FPS_SCENE_MALL_THEME_PRODUCT_FEED = new MonitorScenes("FPS_SCENE_MALL_THEME_PRODUCT_FEED", 46, "mall_theme_product_feed");
    public static final MonitorScenes FPS_SCENE_MALL_PROMO_PRODUCT_FEED = new MonitorScenes("FPS_SCENE_MALL_PROMO_PRODUCT_FEED", 47, "mall_promo_product_feed");
    public static final MonitorScenes FPS_SCENE_MALL_THEME_PRODUCT_FEED_LIST_STYLE = new MonitorScenes("FPS_SCENE_MALL_THEME_PRODUCT_FEED_LIST_STYLE", 48, "mall_theme_product_feed_list_style");
    public static final MonitorScenes FPS_SCENE_MALL_PROMO_PRODUCT_FEED_LIST_STYLE = new MonitorScenes("FPS_SCENE_MALL_PROMO_PRODUCT_FEED_LIST_STYLE", 49, "mall_promo_product_feed_list_style");
    public static final MonitorScenes FPS_SCENE_MALL_MIXED_PRODUCT_FEED = new MonitorScenes("FPS_SCENE_MALL_MIXED_PRODUCT_FEED", 50, "mall_mixed_product_feed");
    public static final MonitorScenes FPS_SCENE_MALL_IMMERSION_PRODUCT_FEED = new MonitorScenes("FPS_SCENE_MALL_IMMERSION_PRODUCT_FEED", 51, "mall_immersion_product_inflow");
    public static final MonitorScenes FPS_SCENE_MALL_DEEP_FEED = new MonitorScenes("FPS_SCENE_MALL_DEEP_FEED", 52, "mall_deep_feed");
    public static final MonitorScenes EC_LIVE_SHOPPING_BAG_SHOW_DURATION = new MonitorScenes("EC_LIVE_SHOPPING_BAG_SHOW_DURATION", 53, "live_ec_shopping_bag_show_duration");
    public static final MonitorScenes EC_LIVE_SHOP_CARD_SHOW_DURATION = new MonitorScenes("EC_LIVE_SHOP_CARD_SHOW_DURATION", 54, "live_ec_shop_card_show_duration");
    public static final MonitorScenes EC_LIVE_DRAWER_SHOW_DURATION = new MonitorScenes("EC_LIVE_DRAWER_SHOW_DURATION", 55, "live_ec_drawer_show_duration");
    public static final MonitorScenes EC_DRAWER_API_DURATION = new MonitorScenes("EC_DRAWER_API_DURATION", 56, "live_ec_drawer_api_duration");
    public static final MonitorScenes EC_DRAWER_LOAD_API_DURATION = new MonitorScenes("EC_DRAWER_LOAD_API_DURATION", 57, "live_ec_drawer_load_api_duration");
    public static final MonitorScenes EC_DRAWER_API_MONITOR = new MonitorScenes("EC_DRAWER_API_MONITOR", 58, "live_ec_drawer_api_monitor");
    public static final MonitorScenes EC_DRAWER_SHOW_LOAD_MORE = new MonitorScenes("EC_DRAWER_SHOW_LOAD_MORE", 59, "live_ec_drawer_show_load_more");
    public static final MonitorScenes EC_DRAWER_FPS = new MonitorScenes("EC_DRAWER_FPS", 60, "live_ec_drawer_fps");
    public static final MonitorScenes COMMENT_VIDEO_DOUBLE_FEED = new MonitorScenes("COMMENT_VIDEO_DOUBLE_FEED", 61, "comment_video_double_feed");
    public static final MonitorScenes FPS_COMMENT_VIDEO_DOUBLE_FEED = new MonitorScenes("FPS_COMMENT_VIDEO_DOUBLE_FEED", 62, "fps_comment_video_double_feed");
    public static final MonitorScenes EC_FLOAT_LIVE = new MonitorScenes("EC_FLOAT_LIVE", 63, "ec_float_live");
    public static final MonitorScenes EC_PERF_PAGE_START_CART = new MonitorScenes("EC_PERF_PAGE_START_CART", 64, "ec_perf_page_start_cart");
    public static final MonitorScenes EC_PERF_PAGE_SHOW_CART = new MonitorScenes("EC_PERF_PAGE_SHOW_CART", 65, "ec_perf_page_show_cart");
    public static final MonitorScenes EC_PERF_PAGE_START_COLLECT = new MonitorScenes("EC_PERF_PAGE_START_COLLECT", 66, "ec_perf_page_start_collect");
    public static final MonitorScenes EC_PERF_PAGE_SHOW_COLLECT = new MonitorScenes("EC_PERF_PAGE_SHOW_COLLECT", 67, "ec_perf_page_show_collect");
    public static final MonitorScenes FPS_SCENE_BUY_NOW_HALF_SCREEN = new MonitorScenes("FPS_SCENE_BUY_NOW_HALF_SCREEN", 68, "ec_buy_now_half_screen");
    public static final MonitorScenes FPS_SCENE_BUY_NOW_FULLSCREEN_SCREEN = new MonitorScenes("FPS_SCENE_BUY_NOW_FULLSCREEN_SCREEN", 69, "ec_buy_now_full_screen");
    public static final MonitorScenes SLICE_YATA_BUYNOW = new MonitorScenes("SLICE_YATA_BUYNOW", 70, "slice_yata_buynow");
    public static final MonitorScenes SLICE_YATA_SKU_BUY = new MonitorScenes("SLICE_YATA_SKU_BUY", 71, "slice_yata_sku_buy");
    public static final MonitorScenes SLICE_YATA_CONTINUE_PAY = new MonitorScenes("SLICE_YATA_CONTINUE_PAY", 72, "slice_yata_continue_pay");
    public static final MonitorScenes EC_PERF_PAGE_START_ORDER_LIST = new MonitorScenes("EC_PERF_PAGE_START_ORDER_LIST", 73, "ec_perf_page_start_order_list");
    public static final MonitorScenes EC_PERF_PAGE_SHOW_ORDER_LIST = new MonitorScenes("EC_PERF_PAGE_SHOW_ORDER_LIST", 74, "ec_perf_page_show_order_list");
    public static final MonitorScenes EC_PERF_PAGE_START_ORDER_SEARCH_RESULT = new MonitorScenes("EC_PERF_PAGE_START_ORDER_SEARCH_RESULT", 75, "ec_perf_page_start_order_search_result");
    public static final MonitorScenes EC_PERF_PAGE_SHOW_ORDER_SEARCH_RESULT = new MonitorScenes("EC_PERF_PAGE_SHOW_ORDER_SEARCH_RESULT", 76, "ec_perf_page_show_order_search_result");
    public static final MonitorScenes FPS_SCENE_ORDER_LIST = new MonitorScenes("FPS_SCENE_ORDER_LIST", 77, "fps_scene_yata_order_list");
    public static final MonitorScenes FPS_SCENE_ORDER_SEARCH_RESULT = new MonitorScenes("FPS_SCENE_ORDER_SEARCH_RESULT", 78, "fps_scene_yata_order_search_result");
    public static final MonitorScenes ORDER_LIST_PAGE = new MonitorScenes("ORDER_LIST_PAGE", 79, "order_list_page");
    public static final MonitorScenes ORDER_LIST_SEARCH = new MonitorScenes("ORDER_LIST_SEARCH", 80, "order_list_search");
    public static final MonitorScenes EC_PERF_PAGE_SHOW_BUY_NOW = new MonitorScenes("EC_PERF_PAGE_SHOW_BUY_NOW", 81, "ec_perf_page_show_buy_now");
    public static final MonitorScenes EC_PERF_PAGE_START_BUY_NOW = new MonitorScenes("EC_PERF_PAGE_START_BUY_NOW", 82, "ec_perf_page_start_buy_now");

    public static final /* synthetic */ MonitorScenes[] $values() {
        return new MonitorScenes[]{EC_SKU_CHECK_API_DURATION, EC_SKU_COUPON_APPLY_API_DURATION, EC_OD_PRE_IDL_DURATION, EC_OD_REAL_RENDER_DURATION, EC_BUY_NOW_FIRST_SCREEN_FROM_SCHEMA_DURATION, EC_OD_BUYRENDER_DURATION, EC_JSON_DEAL_DURATION, EC_STORE_MONITOR, EC_SHOP_MONITOR, EC_WINDOW_NEW_MONITOR, EC_STORE_LIVE_FIRST_FRAME_MONITOR, EC_STORE_LIVE_FAIL_MONITOR, EC_SHOP_HEADER, EC_SHOP_PRODUCTS, EC_SHOP_WINDOW_FPS, EC_HYBRID_WINDOW_FPS, EC_AGGREGATE_PRODUCTS_FPS, EC_STORE_FPS, EC_SHOP_FPS, EC_ENTER_STORE, EC_PERF_PAGE_START_STORE, EC_PERF_PAGE_SHOW_STORE, EC_SHOP_CONTAINER_PRELOAD, EC_SHOP_CONTAINER_PRELOAD_MATCH, EC_SHOP_CONTAINER_PREHOT_MATCH, EC_TABKIT_FPS_MONITOR, EC_SKU_PANEL_DURATION, FPS_SCENE_YATA_SKU, FPS_SCENE_COLLECT, EC_PRODUCT_FEED_PAGE, EC_PRODUCT_COMMENT_PAGE, EC_SHOP_COMMENT_PAGE, FLUENCY_SCENE_PROMOTIONS_FRAGMENT, FPS_SCENE_ANCHOR_V3_SIMILAR_PRODUCT_SCREEN, MALL_MIXINFLOW_FEED, DURATION_LIVE_EC_PROMOTION_LIST, DURATION_LIVE_EC_ROOM_ENTER_AUTO_POP, FPS_SCENE_ANCHOR_V3_DETAIL_HALF_SCREEN_FEED, FPS_SCENE_ANCHOR_V3_DETAIL_FULL_SCREEN, FPS_SCENE_ANCHOR_V3_DETAIL_HALF_SCREEN_LIVE, FPS_SCENE_EC_PRODUCT_DETAIL_FULL_SCREEN, FPS_SCENE_EC_PRODUCT_DETAIL_HALF_SCREEN_LIVE, FPS_SCENE_EC_PRODUCT_DETAIL_HALF_SCREEN, FPS_SCENE_EC_CART_LIST, FPS_SCENE_EC_CART_GUL, FPS_SCENE_MALL_INFLOW_PRODUCT_FEED, FPS_SCENE_MALL_THEME_PRODUCT_FEED, FPS_SCENE_MALL_PROMO_PRODUCT_FEED, FPS_SCENE_MALL_THEME_PRODUCT_FEED_LIST_STYLE, FPS_SCENE_MALL_PROMO_PRODUCT_FEED_LIST_STYLE, FPS_SCENE_MALL_MIXED_PRODUCT_FEED, FPS_SCENE_MALL_IMMERSION_PRODUCT_FEED, FPS_SCENE_MALL_DEEP_FEED, EC_LIVE_SHOPPING_BAG_SHOW_DURATION, EC_LIVE_SHOP_CARD_SHOW_DURATION, EC_LIVE_DRAWER_SHOW_DURATION, EC_DRAWER_API_DURATION, EC_DRAWER_LOAD_API_DURATION, EC_DRAWER_API_MONITOR, EC_DRAWER_SHOW_LOAD_MORE, EC_DRAWER_FPS, COMMENT_VIDEO_DOUBLE_FEED, FPS_COMMENT_VIDEO_DOUBLE_FEED, EC_FLOAT_LIVE, EC_PERF_PAGE_START_CART, EC_PERF_PAGE_SHOW_CART, EC_PERF_PAGE_START_COLLECT, EC_PERF_PAGE_SHOW_COLLECT, FPS_SCENE_BUY_NOW_HALF_SCREEN, FPS_SCENE_BUY_NOW_FULLSCREEN_SCREEN, SLICE_YATA_BUYNOW, SLICE_YATA_SKU_BUY, SLICE_YATA_CONTINUE_PAY, EC_PERF_PAGE_START_ORDER_LIST, EC_PERF_PAGE_SHOW_ORDER_LIST, EC_PERF_PAGE_START_ORDER_SEARCH_RESULT, EC_PERF_PAGE_SHOW_ORDER_SEARCH_RESULT, FPS_SCENE_ORDER_LIST, FPS_SCENE_ORDER_SEARCH_RESULT, ORDER_LIST_PAGE, ORDER_LIST_SEARCH, EC_PERF_PAGE_SHOW_BUY_NOW, EC_PERF_PAGE_START_BUY_NOW};
    }

    public static EnumEntries<MonitorScenes> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public static MonitorScenes[] values() {
        return (MonitorScenes[]) $VALUES.clone();
    }

    static {
        MonitorScenes[] monitorScenesArr$values = $values();
        $VALUES = monitorScenesArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(monitorScenesArr$values);
    }

    public static MonitorScenes valueOf(String str) {
        return (MonitorScenes) Enum.valueOf(MonitorScenes.class, str);
    }

    public MonitorScenes(String str, int i, String str2) {
        this.sceneName = str2;
    }
}
