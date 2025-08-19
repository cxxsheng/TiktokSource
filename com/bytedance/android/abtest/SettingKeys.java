package com.bytedance.android.abtest;

import X.C0CWG;
import X.C967310bAc;
import com.bytedance.android.abtest.model.BuyNowDegradeConfig;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv3.detail.vo.AuthorizationDialogImageInfo;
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
    public static /* synthetic */ void getAUCTION_RESULT_PANEL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUYNOW_USE_NEW_DOMAIN$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_PAY_METHODS_CARD$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getDETAIL_USE_AWEME_API_HOST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getDETAIL_USE_ECOM_API_HOST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getDISABLE_DYNAMIC_API$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_ENABLE_BN_PERFORMANCE_MONITOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_ENABLE_VMSDK_ORDER_DEGRADE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_VMSDK_ORDER_DEGRADE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ANCHOR_V3_ADD_ANCHODID$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COMMERCE_COMMENT_LOAD_MORE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COMMERCE_COMMENT_QUALITY_ICON_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COMMERCE_INNER_FEED_JUMP_SEARCH_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LAZY_LOAD_FAVORITE_FEED$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_SEARCH_PAGE_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_3D_BUTTON_CLICK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getFALLBACK_TO_ANCHOR_V3$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_GIVENGOODS_PANEL_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_ORDER_COUPON_PANEL_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_ORDER_REDPACK_PANEL_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getINTERNAL_FEED_AUTHOR_TRAFFIC_PERCENT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_CART_COUPON_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_GROUP_RULE_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_SHOP_FOLLOW$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_STORE_CATEGORY_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_WINDOW_PRELOAD_CARD_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getORDER_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPRICE_DESCRIPTION_CONTENT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPUBLIC_REPUTATION_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSEARCH_SIMILAR_DIALOG_IMAGE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSELF_OPERATED_QUALIFICATION$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHARE_DAILY_STORY_TITLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHOW_CHOOSE_PANEL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHRINK_MEANINGLESS_COMMENT_EXPLAIN$annotations() {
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

    @SettingPanel("竞拍成功弹窗")
    public static final String getAUCTION_RESULT_PANEL() {
        Object shopSetting = "sslocal://webcast_lynxview?type=popup&gravity=center&width_percent=100&height_percent=100&enable_full_screen=1&load_taro=0&top_level=1&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_commerce_ecom_auction%2Fresult_panel%2Ftemplate.js";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_auction_result_schema", String.class, "sslocal://webcast_lynxview?type=popup&gravity=center&width_percent=100&height_percent=100&enable_full_screen=1&load_taro=0&top_level=1&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_commerce_ecom_auction%2Fresult_panel%2Ftemplate.js", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_auction_result_schema", obj, "sslocal://webcast_lynxview?type=popup&gravity=center&width_percent=100&height_percent=100&enable_full_screen=1&load_taro=0&top_level=1&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_commerce_ecom_auction%2Fresult_panel%2Ftemplate.js");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_auction_result_schema", String.class, "sslocal://webcast_lynxview?type=popup&gravity=center&width_percent=100&height_percent=100&enable_full_screen=1&load_taro=0&top_level=1&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_commerce_ecom_auction%2Fresult_panel%2Ftemplate.js", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getAUCTION_RESULT_PANEL", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("提单下单是否使用新的域名")
    public static final boolean getBUYNOW_USE_NEW_DOMAIN() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_buynow_use_new_domain", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_buynow_use_new_domain", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_buynow_use_new_domain", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getBUYNOW_USE_NEW_DOMAIN", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("提单页支付面板")
    public static final String getBUY_NOW_PAY_METHODS_CARD() {
        Object shopSetting = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_pay_card%2Fpay_card%2Ftemplate.js%3Fis_native%3Dtrue&should_full_screen=1&enable_immersion_keyboard_control=0&status_font_dark=1&hide_debug_label=0&thread_strategy=2&revision_ab=4&filter_oncall_entry=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_buy_now_pay_methods_card", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_pay_card%2Fpay_card%2Ftemplate.js%3Fis_native%3Dtrue&should_full_screen=1&enable_immersion_keyboard_control=0&status_font_dark=1&hide_debug_label=0&thread_strategy=2&revision_ab=4&filter_oncall_entry=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_buy_now_pay_methods_card", obj, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_pay_card%2Fpay_card%2Ftemplate.js%3Fis_native%3Dtrue&should_full_screen=1&enable_immersion_keyboard_control=0&status_font_dark=1&hide_debug_label=0&thread_strategy=2&revision_ab=4&filter_oncall_entry=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_buy_now_pay_methods_card", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_pay_card%2Fpay_card%2Ftemplate.js%3Fis_native%3Dtrue&should_full_screen=1&enable_immersion_keyboard_control=0&status_font_dark=1&hide_debug_label=0&thread_strategy=2&revision_ab=4&filter_oncall_entry=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getBUY_NOW_PAY_METHODS_CARD", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("挂车内流切换到新域名新路由")
    public static final boolean getDETAIL_USE_AWEME_API_HOST() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_use_domain_amemv", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_use_domain_amemv", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_use_domain_amemv", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getDETAIL_USE_AWEME_API_HOST", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详页切换到ECOM的HOST")
    public static final boolean getDETAIL_USE_ECOM_API_HOST() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_use_domain_ecombdapi", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_use_domain_ecombdapi", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_use_domain_ecombdapi", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "get40use1eco1api1hos1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详下线dynamic接口")
    public static final int getDISABLE_DYNAMIC_API() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_disable_dynamic", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_disable_dynamic", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_disable_dynamic", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "get47dynapi1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("是否支持提单性能监控")
    public static final boolean getECOM_ENABLE_BN_PERFORMANCE_MONITOR() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_enable_BN_performance_monitor", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_enable_BN_performance_monitor", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_enable_BN_performance_monitor", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getECOM_ENABLE_BN_PERFORMANCE_MONITOR", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("提单页是否降级VmSdk实验开关")
    public static final boolean getECOM_ENABLE_VMSDK_ORDER_DEGRADE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_enable_vmsdk_order_degrade", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_enable_vmsdk_order_degrade", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_enable_vmsdk_order_degrade", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getECOM_ENABLE_VMSDK_ORDER_DEGRADE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("native提单页降级配置")
    public static final BuyNowDegradeConfig getECOM_VMSDK_ORDER_DEGRADE_CONFIG() {
        Object buyNowDegradeConfig = new BuyNowDegradeConfig("https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk_order_degrade/order_degrade_deal.js");
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_vmsdk_order_degrade_config", BuyNowDegradeConfig.class, buyNowDegradeConfig, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                buyNowDegradeConfig = OptSettingManager.getShopSetting("ecom_vmsdk_order_degrade_config", obj, buyNowDegradeConfig);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_vmsdk_order_degrade_config", BuyNowDegradeConfig.class, buyNowDegradeConfig, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                buyNowDegradeConfig = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getECOM_VMSDK_ORDER_DEGRADE_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (BuyNowDegradeConfig) buyNowDegradeConfig;
    }

    @SettingPanel("商详在entrance_info兜底增加anchor_id字段")
    public static final boolean getEC_ANCHOR_V3_ADD_ANCHODID() {
        Object objValueOf = Boolean.valueOf(ECAppInfoService.INSTANCE.isSaas());
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_product_detail_params_add_authorid", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = OptSettingManager.getShopSetting("ec_commerce_product_detail_params_add_authorid", obj, objValueOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_product_detail_params_add_authorid", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getanc1v3add5anc3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @SettingPanel("商品评价页列表loadmore个数配置")
    public static final int getEC_COMMERCE_COMMENT_LOAD_MORE() {
        Object shopSetting = 10;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_comment_load_more", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_commerce_comment_load_more", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_comment_load_more", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getEC_COMMERCE_COMMENT_LOAD_MORE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("商品评价页评论保障icon地址")
    public static final String getEC_COMMERCE_COMMENT_QUALITY_ICON_URL() {
        Object shopSetting = "https://lf3-static.bytednsdoc.com/obj/eden-cn/fkuhyeh7uhyvhn/ic_basic_quality_outlined.png";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_comment_quality_icon_url", String.class, "https://lf3-static.bytednsdoc.com/obj/eden-cn/fkuhyeh7uhyvhn/ic_basic_quality_outlined.png", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_commerce_comment_quality_icon_url", obj, "https://lf3-static.bytednsdoc.com/obj/eden-cn/fkuhyeh7uhyvhn/ic_basic_quality_outlined.png");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_comment_quality_icon_url", String.class, "https://lf3-static.bytednsdoc.com/obj/eden-cn/fkuhyeh7uhyvhn/ic_basic_quality_outlined.png", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getEC_COMMERCE_COMMENT_QUALITY_ICON_URL", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("内流搜索跳转")
    public static final String getEC_COMMERCE_INNER_FEED_JUMP_SEARCH_SCHEMA() {
        Object shopSetting = "aweme://search?search_style=commodity_center&enter_from=ecom_video_product_inner&previous_page=ecom_video_product_inner&from=ecom_video_product_inner&transitionType=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_inner_feed_jump_search_schema", String.class, "aweme://search?search_style=commodity_center&enter_from=ecom_video_product_inner&previous_page=ecom_video_product_inner&from=ecom_video_product_inner&transitionType=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_commerce_inner_feed_jump_search_schema", obj, "aweme://search?search_style=commodity_center&enter_from=ecom_video_product_inner&previous_page=ecom_video_product_inner&from=ecom_video_product_inner&transitionType=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_inner_feed_jump_search_schema", String.class, "aweme://search?search_style=commodity_center&enter_from=ecom_video_product_inner&previous_page=ecom_video_product_inner&from=ecom_video_product_inner&transitionType=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getcom38inn1fee1jumsea1sch1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("商详猜你喜欢延迟加载")
    public static final boolean getEC_LAZY_LOAD_FAVORITE_FEED() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("lazy_load_favorite_feed", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("lazy_load_favorite_feed", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("lazy_load_favorite_feed", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getEC_LAZY_LOAD_FAVORITE_FEED", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getsea1pag2url1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("直播间3d商品展示")
    public static final boolean getENABLE_3D_BUTTON_CLICK() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_3d_button_back_detail", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_3d_button_back_detail", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_3d_button_back_detail", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getENABLE_3D_BUTTON_CLICK", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("")
    public static final boolean getFALLBACK_TO_ANCHOR_V3() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_fallback_to_anchor_v3", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_fallback_to_anchor_v3", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_fallback_to_anchor_v3", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getFALLBACK_TO_ANCHOR_V3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("提单页赠品二级面板")
    public static final String getIESEC_GIVENGOODS_PANEL_SCHEMA() {
        Object shopSetting = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Fecommmerce_order_givengoods_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_order_givengoods_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Fecommmerce_order_givengoods_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_order_givengoods_panel_schema", obj, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Fecommmerce_order_givengoods_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_givengoods_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Fecommmerce_order_givengoods_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getIESEC_GIVENGOODS_PANEL_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("提单页优惠券二级面板")
    public static final String getIESEC_ORDER_COUPON_PANEL_SCHEMA() {
        Object shopSetting = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommmerce_order_coupon_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_order_coupon_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommmerce_order_coupon_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_order_coupon_panel_schema", obj, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommmerce_order_coupon_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_coupon_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommmerce_order_coupon_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getIESEC_ORDER_COUPON_PANEL_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("红包优惠券面板")
    public static final String getIESEC_ORDER_REDPACK_PANEL_SCHEMA() {
        Object shopSetting = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_order_redpack_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&rate_height=420&top_level=1&mask_alpha=0.5&use_real_screen_height=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_order_redpack_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_order_redpack_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&rate_height=420&top_level=1&mask_alpha=0.5&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_order_redpack_panel_schema", obj, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_order_redpack_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&rate_height=420&top_level=1&mask_alpha=0.5&use_real_screen_height=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_redpack_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_order_redpack_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&rate_height=420&top_level=1&mask_alpha=0.5&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getIESEC_ORDER_REDPACK_PANEL_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("视频内流的创作者流量百分比")
    public static final C967310bAc getINTERNAL_FEED_AUTHOR_TRAFFIC_PERCENT() {
        Object c967310bAc = new C967310bAc();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("internal_feed_author_traffic_config", C967310bAc.class, c967310bAc, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c967310bAc = OptSettingManager.getShopSetting("internal_feed_author_traffic_config", obj, c967310bAc);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("internal_feed_author_traffic_config", C967310bAc.class, c967310bAc, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c967310bAc = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getINTERNAL_FEED_AUTHOR_TRAFFIC_PERCENT", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C967310bAc) c967310bAc;
    }

    @SettingPanel("商详优惠券列表lynx url")
    public static final String getLYNX_CART_COUPON_SCHEMA() {
        Object shopSetting = "aweme://lynxview/?channel=fe_lynx_commerce_cart&bundle=coupon/template.js";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecomterm_lynx_cart_coupon", String.class, "aweme://lynxview/?channel=fe_lynx_commerce_cart&bundle=coupon/template.js", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecomterm_lynx_cart_coupon", obj, "aweme://lynxview/?channel=fe_lynx_commerce_cart&bundle=coupon/template.js");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecomterm_lynx_cart_coupon", String.class, "aweme://lynxview/?channel=fe_lynx_commerce_cart&bundle=coupon/template.js", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getLYNX_CART_COUPON_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("商详拼团规则说明lynx scheme")
    public static final String getLYNX_GROUP_RULE_SCHEMA() {
        Object shopSetting = "aweme://lynxview/?channel=fe_lynx_commerce_cart&bundle=group_buy_rule/template.js";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecomterm_lynx_cart_group_buy_rule", String.class, "aweme://lynxview/?channel=fe_lynx_commerce_cart&bundle=group_buy_rule/template.js", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecomterm_lynx_cart_group_buy_rule", obj, "aweme://lynxview/?channel=fe_lynx_commerce_cart&bundle=group_buy_rule/template.js");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecomterm_lynx_cart_group_buy_rule", String.class, "aweme://lynxview/?channel=fe_lynx_commerce_cart&bundle=group_buy_rule/template.js", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getLYNX_GROUP_RULE_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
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
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getLYNX_SHOP_FOLLOW", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getLYNX_STORE_CATEGORY_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getLYNX_WINDOW_PRELOAD_CARD_URL", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("我的订单页面 url")
    public static final String getORDER_SCHEMA() {
        Object shopSetting = "aweme://lynxview/?fallback_url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Forder_dashboard_new%2F&use_rifle=1&hide_nav_bar=1&loading_bgcolor=ffffff&status_font_dark=1&trans_status_bar=1&hide_debug_label=1&channel=fe_ecom_center&bundle=homepage%2Ftemplate.js&revision_ab=4&enter_from=enterFromPlaceholder&origin_type=originTypePlaceholder&enable_immersion_keyboard_control=0&disable_activity=0&filter_service_entry=0&light_theme=1&theme_bg_color=%23f3f3f4&enabled_font_scale=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecomterm_order_schema", String.class, "aweme://lynxview/?fallback_url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Forder_dashboard_new%2F&use_rifle=1&hide_nav_bar=1&loading_bgcolor=ffffff&status_font_dark=1&trans_status_bar=1&hide_debug_label=1&channel=fe_ecom_center&bundle=homepage%2Ftemplate.js&revision_ab=4&enter_from=enterFromPlaceholder&origin_type=originTypePlaceholder&enable_immersion_keyboard_control=0&disable_activity=0&filter_service_entry=0&light_theme=1&theme_bg_color=%23f3f3f4&enabled_font_scale=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecomterm_order_schema", obj, "aweme://lynxview/?fallback_url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Forder_dashboard_new%2F&use_rifle=1&hide_nav_bar=1&loading_bgcolor=ffffff&status_font_dark=1&trans_status_bar=1&hide_debug_label=1&channel=fe_ecom_center&bundle=homepage%2Ftemplate.js&revision_ab=4&enter_from=enterFromPlaceholder&origin_type=originTypePlaceholder&enable_immersion_keyboard_control=0&disable_activity=0&filter_service_entry=0&light_theme=1&theme_bg_color=%23f3f3f4&enabled_font_scale=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecomterm_order_schema", String.class, "aweme://lynxview/?fallback_url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Forder_dashboard_new%2F&use_rifle=1&hide_nav_bar=1&loading_bgcolor=ffffff&status_font_dark=1&trans_status_bar=1&hide_debug_label=1&channel=fe_ecom_center&bundle=homepage%2Ftemplate.js&revision_ab=4&enter_from=enterFromPlaceholder&origin_type=originTypePlaceholder&enable_immersion_keyboard_control=0&disable_activity=0&filter_service_entry=0&light_theme=1&theme_bg_color=%23f3f3f4&enabled_font_scale=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getORDER_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("商详展示价格说明信息")
    public static final C0CWG getPRICE_DESCRIPTION_CONTENT() {
        Object shopSetting = (C0CWG) JsonUtil.INSTANCE.fromJson("{\"values\":[{\"contents\":[\"划线价格\\n并非原价，仅供参考。划线价格可能是该商品的专柜价、吊牌价、官网零售价、厂商指导价或该商品曾经展示过的销售价等。\",\"非划线价格\\n指商品的实时销售价格，不因表述的差异改变性质。该商品可能适用优惠券或参与其他优惠活动等，最终成交价格以订单结算页价格为准。\",\"商品详情页以图片或文字形式标注的一口价、促销价、优惠价等价格可能是在使用优惠券、参与各类优惠活动和特殊时段等各类因素综合起来的价格，具体请以订单结算页面为准。\\n若商家单独对划线价格进行说明的，以商家的表述为准。\"],\"title\":\"价格说明\"}]}", C0CWG.class);
        if (shopSetting != null) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_product_price_description", C0CWG.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("iesec_product_price_description", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("iesec_product_price_description", C0CWG.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getPRICE_DESCRIPTION_CONTENT", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C0CWG c0cwg = (C0CWG) shopSetting;
            if (c0cwg != null) {
                return c0cwg;
            }
        }
        Object shopSetting2 = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting2 = OptSettingManager.getShopSetting("iesec_product_price_description", ExperimentEntityUtiilKt.setting("iesec_product_price_description", C0CWG.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting2 = ExperimentEntityUtiilKt.setting("iesec_product_price_description", C0CWG.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ab.set3", "getPRICE_DESCRIPTION_CONTENT", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C0CWG) shopSetting2;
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
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getPUBLIC_REPUTATION_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("找相似授权弹窗图片")
    public static final AuthorizationDialogImageInfo getSEARCH_SIMILAR_DIALOG_IMAGE() {
        Object authorizationDialogImageInfo = new AuthorizationDialogImageInfo();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_search_similar_dialog_image", AuthorizationDialogImageInfo.class, authorizationDialogImageInfo, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                authorizationDialogImageInfo = OptSettingManager.getShopSetting("iesec_search_similar_dialog_image", obj, authorizationDialogImageInfo);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_search_similar_dialog_image", AuthorizationDialogImageInfo.class, authorizationDialogImageInfo, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                authorizationDialogImageInfo = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getSEARCH_SIMILAR_DIALOG_IMAGE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (AuthorizationDialogImageInfo) authorizationDialogImageInfo;
    }

    @SettingPanel("商详类自营资质信息弹窗")
    public static final String getSELF_OPERATED_QUALIFICATION() {
        Object shopSetting = "sslocal://webcast_lynxview?url=https://tosv.byted.org/obj/gecko-internal/10180/gecko/resource/fe_reactlynx_ecommerce_images_show_panel/app/template.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&use_real_screen_height=1&mask_alpha=0.5";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("fe_reactlynx_ecommerce_images_show_panel", String.class, "sslocal://webcast_lynxview?url=https://tosv.byted.org/obj/gecko-internal/10180/gecko/resource/fe_reactlynx_ecommerce_images_show_panel/app/template.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&use_real_screen_height=1&mask_alpha=0.5", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("fe_reactlynx_ecommerce_images_show_panel", obj, "sslocal://webcast_lynxview?url=https://tosv.byted.org/obj/gecko-internal/10180/gecko/resource/fe_reactlynx_ecommerce_images_show_panel/app/template.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&use_real_screen_height=1&mask_alpha=0.5");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("fe_reactlynx_ecommerce_images_show_panel", String.class, "sslocal://webcast_lynxview?url=https://tosv.byted.org/obj/gecko-internal/10180/gecko/resource/fe_reactlynx_ecommerce_images_show_panel/app/template.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&use_real_screen_height=1&mask_alpha=0.5", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getSELF_OPERATED_QUALIFICATION", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("商详分享到日常编辑页图片title")
    public static final String getSHARE_DAILY_STORY_TITLE() {
        Object shopSetting = "HEY~ 这个商品很棒!!!";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_share_to_story_title", String.class, "HEY~ 这个商品很棒!!!", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_share_to_story_title", obj, "HEY~ 这个商品很棒!!!");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_share_to_story_title", String.class, "HEY~ 这个商品很棒!!!", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getSHARE_DAILY_STORY_TITLE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("控制商详是否展示“选择”入口+选择sku是否刷新商详Setting")
    public static final int getSHOW_CHOOSE_PANEL() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_product_detail_choose_panel_ab", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_product_detail_choose_panel_ab", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_product_detail_choose_panel_ab", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getSHOW_CHOOSE_PANEL", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("折叠商品评价解释")
    public static final String getSHRINK_MEANINGLESS_COMMENT_EXPLAIN() {
        Object shopSetting = "{\n    \"why\":\"为什么评价会被折叠?\",\n    \"explain\":\"被折叠评价是抖音通过大数据筛选的，对消费者决策帮助意义不大的评价。\"\n}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shrink_meaningless_comment_explain", String.class, "{\n    \"why\":\"为什么评价会被折叠?\",\n    \"explain\":\"被折叠评价是抖音通过大数据筛选的，对消费者决策帮助意义不大的评价。\"\n}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shrink_meaningless_comment_explain", obj, "{\n    \"why\":\"为什么评价会被折叠?\",\n    \"explain\":\"被折叠评价是抖音通过大数据筛选的，对消费者决策帮助意义不大的评价。\"\n}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shrink_meaningless_comment_explain", String.class, "{\n    \"why\":\"为什么评价会被折叠?\",\n    \"explain\":\"被折叠评价是抖音通过大数据筛选的，对消费者决策帮助意义不大的评价。\"\n}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getSHRINK_MEANINGLESS_COMMENT_EXPLAIN", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getSTORE_LYNX_FLOAT_LAYER_NAME", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getSTORE_MOMENT_TAB_PREFETCH_LYNX_URL", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.b.a.ab.set3", "getSTORE_V2_PUBLICITY_TEXT", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }
}
