package com.bytedance.android.ec.store.setting;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SettingKeys {
    public static final SettingKeys INSTANCE = new SettingKeys();

    @JvmStatic
    public static /* synthetic */ void getECOM_SHOP_INFO_AREA_LYNX_RES$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COMMERCE_WINDOW_COMMENT_GUIDE_TOAST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COMMERCE_WINDOW_LYNX_EVENT_CARD_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COMMERCE_WINDOW_TAB_LIST_ENABLE_ANIMATION$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_SEARCH_PAGE_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_TABKIT_DISABLE_PAGEVIEW_SINGLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_TAB_KIT_BTM_ADD$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_SHOP_FOLLOW$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_STORE_CATEGORY_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_STORE_V2_SELECTION_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_WINDOW_PRELOAD_CARD_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPUBLIC_REPUTATION_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHOP_LIVE_TRY_AGAIN_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSTORE_EXIT_INTERCEPTION_CONFIGS$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSTORE_LYNX_FLOAT_LAYER_NAME$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSTORE_MOMENT_TAB_PREFETCH_LYNX_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSTORE_V2_PUBLICITY_TEXT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getUSE_AB_SDK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_TAG_PRE_CREATE$annotations() {
    }

    @SettingPanel("店铺店招区Lynx重构资源配置")
    public static final String getECOM_SHOP_INFO_AREA_LYNX_RES() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_shop_info_area_lynx_res", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_shop_info_area_lynx_res", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_shop_info_area_lynx_res", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getECOM_SHOP_INFO_AREA_LYNX_RES", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("橱窗退出时候的拦截配置")
    public static final String getEC_COMMERCE_WINDOW_COMMENT_GUIDE_TOAST() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_window_comment_guide_toast", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_window_comment_guide_toast", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_window_comment_guide_toast", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getEC_COMMERCE_WINDOW_COMMENT_GUIDE_TOAST", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("橱窗LynxEventCard Url")
    public static final String getEC_COMMERCE_WINDOW_LYNX_EVENT_CARD_URL() {
        Object shopSetting = "hybrid://lynxview?surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_window_lynx_card%2Fecom_window_page_event_card%2Ftemplate.js";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_window_lynx_event_card_url", String.class, "hybrid://lynxview?surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_window_lynx_card%2Fecom_window_page_event_card%2Ftemplate.js", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_window_lynx_event_card_url", obj, "hybrid://lynxview?surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_window_lynx_card%2Fecom_window_page_event_card%2Ftemplate.js");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_window_lynx_event_card_url", String.class, "hybrid://lynxview?surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_window_lynx_card%2Fecom_window_page_event_card%2Ftemplate.js", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getEC_COMMERCE_WINDOW_LYNX_EVENT_CARD_URL", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("橱窗底部列表启用动画")
    public static final boolean getEC_COMMERCE_WINDOW_TAB_LIST_ENABLE_ANIMATION() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_enable_list_animation", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_enable_list_animation", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_enable_list_animation", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getEC_COMMERCE_WINDOW_TAB_LIST_ENABLE_ANIMATION", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("搜索中间页面url")
    public static final String getEC_SEARCH_PAGE_URL() {
        Object shopSetting = "aweme://search?search_style=commodity_center&enter_from=search_product_detail&previous_page=search_product_detail&from=search_product_detail&previousPage=search_product_detail&transitionType=1&trending_words_from=search_bar_outer";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecomterm_search_page_url", String.class, "aweme://search?search_style=commodity_center&enter_from=search_product_detail&previous_page=search_product_detail&from=search_product_detail&previousPage=search_product_detail&transitionType=1&trending_words_from=search_bar_outer", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecomterm_search_page_url", obj, "aweme://search?search_style=commodity_center&enter_from=search_product_detail&previous_page=search_product_detail&from=search_product_detail&previousPage=search_product_detail&transitionType=1&trending_words_from=search_bar_outer");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecomterm_search_page_url", String.class, "aweme://search?search_style=commodity_center&enter_from=search_product_detail&previous_page=search_product_detail&from=search_product_detail&previousPage=search_product_detail&transitionType=1&trending_words_from=search_bar_outer", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getsea1pag2url1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("TabKit单tab禁用PageView降级开关")
    public static final boolean getEC_TABKIT_DISABLE_PAGEVIEW_SINGLE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_tabkit_disable_pageview_single", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_tabkit_disable_pageview_single", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_tabkit_disable_pageview_single", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getEC_TABKIT_DISABLE_PAGEVIEW_SINGLE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("TabKit新增BTM埋点")
    public static final boolean getEC_TAB_KIT_BTM_ADD() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_tab_kit_btm_add", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_tab_kit_btm_add", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_tab_kit_btm_add", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getEC_TAB_KIT_BTM_ADD", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("店铺关注跳转粉丝券url")
    public static final String getLYNX_SHOP_FOLLOW() {
        Object shopSetting = "sslocal://webcast_lynxview?url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Ffe_lynx_ecommerce_store%2Fapp%2Fcoupon%2Ftemplate.js&type=popup&gravity=center&open_animate=0&enable_full_screen=1&height_percent=100&width_percent=100&show_dim=1&mask_alpha=0.5";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_store_coupon_guide_lynx_url", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Ffe_lynx_ecommerce_store%2Fapp%2Fcoupon%2Ftemplate.js&type=popup&gravity=center&open_animate=0&enable_full_screen=1&height_percent=100&width_percent=100&show_dim=1&mask_alpha=0.5", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_store_coupon_guide_lynx_url", obj, "sslocal://webcast_lynxview?url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Ffe_lynx_ecommerce_store%2Fapp%2Fcoupon%2Ftemplate.js&type=popup&gravity=center&open_animate=0&enable_full_screen=1&height_percent=100&width_percent=100&show_dim=1&mask_alpha=0.5");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_store_coupon_guide_lynx_url", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Ffe_lynx_ecommerce_store%2Fapp%2Fcoupon%2Ftemplate.js&type=popup&gravity=center&open_animate=0&enable_full_screen=1&height_percent=100&width_percent=100&show_dim=1&mask_alpha=0.5", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getLYNX_SHOP_FOLLOW", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("电商Lynx分类页")
    public static final String getLYNX_STORE_CATEGORY_SCHEMA() {
        Object shopSetting = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/fe_lynx_ecommerce_shop/classification/template.js";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("lynx_classification_bundle_url", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/fe_lynx_ecommerce_shop/classification/template.js", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("lynx_classification_bundle_url", obj, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/fe_lynx_ecommerce_shop/classification/template.js");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("lynx_classification_bundle_url", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/fe_lynx_ecommerce_shop/classification/template.js", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getLYNX_STORE_CATEGORY_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("橱窗精选Tab页兜底lynx url")
    public static final String getLYNX_STORE_V2_SELECTION_SCHEMA() {
        Object shopSetting = "aweme://lynxview/?channel=fe_lynx_commerce_shop_merch&bundle=app/template.js&should_full_screen=1&enable_immersion_keyboard_control=0&status_font_dark=0&hide_debug_label=1&thread_strategy=2&dynamic=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shopping_degraded_selection_tab_schema", String.class, "aweme://lynxview/?channel=fe_lynx_commerce_shop_merch&bundle=app/template.js&should_full_screen=1&enable_immersion_keyboard_control=0&status_font_dark=0&hide_debug_label=1&thread_strategy=2&dynamic=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shopping_degraded_selection_tab_schema", obj, "aweme://lynxview/?channel=fe_lynx_commerce_shop_merch&bundle=app/template.js&should_full_screen=1&enable_immersion_keyboard_control=0&status_font_dark=0&hide_debug_label=1&thread_strategy=2&dynamic=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shopping_degraded_selection_tab_schema", String.class, "aweme://lynxview/?channel=fe_lynx_commerce_shop_merch&bundle=app/template.js&should_full_screen=1&enable_immersion_keyboard_control=0&status_font_dark=0&hide_debug_label=1&thread_strategy=2&dynamic=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getLYNX_STORE_V2_SELECTION_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("橱窗lynx卡bundle_url")
    public static final String getLYNX_WINDOW_PRELOAD_CARD_URL() {
        Object shopSetting = "";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_preload_lynx_card", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_preload_lynx_card", obj, "");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_preload_lynx_card", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getLYNX_WINDOW_PRELOAD_CARD_URL", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("卖货口碑页面 url")
    public static final String getPUBLIC_REPUTATION_SCHEMA() {
        Object shopSetting = "aweme://webview/?url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Fpublic_reputation%3Fsec_author_id%3Dsec_author_id_placeholder%26dynamic%3D1%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff%26enter_from%3Denter_from_placeholder&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fmodule_name%3Dpage_public_reputation%26channel%3Dfe_lyon_public_reputation%26bundle%3Dindex.js%26dynamic%3D1%26sec_author_id%3Dsec_author_id_placeholder%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26enter_form%3Denter_from_placeholder%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecomterm_public_reputation_schema", String.class, "aweme://webview/?url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Fpublic_reputation%3Fsec_author_id%3Dsec_author_id_placeholder%26dynamic%3D1%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff%26enter_from%3Denter_from_placeholder&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fmodule_name%3Dpage_public_reputation%26channel%3Dfe_lyon_public_reputation%26bundle%3Dindex.js%26dynamic%3D1%26sec_author_id%3Dsec_author_id_placeholder%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26enter_form%3Denter_from_placeholder%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecomterm_public_reputation_schema", obj, "aweme://webview/?url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Fpublic_reputation%3Fsec_author_id%3Dsec_author_id_placeholder%26dynamic%3D1%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff%26enter_from%3Denter_from_placeholder&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fmodule_name%3Dpage_public_reputation%26channel%3Dfe_lyon_public_reputation%26bundle%3Dindex.js%26dynamic%3D1%26sec_author_id%3Dsec_author_id_placeholder%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26enter_form%3Denter_from_placeholder%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecomterm_public_reputation_schema", String.class, "aweme://webview/?url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Fpublic_reputation%3Fsec_author_id%3Dsec_author_id_placeholder%26dynamic%3D1%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff%26enter_from%3Denter_from_placeholder&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fmodule_name%3Dpage_public_reputation%26channel%3Dfe_lyon_public_reputation%26bundle%3Dindex.js%26dynamic%3D1%26sec_author_id%3Dsec_author_id_placeholder%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26enter_form%3Denter_from_placeholder%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getPUBLIC_REPUTATION_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("店铺直播失败机制")
    public static final boolean getSHOP_LIVE_TRY_AGAIN_SWITCH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shop_live_try_again", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shop_live_try_again", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shop_live_try_again", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getSHOP_LIVE_TRY_AGAIN_SWITCH", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("店铺返回拦截跳转页面配置")
    public static final String getSTORE_EXIT_INTERCEPTION_CONFIGS() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("store_exit_interception_configs", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("store_exit_interception_configs", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("store_exit_interception_configs", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getSTORE_EXIT_INTERCEPTION_CONFIGS", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("会挡住店铺置顶按钮的浮层")
    public static final String getSTORE_LYNX_FLOAT_LAYER_NAME() {
        Object shopSetting = "[]";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("store_lynx_float_layer_name", String.class, "[]", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("store_lynx_float_layer_name", obj, "[]");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("store_lynx_float_layer_name", String.class, "[]", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getSTORE_LYNX_FLOAT_LAYER_NAME", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("店铺动态预加载Lynx卡片列表")
    public static final String getSTORE_MOMENT_TAB_PREFETCH_LYNX_URL() {
        Object shopSetting = "";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shop_moments_preload_lynx_card", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shop_moments_preload_lynx_card", obj, "");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shop_moments_preload_lynx_card", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getSTORE_MOMENT_TAB_PREFETCH_LYNX_URL", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("橱窗商品Tab页法务文案")
    public static final String getSTORE_V2_PUBLICITY_TEXT() {
        Object shopSetting = "本橱窗账号为 name_placeholder 绑定账号newline_placeholder橱窗内所有「自卖商品」均为该店铺商品";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shopping_store_product_publicity", String.class, "本橱窗账号为 name_placeholder 绑定账号newline_placeholder橱窗内所有「自卖商品」均为该店铺商品", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shopping_store_product_publicity", obj, "本橱窗账号为 name_placeholder 绑定账号newline_placeholder橱窗内所有「自卖商品」均为该店铺商品");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shopping_store_product_publicity", String.class, "本橱窗账号为 name_placeholder 绑定账号newline_placeholder橱窗内所有「自卖商品」均为该店铺商品", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getSTORE_V2_PUBLICITY_TEXT", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("是否启用AB Sdk")
    public static final boolean getUSE_AB_SDK() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecomterm_use_abtest_sdk", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecomterm_use_abtest_sdk", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecomterm_use_abtest_sdk", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getUSE_AB_SDK", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("橱窗标签预创建")
    public static final String getWINDOW_TAG_PRE_CREATE() {
        Object shopSetting = "";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_tag_pre_create", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_tag_pre_create", obj, "");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_tag_pre_create", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.set3", "getWINDOW_TAG_PRE_CREATE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }
}
