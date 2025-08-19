package com.bytedance.android.ec.core.abtest;

import X.C01LM;
import X.C01LN;
import X.C01P3;
import X.C0CU0;
import X.C0D3Z;
import X.C2346001Glf;
import X.C333820Cw5;
import X.C336040Czf;
import X.C337070D3e;
import X.C337090D3g;
import X.C337100D3h;
import X.C337140D3l;
import X.C337150D3m;
import X.C346930Dc8;
import X.C347240Dcd;
import X.C347250Dce;
import X.C351360DjH;
import X.C351890Dk8;
import X.C351900Dk9;
import X.C351910DkA;
import X.C360901Lo;
import X.C362930E4q;
import X.C608002Ip;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.address.AddressSDKLightLocateAB;
import com.bytedance.android.ec.core.apt.APTConfigVO;
import com.bytedance.android.ec.core.buynow.BuyNowSettingConfig;
import com.bytedance.android.ec.core.buynow.BuyNowViewPoolConfig;
import com.bytedance.android.ec.core.data.EntranceInfoReportConfig;
import com.bytedance.android.ec.core.data.EntranceInfoWhiteListConfig;
import com.bytedance.android.ec.core.data.EntranceInfoWriteConfig;
import com.bytedance.android.ec.core.eztf.EZTFRouterConfig;
import com.bytedance.android.ec.core.imagex.ImageExperiments;
import com.bytedance.android.ec.core.order.OrderCacheConfig;
import com.bytedance.android.ec.core.order.OrderListSettingConfig;
import com.bytedance.android.ec.core.order.OrderSkeletonMonitorConfig;
import com.bytedance.android.ec.core.sku.UltimateBuyCacheConfig;
import com.bytedance.android.ec.core.slice.ectag.ECTagTemplatePreload;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.core.vmsdk.VmSdkResourceConfig;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.ECAnnieSchemaSetting;
import com.bytedance.android.ec.model.ECCacheMonitorStruct;
import com.bytedance.android.ec.model.ECMActionConditionData;
import com.bytedance.android.ec.model.promotion.CommentTagInfo;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.bytedance.android.ec.model.promotion.ECSimilarProductFunctionDescriptionViewUri;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECSettingKeys {
    public static final Lazy BUYNOW_SUPPORT_LONG_LINK$delegate;
    public static final Lazy BUY_NOW_LOADING_HIDE$delegate;
    public static final Lazy BUY_NOW_STARTER_HOLDER_MEMORY_LEAK$delegate;
    public static final Lazy BUY_NOW_USE_NEW_STYLE$delegate;
    public static final Lazy CART_ENTER_PERF_OPT_V1$delegate;
    public static final Lazy ECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT$delegate;
    public static final Lazy ECOM_BUYNOW_NEW_KEYBOARD_MONITOR$delegate;
    public static final Lazy ECOM_BUYNOW_SLICE_ON_BLUR$delegate;
    public static final Lazy ECOM_SKU_BUY_SCROLL_CONFLICT_OPT$delegate;
    public static final Lazy ECOM_SKU_JS_EVENT_OPT$delegate;
    public static final Lazy ECOM_SKU_NEW_KEYBOARD_MONITOR$delegate;
    public static final Lazy ECOM_SKU_SLICE_ON_BLUR$delegate;
    public static final int IESEC_AUTO_COUPON_OPT_AB;
    public static final Lazy IESEC_BUY_NOW_OPT_FOOTER_MARGIN$delegate;
    public static final ECSettingKeys INSTANCE = new ECSettingKeys();
    public static final Lazy LIVE_FIRST_SHOW_PREFETCH$delegate;
    public static final Lazy LIVE_PRODUCT_CLICK_PREFETCH$delegate;
    public static final Lazy PDP_PRELOAD_USE_PITAYA$delegate;

    @JvmStatic
    public static /* synthetic */ void getAB_CART_CREATE_SLICE_RENDER_INFO$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getAB_CART_FPS_ANR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getADDRESS_SDK_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getADDRESS_SDK_ENABLE_DEFAULT_LOCATION$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getADD_GALLERY_SHARE_ENTRANCE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getADJUST_FPS_MONITOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getANCHOR_API_MIGRATE_ENABLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getAPPOINTMENT_RESULT_DIALOG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBENEFIT_LABEL_STYLE_SETTING$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUSINESS_NET_MONITOR_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUYNOW_SUPPORT_LONG_LINK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_DISABLE_MASK_TOUCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_ENABLE_FOLDABLE_SCREEN_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_ENABLE_MASK_BACK_ALERT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_LOADING_HIDE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_SLICE_FIELDS_PRELOAD$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_SLICE_TEMPLATE_PRELOAD$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_STARTER_HOLDER_MEMORY_LEAK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBUY_NOW_USE_NEW_STYLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCART_DROP_FRAME_MONITOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCART_ENTER_FREQUENCY_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCART_ENTER_PERF_OPT_V1_TEMP$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCOMMENT_ADD_COOKIE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCOMMENT_JUMP_MALL_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getDISABLE_DYNAMIC_API$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_ADDRESS_SDK_ENABLE_LOCATE_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_ANCHOR_MANAGE_SCHEME$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_BUYNOW_CEILING_ADDRESS_CARD_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_BUYNOW_DISABLE_INCREMENTAL_FACADE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_BUYNOW_NEW_KEYBOARD_MONITOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_BUYNOW_ORDER_PARAMS_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_BUYNOW_SELF_EVENT_REFACTOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_BUYNOW_SLICE_ON_BLUR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_CLOUD_FEATURE_CENTER_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_ENABLE_VMSDK_PARAMS_VERIFY$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_LIVE_EXPLAIN_CARD_CLICK_AREA_EXTEND$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_LIVE_EXPLAIN_CARD_CLICK_AREA_EXTEND_SIZE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_NETWORK_MONITOR_SWITCHER$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_PDP_DRILL_CLIENT_EXP$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_PDP_DRILL_ENABLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_PDP_ENABLE_FIX_RESTORE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_PDP_FREQUENCY_CONTROL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_PDP_PACK_DETAIL_IMG_CONSTRAINTS$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_PDP_SHARE_BUTTON_TOUCH_POINT_COUNT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_PDP_SLICE_EVENT_FIX_SETTING$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_SHARE_BTN_ANIM_LIMIT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_SKU_BUY_SCROLL_CONFLICT_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_SKU_JS_EVENT_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_SKU_NEW_KEYBOARD_MONITOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_SKU_SLICE_ON_BLUR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_TAB_SORT_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_TOP_COMMENT_ID_CONTROL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_TRAXEX_EVENT_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_USE_ECOM_IMAGE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECOM_VMSDK_RESOURCES_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getECTAG_PRELOAD_TEMPLATE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ANCHOR_V3_ADD_ANCHODID$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ANNNIE_SCHEME_APPEND_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_APT_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_BIG_HEADER_WHITE_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_BIG_HEADER_WHITE_LIST_B$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_BRAND_MALL_ROUTER_PARAMS$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_CART_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_CART_GUL_BOTTOM_EXPLORE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_CART_GUL_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_CART_OPT_ERROR_VIEW_ENABLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_CART_QUERY_TOAST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_CART_REFRESH_CHECK_LOADING_ENABLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_CART_VMSDK_ENABLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_CLIENT_CLICK_INTERVAL_TIME$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COLLECT_LONG_PRESS_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COLLECT_PAGE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COLLECT_SLICE_TEMPLATE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COMMENT_GOLD_CARD_INFO$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_COMMENT_RANK_DIALOG_INFO$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_EZTF_PDP$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_FIND_SAME_V2_REQUEST_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_FIX_COLLAPSE_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_FIX_PRICE_VIEW_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_FIX_SIMILAR_CANT_BACK_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_FIX_SKU_DEFAULT_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_FOLLOW_GROUP_LYNX_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_GOODS_DETAIL_CACHE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_INFLOW_ENABLE_PRECONNECT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_INNER_FEED_AUTO_COUPON_OPT_AB$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LEGACY_CAN_USE_RIFLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIGO_STRATEGY_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_ENABLE_API_JSVERIFY_HELPER$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_EVENT_CENTER_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_PLAYER_DEFAULT_RESOLUTION$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_PLAYER_DEFAULT_RESOLUTION_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_PLAYER_RESOLUTION_CHECK_WHITE_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_REPLAY_PAGE_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_REPLAY_REQUEST_PAGE_SIZE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_USE_MESSAGE_V2_DISABLED$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LOADING_PERSISTENT_CACHE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_MARKETING_ACTION_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_NON_BARRIER_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_ARCHITECTURE_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_CREATE_SLICE_RENDER_INFO$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_DETAIL_PRERENDER_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_BIG_FONT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_CACHE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_DURATION_PERF$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_ENABLE_DIRTY_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_ENABLE_LAYOUT_PARAM$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_ENABLE_LAYOUT_TWICE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_EXPAND$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_SCHEMA_CHECK_BLACK_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_LIST_STREAM_TAB$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_SKELETYON_MONITOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ORDER_SLICE_TEMPLATE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_COLLECT_DISABLE_LAW_CHECK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_ENABLE_AD_LOG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_ENABLE_BUY_NOW_AD_EVENT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_ENABLE_OPEN_MONITOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_FIX_GUL_FLING$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_FIX_GUL_SCROLL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_FLOAT_VIDEO_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_FORCE_PRELOAD_USE_PACK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_LIVE_WINDOW_BOTTOM_MARGIN$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_OPT_SLICE_SCALE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_SLICE_TEMPLATE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_TASK_OPT_SETTING$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_TRY_FIX_BLUR_CRASH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PDP_TRY_FIX_HEAD_COVER$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_PROMOTION_CARD_REMOVE_MASK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_SAAS_AB_KEY_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_SAAS_LIVE_WINDOW_ENBLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_SHOP_PREVIEW_PERF_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_SKU_ADD_CART_GUIDE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_SKU_PAGE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_SKU_SLICE_TEMPLATE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_TABKIT_API_CACHE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_TAB_KIT_ROUTER_PARAMS$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_USE_ANNIE_COMPONENT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_WINDOW_DYNAMIC_INSERT_CARD_GAP$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_WINDOW_DYNAMIC_INSERT_CARD_ON_GUESS_PRODUCT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_WINDOW_DYNAMIC_INSERT_CARD_ON_NORMAL_PRODUCT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_WINDOW_IMAGE_PRELOAD_ENABLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_WINDOW_SUPPORT_EXT_AREA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_WINDOW_USE_ENTRANCE_INFO_SDK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_WINDOW_VIDEO_PRODUCT_USE_EC_PLAYER$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_YATA_LARK_REPORT_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_YATA_REPORT_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_YATA_SWITCH_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_ECOM_PDP_SCHEMA_REPORT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_FIRST_ENTER_QUICK_DISPATCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_INSTANT_REVISION$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_SEND_VISIBILITY_TO_ALL_BOTTOM_LYNX$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_SEND_VISIBILITY_TO_BOTTOM_LYNX$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_STANDARD_TRACK_PARAMS_REFACTOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_UPDATE_ULTIMATE_BUY_RECYCLERVIEW_PADDING$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENABLE_XTAB_FOLLOW_PAGE_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENTRANCE_INFO_CHECK_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENTRANCE_INFO_REPORT_TRACK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getENTRANCE_INFO_WHITE_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getFORCE_PREFETCH_PROMOTION_LIST_DATA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getHEAD_VIDEO_OPT_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIEC_BUYNOW_H5_PRE_FETCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIEC_BUYNOW_ORDER_SUBMIT_REPEAT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_ADDRESS_SDK_OPT_LIGHT_LOCATE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_ADDRESS_SDK_OPT_REQUEST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_AUTO_COUPON_OPT_AB$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_BUY_NOW_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_BUY_NOW_OPT_FOOTER_MARGIN$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_COUPON_PANEL_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_ENABLE_YATA_SKU$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_GOODSDETAIL_HYBRID_SETTING$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_HALF_PDP_HEAD_HAS_COMMENT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_HALF_PDP_STYLE_SHORT_SCREEN$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_HALF_PDP_TITLE_SINGLE_LINE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_ONLINE_SKU_OPTIMIZE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_PDP_ENABLE_FIX_LIVE_FLOAT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_PDP_FIX_OPEN_COMMENT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_PDP_HALF_PANEL_SCENE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_PDP_LIVE_SWITCH_SHOW_STRATEGY$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_PDP_PRERENDER_BUY_NOW$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_PDP_PRERENDER_FRAME_COUNT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_PDP_UPDATE_SERVER_TIME$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_SKU_DISABLE_APT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_SKU_USE_NEW_SCHEMA_HELPER$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIESEC_TRADE_TTI_SAMPLING_RATE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIES_EC_SKU_FORCE_SWITCH_YATA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getINFLOW_FEED_JUMP_COMMENT_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getINFLOW_FEED_JUMP_MALL_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getINNER_FLOW_FPS_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIS_EC_PERF_OPT_ANCHOR_BLUR_CLOSE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLAW_HINT_DIALOG_DESC$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLAW_WINDOW_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLAW_WINDOW_SHOW_DELAY$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLIVE_ENTER_STORE_TIPS$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLIVE_FIRST_SHOW_PREFETCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLIVE_PRODUCT_CLICK_PREFETCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLIVE_REPLAY_OPTIMIZE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLYNX_POPUP_NATIVE_PREFETCH_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMALL_PRODUCT_INFLOW_INDICATOR_STYLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMALL_SHOP_MOMENT_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getNA_PREFETCH_REUSE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_ADJUST_SCHEMA_HEIGHT_WHITE_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_BOTTOM_BAR_SAFE_AREA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_BST_REPORT_CONFIG$annotations() {
    }

    @Deprecated(message = "后续删除")
    @JvmStatic
    public static /* synthetic */ void getPDP_CHUNK_CACHE_FIX$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_ENABLE_OPT_ADD_CART_ANIMATION$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_ENABLE_OPT_PDP_HEAD_PIC_LOAD$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_ENTER_PERF_OPT_MESSAGE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_ENTER_PERF_OPT_SLICE_LAYOUT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_ENTER_PERF_OPT_V1$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_ENTER_PERF_OPT_V2$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_FILTER_STD_EVENT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_FIX_VIDEO_LIVE_AUDIO_CONFLICT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_HEAD_VIDEO_AUTO_PLAY$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_LARGE_FONT_MODE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_NAV_BAR_COLOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_NAV_BAR_COLOR_SCHEMA_MAP$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_OPT_REPLAY_VIDEO$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_PRELOAD_USE_PITAYA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_RECOMMEND_GOODS_REMOVE_ENTRANCE_INFO$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_SAVE_BTM_EVENT_RELATIONS$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_SLICE_MERGE_DATA_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_SMALL_DEVICE_RATIO_AB$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPDP_TOP_GUIDE_GAUSS$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPLAY_BACK_VIDEO_MBR_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPRICE_VIEW_REFACTOR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPRODUCT_DETAIL_PRELOAD_THRESHOLD$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPRODUCT_DETAIL_PRELOAD_THRESHOLD_V2$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getRIFLE_MONITOR_WHITE_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSAAS_MALL_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHOPPING_CART_SHOW_RED_DOT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHOPPING_SHOP_SETTINGS_OPT_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHOP_HOUR_ADDRESS_NOTICE_DIALOG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHOP_HYBRID_SECURITY_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSHOP_HYBRID_SECURITY_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSIMILAR_PRODUCT_FUNCTION_DESCRIPTION_VIEW_URI$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSKU_UP_PACK_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSLICE_ECTAG_TEMPLATE_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSLICE_FOREST_CONFIG_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTABKIT_DEBUG_TOOL_BUNDLE_URL$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTRY_FIX_ANCHOR_V4_CRASH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTRY_FIX_ANCHOR_V4_DIFF_ERROR$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTRY_FIX_GUL_WRONG_REFRESH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTRY_FIX_KOL_FRAGMENT_CRASH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTRY_SKIP_FIRST_CACHE_FRAME$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTRY_STOP_ANCHOR_V4_EXCEPTION$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getTTNET_MONITOR_PATH_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getULTIMATE_BUY_CACHE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getULTIMATE_BUY_RECYCLERVIEW_PADDING$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getULTIMATE_BUY_SLICE_LAYOUT_TWICE_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getULTIMATE_BUY_SLICE_TEXT_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getULTIMATE_BUY_VIEW_POOL_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getUSE_IMAGE_LOADER_HOOK$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getVIDEO_LIVE_REPLAY_MDL_SWITCH$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_FEED_SCALE_ENABLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_HEADER_USE_HYBRID_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_HOT_SALE_VANE_CARD_INDEX$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_RECOMMEND_SHOW_GUESS_VANE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_RECOMMEND_SHOW_HOT_SALE_VANE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_SPLIT_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_USE_LYNX_EVENT_CARD$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWINDOW_WIDESCREEN_OPTIMIZE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getYATA_INNER_TRACKER_BIZ_PARAMS$annotations() {
    }

    public static final int getIESEC_AUTO_COUPON_OPT_AB() {
        return IESEC_AUTO_COUPON_OPT_AB;
    }

    public static final boolean getBUYNOW_SUPPORT_LONG_LINK() {
        return ((Boolean) BUYNOW_SUPPORT_LONG_LINK$delegate.getValue()).booleanValue();
    }

    public static final boolean getBUY_NOW_LOADING_HIDE() {
        return ((Boolean) BUY_NOW_LOADING_HIDE$delegate.getValue()).booleanValue();
    }

    public static final boolean getBUY_NOW_STARTER_HOLDER_MEMORY_LEAK() {
        return ((Boolean) BUY_NOW_STARTER_HOLDER_MEMORY_LEAK$delegate.getValue()).booleanValue();
    }

    public static final boolean getBUY_NOW_USE_NEW_STYLE() {
        return ((Boolean) BUY_NOW_USE_NEW_STYLE$delegate.getValue()).booleanValue();
    }

    public static final boolean getECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT() {
        return ((Boolean) ECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT$delegate.getValue()).booleanValue();
    }

    public static final boolean getECOM_BUYNOW_NEW_KEYBOARD_MONITOR() {
        return ((Boolean) ECOM_BUYNOW_NEW_KEYBOARD_MONITOR$delegate.getValue()).booleanValue();
    }

    public static final boolean getECOM_BUYNOW_SLICE_ON_BLUR() {
        return ((Boolean) ECOM_BUYNOW_SLICE_ON_BLUR$delegate.getValue()).booleanValue();
    }

    public static final boolean getECOM_SKU_BUY_SCROLL_CONFLICT_OPT() {
        return ((Boolean) ECOM_SKU_BUY_SCROLL_CONFLICT_OPT$delegate.getValue()).booleanValue();
    }

    public static final boolean getECOM_SKU_JS_EVENT_OPT() {
        return ((Boolean) ECOM_SKU_JS_EVENT_OPT$delegate.getValue()).booleanValue();
    }

    public static final boolean getECOM_SKU_NEW_KEYBOARD_MONITOR() {
        return ((Boolean) ECOM_SKU_NEW_KEYBOARD_MONITOR$delegate.getValue()).booleanValue();
    }

    public static final boolean getECOM_SKU_SLICE_ON_BLUR() {
        return ((Boolean) ECOM_SKU_SLICE_ON_BLUR$delegate.getValue()).booleanValue();
    }

    public static final boolean getIESEC_BUY_NOW_OPT_FOOTER_MARGIN() {
        return ((Boolean) IESEC_BUY_NOW_OPT_FOOTER_MARGIN$delegate.getValue()).booleanValue();
    }

    public static final int getLIVE_FIRST_SHOW_PREFETCH() {
        return ((Number) LIVE_FIRST_SHOW_PREFETCH$delegate.getValue()).intValue();
    }

    public static final int getLIVE_PRODUCT_CLICK_PREFETCH() {
        return ((Number) LIVE_PRODUCT_CLICK_PREFETCH$delegate.getValue()).intValue();
    }

    public static final boolean getPDP_PRELOAD_USE_PITAYA() {
        return ((Boolean) PDP_PRELOAD_USE_PITAYA$delegate.getValue()).booleanValue();
    }

    public final C351900Dk9 getCART_ENTER_PERF_OPT_V1() {
        return (C351900Dk9) CART_ENTER_PERF_OPT_V1$delegate.getValue();
    }

    @SettingPanel("ECImage Slice适配")
    public static final boolean getUSE_IMAGE_LOADER_HOOK() {
        ImageExperiments.LIZ.getClass();
        return ((Boolean) ImageExperiments.LJIIIZ.getValue()).booleanValue();
    }

    @SettingPanel("电商域直播预览流默认清晰度优化v2")
    public static final Map<String, String> getEC_LIVE_PLAYER_DEFAULT_RESOLUTION() {
        Object value;
        Object value2;
        Object linkedHashMap = new LinkedHashMap();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_live_player_default_resolution", linkedHashMap, true)) == null) {
                value2 = linkedHashMap;
            }
            linkedHashMap = OptSettingManager.getHostSettings("ec_live_player_default_resolution", value2, linkedHashMap);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_live_player_default_resolution", linkedHashMap, true)) != null) {
                linkedHashMap = value;
            }
        }
        return (Map) linkedHashMap;
    }

    @SettingPanel("sku组件化新架构实验")
    public static final int getIESEC_ENABLE_YATA_SKU() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_enable_yata_sku", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_enable_yata_sku", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_enable_yata_sku", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("7分屏商详新增评价锚点")
    public static final int getIESEC_HALF_PDP_HEAD_HAS_COMMENT() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_half_pdp_head_has_comment", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_half_pdp_head_has_comment", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_half_pdp_head_has_comment", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("7分屏商详标题默认一行并且可展开")
    public static final int getIESEC_HALF_PDP_TITLE_SINGLE_LINE() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_half_pdp_title_single_line", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_half_pdp_title_single_line", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_half_pdp_title_single_line", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("商详AnchorV4Fragment修复打开评论页的相关bug，包括遗漏btm参数等")
    public static final boolean getIESEC_PDP_FIX_OPEN_COMMENT() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_fix_open_comment", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_fix_open_comment", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_fix_open_comment", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("商详是否关闭高斯模糊")
    public static final int getIS_EC_PERF_OPT_ANCHOR_BLUR_CLOSE() {
        Object value;
        Object value2;
        Object hostSettings = -1;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_perf_opt_anchor_blur_close", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_perf_opt_anchor_blur_close", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_perf_opt_anchor_blur_close", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("橱窗热销风向的定坑位")
    public static final int getWINDOW_HOT_SALE_VANE_CARD_INDEX() {
        Object value;
        Object value2;
        Object hostSettings = -1;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("window_hot_sale_vane_card_gap", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("window_hot_sale_vane_card_gap", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("window_hot_sale_vane_card_gap", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("橱窗是否有推荐风向标")
    public static final int getWINDOW_RECOMMEND_SHOW_GUESS_VANE() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("window_recommend_show_guess_vane", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("window_recommend_show_guess_vane", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("window_recommend_show_guess_vane", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("橱窗是否有热销风向标")
    public static final int getWINDOW_RECOMMEND_SHOW_HOT_SALE_VANE() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("window_recommend_show_hot_sale_vane", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("window_recommend_show_hot_sale_vane", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("window_recommend_show_hot_sale_vane", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("ab_cart_create_slice_render_info")
    public static final boolean getAB_CART_CREATE_SLICE_RENDER_INFO() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ab_cart_create_slice_render_info", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ab_cart_create_slice_render_info", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ab_cart_create_slice_render_info", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get48car2cre3sliren1inf2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("ab_cart_fps_anr")
    public static final boolean getAB_CART_FPS_ANR() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ab_cart_fps_anr", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ab_cart_fps_anr", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ab_cart_fps_anr", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get48car2fpsanr1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商地址 SDK 配置")
    public static final String getADDRESS_SDK_CONFIG() {
        Object shopSetting = "";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_address_sdk_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_address_sdk_config", obj, "");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_address_sdk_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get70sdkcon7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("地址SDK是否支持默认Location Service")
    public static final boolean getADDRESS_SDK_ENABLE_DEFAULT_LOCATION() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("address_sdk_enable_default_location", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("address_sdk_enable_default_location", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("address_sdk_enable_default_location", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getADDRESS_SDK_ENABLE_DEFAULT_LOCATION", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商品详情黑灯页新增分享入口")
    public static final boolean getADD_GALLERY_SHARE_ENTRANCE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_community_share_add_gallery_share_entrance", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_community_share_add_gallery_share_entrance", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_community_share_add_gallery_share_entrance", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get74gal1sha3ent7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商半屏页面FPS监控是否采用校准方案")
    public static final boolean getADJUST_FPS_MONITOR() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("live_ec_fps_monitor_adjust", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("live_ec_fps_monitor_adjust", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("live_ec_fps_monitor_adjust", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get69fpsmon", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商主播端是否使用最新v1版接口")
    public static final int getANCHOR_API_MIGRATE_ENABLE() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("live_anchor_api_migrate_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("live_anchor_api_migrate_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("live_anchor_api_migrate_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get68api1mig2ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("预约成功弹窗中心文案")
    public static final ECResultDialogContentVO getAPPOINTMENT_RESULT_DIALOG() {
        Object shopSetting = (ECResultDialogContentVO) JsonUtil.INSTANCE.fromJson("{\"title\":\"预约成功\",\"content\":\"1.预售开始的提醒会以短信与APP消息的方式通知您～请及时关注\\n2.您可以APP消息里找到已预约商品进行查看\",\"confirm\":\"我知道了\"}", ECResultDialogContentVO.class);
        if (shopSetting != null) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("appointment_result_dialog", ECResultDialogContentVO.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("appointment_result_dialog", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("appointment_result_dialog", ECResultDialogContentVO.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get42res21dia2", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ECResultDialogContentVO eCResultDialogContentVO = (ECResultDialogContentVO) shopSetting;
            if (eCResultDialogContentVO != null) {
                return eCResultDialogContentVO;
            }
        }
        Object shopSetting2 = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting2 = OptSettingManager.getShopSetting(" appointment_result_dialog", ExperimentEntityUtiilKt.setting(" appointment_result_dialog", ECResultDialogContentVO.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting2 = ExperimentEntityUtiilKt.setting(" appointment_result_dialog", ECResultDialogContentVO.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get42res21dia2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (ECResultDialogContentVO) shopSetting2;
    }

    public static final String getBENEFIT_LABEL_STYLE_SETTING() {
        Object shopSetting = "";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_benefit_label_setting", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_benefit_label_setting", obj, "");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_benefit_label_setting", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get65lab3sty1set4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("购物车丢帧监控")
    public static final boolean getCART_DROP_FRAME_MONITOR() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_cart_frame_monitor", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_cart_frame_monitor", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_cart_frame_monitor", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get15dro1fra2mon", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("评价视频隐私视频改造")
    public static final boolean getCOMMENT_ADD_COOKIE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_comment_video_add_cookie", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_comment_video_add_cookie", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_comment_video_add_cookie", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get43add5coo4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("找相似兜底跳转商城schema")
    public static final String getCOMMENT_JUMP_MALL_SCHEMA() {
        Object shopSetting = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dcomment_search%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_comment_jump_mall_schema", String.class, "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dcomment_search%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_commerce_comment_jump_mall_schema", obj, "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dcomment_search%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_comment_jump_mall_schema", String.class, "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dcomment_search%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get43jummal1sch1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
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
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get47dynapi1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("新版电商主播管理页Scheme配置")
    public static final C337100D3h getECOM_ANCHOR_MANAGE_SCHEME() {
        Object c337100D3h = new C337100D3h();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_anchor_manage_scheme", C337100D3h.class, c337100D3h, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c337100D3h = OptSettingManager.getShopSetting("ecom_anchor_manage_scheme", obj, c337100D3h);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_anchor_manage_scheme", C337100D3h.class, c337100D3h, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c337100D3h = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3anc1man6sch5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C337100D3h) c337100D3h;
    }

    @SettingPanel("提单页地址吸顶逻辑优化")
    public static final boolean getECOM_BUYNOW_CEILING_ADDRESS_CARD_OPT() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buy_now_ceiling_address_card_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buy_now_ceiling_address_card_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buy_now_ceiling_address_card_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3buy2ceiadd2car4opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("组件化提单页yata增量facade开关")
    public static final boolean getECOM_BUYNOW_DISABLE_INCREMENTAL_FACADE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buynow_disable_incremental_facade", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buynow_disable_incremental_facade", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buynow_disable_incremental_facade", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3buy2dis7inc5fac5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("Android 提单页自定义事件抽象化")
    public static final int getECOM_BUYNOW_SELF_EVENT_REFACTOR() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buy_now_self_event_refactor", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buy_now_self_event_refactor", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buy_now_self_event_refactor", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3buy2sel6evref2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("电商云端特征中心配置")
    public static final C346930Dc8 getECOM_CLOUD_FEATURE_CENTER_CONFIG() {
        Object c346930Dc8 = new C346930Dc8();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_cloud_feature_center_config", C346930Dc8.class, c346930Dc8, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c346930Dc8 = OptSettingManager.getShopSetting("ecom_cloud_feature_center_config", obj, c346930Dc8);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_cloud_feature_center_config", C346930Dc8.class, c346930Dc8, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c346930Dc8 = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3clo5fea3cencon7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C346930Dc8) c346930Dc8;
    }

    @SettingPanel("直播间讲解卡点击区域扩展")
    public static final boolean getECOM_LIVE_EXPLAIN_CARD_CLICK_AREA_EXTEND() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_live_explain_card_click_area_extend", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_live_explain_card_click_area_extend", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_live_explain_card_click_area_extend", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3liv1exp14car4cli5are1ext11", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("直播间讲解卡点击区域扩展大小")
    public static final int getECOM_LIVE_EXPLAIN_CARD_CLICK_AREA_EXTEND_SIZE() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_live_explain_card_click_area_extend_size", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_live_explain_card_click_area_extend_size", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_live_explain_card_click_area_extend_size", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3liv1exp14car4cli5are1ext11siz", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("商详页面恢复修复开关")
    public static final boolean getECOM_PDP_ENABLE_FIX_RESTORE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_fix_restore", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_pdp_enable_fix_restore", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_fix_restore", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3pdena1fix1res31", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商列tab重排2")
    public static final C2346001Glf getECOM_TAB_SORT_CONFIG() {
        Object c2346001Glf = new C2346001Glf();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_tab_sort_config", C2346001Glf.class, c2346001Glf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c2346001Glf = OptSettingManager.getShopSetting("ecom_tab_sort_config", obj, c2346001Glf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_tab_sort_config", C2346001Glf.class, c2346001Glf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c2346001Glf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3tab2sor2con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C2346001Glf) c2346001Glf;
    }

    @SettingPanel("禁止把Lynx图片替换为电商")
    public static final boolean getECOM_USE_ECOM_IMAGE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("forbid_use_ecom_image", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("forbid_use_ecom_image", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("forbid_use_ecom_image", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3use1eco1ima1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("ECTag模版预加载配置")
    public static final List<Map<String, Object>> getECTAG_PRELOAD_TEMPLATE() {
        boolean z = ECTagTemplatePreload.LIZ;
        Object shopSetting = ECTagTemplatePreload.LIZIZ;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_ectag_preload_template", List.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_ectag_preload_template", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_ectag_preload_template", List.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get61pre5tem2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (List) shopSetting;
    }

    @SettingPanel("Annie容器初始化电商Schema拼接")
    public static final ECAnnieSchemaSetting getEC_ANNNIE_SCHEME_APPEND_CONFIG() {
        Object eCAnnieSchemaSetting = new ECAnnieSchemaSetting(null);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_annie_scheme_append_config", ECAnnieSchemaSetting.class, eCAnnieSchemaSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                eCAnnieSchemaSetting = OptSettingManager.getShopSetting("ec_annie_scheme_append_config", obj, eCAnnieSchemaSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_annie_scheme_append_config", ECAnnieSchemaSetting.class, eCAnnieSchemaSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                eCAnnieSchemaSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getann6sch5app12con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (ECAnnieSchemaSetting) eCAnnieSchemaSetting;
    }

    @SettingPanel("品牌馆Router参数")
    public static final String getEC_BRAND_MALL_ROUTER_PARAMS() {
        Object shopSetting = "[\"page_modal\",\"enter_from\",\"previous_page\"]";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_brand_mall_router_params", String.class, "[\"page_modal\",\"enter_from\",\"previous_page\"]", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_brand_mall_router_params", obj, "[\"page_modal\",\"enter_from\",\"previous_page\"]");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_brand_mall_router_params", String.class, "[\"page_modal\",\"enter_from\",\"previous_page\"]", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getbra1mal1rou4par8", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("购物车底部猜喜防止提前曝光")
    public static final boolean getEC_CART_GUL_BOTTOM_EXPLORE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("cart_bottom_gul_explore_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("cart_bottom_gul_explore_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("cart_bottom_gul_explore_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcar2gulbot2exp19", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("购物车猜喜lynx模块url")
    public static final String getEC_CART_GUL_URL() {
        Object shopSetting = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/fe_reactlynx_ecommerce_yata_cart/gul/template/template.js";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("cart_recommend_lynx_resource", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/fe_reactlynx_ecommerce_yata_cart/gul/template/template.js", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("cart_recommend_lynx_resource", obj, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/fe_reactlynx_ecommerce_yata_cart/gul/template/template.js");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("cart_recommend_lynx_resource", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/fe_reactlynx_ecommerce_yata_cart/gul/template/template.js", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcar2gulurl1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("购物车首屏errorView优化")
    public static final boolean getEC_CART_OPT_ERROR_VIEW_ENABLE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("cart_opt_error_view_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("cart_opt_error_view_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("cart_opt_error_view_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcar2opt1err1vie1ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("购物车query失败时候主动query")
    public static final boolean getEC_CART_QUERY_TOAST() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("cart_query_toast", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("cart_query_toast", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("cart_query_toast", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcar2que4toa1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("购物车下拉刷新和全局loading互斥")
    public static final boolean getEC_CART_REFRESH_CHECK_LOADING_ENABLE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("cart_refresh_check_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("cart_refresh_check_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("cart_refresh_check_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcar2ref5cheloa9ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("购物车vmsdk启用")
    public static final boolean getEC_CART_VMSDK_ENABLE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("cart_vmsdk_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("cart_vmsdk_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("cart_vmsdk_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcar2vmsena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("收藏组件化页面配置")
    public static final C351910DkA getEC_COLLECT_PAGE_CONFIG() {
        Object c351910DkA = new C351910DkA(1000, 5, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, true, true, true, true, true);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_collect_page_config", C351910DkA.class, c351910DkA, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c351910DkA = OptSettingManager.getShopSetting("iesec_collect_page_config", obj, c351910DkA);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_collect_page_config", C351910DkA.class, c351910DkA, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c351910DkA = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcol9pag2con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C351910DkA) c351910DkA;
    }

    @SettingPanel("收藏模版预加载配置")
    public static final List<Map<String, Object>> getEC_COLLECT_SLICE_TEMPLATE() {
        Object shopSetting = C01LN.LIZ;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_collect_slice_templates", List.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_collect_slice_templates", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_collect_slice_templates", List.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcol9slitem2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (List) shopSetting;
    }

    @SettingPanel("商城金卡弹窗标题文案配置")
    public static final CommentTagInfo getEC_COMMENT_GOLD_CARD_INFO() {
        Object hostSettings;
        Object value;
        CommentTagInfo commentTagInfo = new CommentTagInfo();
        commentTagInfo.setTitle("抖音商城金卡");
        commentTagInfo.setContent("尊享百元专属券、退货运费券、商品95折、品牌95折等超多特权～");
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value = iShoppingPerfOptService.getValue("ec_comment_gold_card_dialog_info", commentTagInfo, true)) == null) {
                value = commentTagInfo;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_comment_gold_card_dialog_info", value, commentTagInfo);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            hostSettings = commentTagInfo;
            if (iShoppingPerfOptService2 != null) {
                Object value2 = iShoppingPerfOptService2.getValue("ec_comment_gold_card_dialog_info", commentTagInfo, true);
                hostSettings = commentTagInfo;
                if (value2 != null) {
                    hostSettings = value2;
                }
            }
        }
        return (CommentTagInfo) hostSettings;
    }

    @SettingPanel("评价等级弹窗")
    public static final CommentTagInfo getEC_COMMENT_RANK_DIALOG_INFO() {
        Object shopSetting = (CommentTagInfo) JsonUtil.INSTANCE.fromJson("{\"title\":\"好物评价官\",\"content\":\"升级好评评价官，更多权益在等你，快来晒出你的购物心得吧～\",\"schema\":\"sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_evaluation_aweme%2Flist%2Ftemplate.js%3Fenter_from%3Dproduct_detail&hide_nav_bar=1&hide_status_bar=0&status_bar_bg_color=white&load_taro=0&status_bar_color=black&trans_status_bar=1\"}", CommentTagInfo.class);
        if (shopSetting != null) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_comment_rank_dialog_info", CommentTagInfo.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_comment_rank_dialog_info", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_comment_rank_dialog_info", CommentTagInfo.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcom18ran2dia2inf2", "java/lang/Throwable", ProfileManager.VERSION);
            }
            CommentTagInfo commentTagInfo = (CommentTagInfo) shopSetting;
            if (commentTagInfo != null) {
                return commentTagInfo;
            }
        }
        Object shopSetting2 = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting2 = OptSettingManager.getShopSetting(" ec_comment_rank_dialog_info", ExperimentEntityUtiilKt.setting(" ec_comment_rank_dialog_info", CommentTagInfo.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting2 = ExperimentEntityUtiilKt.setting(" ec_comment_rank_dialog_info", CommentTagInfo.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getcom18ran2dia2inf2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (CommentTagInfo) shopSetting2;
    }

    @SettingPanel("eztf商详")
    public static final EZTFRouterConfig getEC_EZTF_PDP() {
        EZTFRouterConfig.Companion.getClass();
        Object eZTFRouterConfig = new EZTFRouterConfig(Boolean.FALSE);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_goods_detail_eztf_setting_key", EZTFRouterConfig.class, eZTFRouterConfig, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                eZTFRouterConfig = OptSettingManager.getShopSetting("iesec_goods_detail_eztf_setting_key", obj, eZTFRouterConfig);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_eztf_setting_key", EZTFRouterConfig.class, eZTFRouterConfig, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                eZTFRouterConfig = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "geteztpd", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (EZTFRouterConfig) eZTFRouterConfig;
    }

    @SettingPanel("商详找同款2.0体验优化")
    public static final int getEC_FIND_SAME_V2_REQUEST_OPT() {
        Object shopSetting = 1;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_find_same_v2_request_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_find_same_v2_request_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_find_same_v2_request_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getfin4sam1v2req1opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("修复商详价格刷新问题开关")
    public static final boolean getEC_FIX_PRICE_VIEW_SWITCH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_fix_price_refresh_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_fix_price_refresh_switch", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_fix_price_refresh_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getfix1pri8vie1swi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("修复外链进商详跳转相似品无法返回开关")
    public static final boolean getEC_FIX_SIMILAR_CANT_BACK_SWITCH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_fix_price_refresh_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_fix_price_refresh_switch", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_fix_price_refresh_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getfix1sim4can6bac3swi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("修复商详SKU自动锚定开关")
    public static final boolean getEC_FIX_SKU_DEFAULT_SWITCH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_fix_sku_default_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_fix_sku_default_switch", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_fix_sku_default_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getfix1sku1def1swi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("关注电商xtab容器url")
    public static final String getEC_FOLLOW_GROUP_LYNX_URL() {
        Object shopSetting = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/client_ecom_follow_store/app/template.js?theme_mode=2&follow_tab=1&follow_tab_fullscreen=0";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_follow_group_lynx_url", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/client_ecom_follow_store/app/template.js?theme_mode=2&follow_tab=1&follow_tab_fullscreen=0", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_follow_group_lynx_url", obj, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/client_ecom_follow_store/app/template.js?theme_mode=2&follow_tab=1&follow_tab_fullscreen=0");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_follow_group_lynx_url", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/ecom/lynx/client_ecom_follow_store/app/template.js?theme_mode=2&follow_tab=1&follow_tab_fullscreen=0", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getfol5gro2lynurl1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("内流预链接图片域名")
    public static final List<String> getEC_INFLOW_ENABLE_PRECONNECT() {
        Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_goods_feed_host_list", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyList = OptSettingManager.getShopSetting("ec_goods_feed_host_list", obj, objEmptyList);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_goods_feed_host_list", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyList = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getinf8ena1pre32", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (List) objEmptyList;
    }

    @SettingPanel("电商是否还能使用rifle")
    public static final boolean getEC_LEGACY_CAN_USE_RIFLE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_legacy_can_use_rifle", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_legacy_can_use_rifle", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_legacy_can_use_rifle", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getleg2can7use1rif2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商直播VmSdk网络监控实验开关")
    public static final boolean getEC_LIVE_ENABLE_API_JSVERIFY_HELPER() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_enable_api_jsverify_helper", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_enable_api_jsverify_helper", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_enable_api_jsverify_helper", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getliv1ena1api1jsvhel3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商直播间事件中心开关")
    public static final boolean getEC_LIVE_EVENT_CENTER_SWITCH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_event_center_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_event_center_switch", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_event_center_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getliv1evcenswi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商域直播预览流默认清晰度优化")
    public static final Map<String, String> getEC_LIVE_PLAYER_DEFAULT_RESOLUTION_CONFIG() {
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_live_player_default_resolution", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = OptSettingManager.getShopSetting("iesec_live_player_default_resolution", obj, objEmptyMap);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_live_player_default_resolution", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getliv1pla15def1res30con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Map) objEmptyMap;
    }

    @SettingPanel("电商域直播预览流清晰度档位校验白名单")
    public static final List<String> getEC_LIVE_PLAYER_RESOLUTION_CHECK_WHITE_LIST() {
        Object value;
        Object value2;
        Object objListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_mall_homepage_live_card_preview_native", "ec_mall_homepage_live_card_preview", "ec_feed_window", "ec_feed_shop"});
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_live_player_resolution_check_white_list", objListOf, true)) == null) {
                value2 = objListOf;
            }
            objListOf = OptSettingManager.getHostSettings("ec_live_player_resolution_check_white_list", value2, objListOf);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_live_player_resolution_check_white_list", objListOf, true)) != null) {
                objListOf = value;
            }
        }
        return (List) objListOf;
    }

    @SettingPanel("讲解回放页面消费优化")
    public static final int getEC_LIVE_REPLAY_PAGE_OPT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_live_replay_page_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_live_replay_page_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_live_replay_page_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getliv1rep3pag2opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("讲解回放支持多卡模式请求分页数量")
    public static final int getEC_LIVE_REPLAY_REQUEST_PAGE_SIZE() {
        Object shopSetting = 10;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_live_replay_request_page_size", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_live_replay_request_page_size", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_live_replay_request_page_size", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getliv1rep3req1pag2siz", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("Saas消息使用V2版本")
    public static final boolean getEC_LIVE_USE_MESSAGE_V2_DISABLED() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_use_message_v2_disabled", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_use_message_v2_disabled", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_use_message_v2_disabled", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getliv1use1mes2v2dis21", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("抖音&电商Slogan loading是否缓存到内存")
    public static final boolean getEC_LOADING_PERSISTENT_CACHE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_loading_persistent_cache", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_loading_persistent_cache", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_loading_persistent_cache", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getloa9per16cac1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("用户行为上报条件")
    public static final ECMActionConditionData getEC_MARKETING_ACTION_CONFIG() {
        Object shopSetting = (ECMActionConditionData) JsonUtil.INSTANCE.fromJson("{}", ECMActionConditionData.class);
        if (shopSetting != null) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_action_condition_config", ECMActionConditionData.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_commerce_action_condition_config", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_action_condition_config", ECMActionConditionData.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getmar9act7con7", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ECMActionConditionData eCMActionConditionData = (ECMActionConditionData) shopSetting;
            if (eCMActionConditionData != null) {
                return eCMActionConditionData;
            }
        }
        Object shopSetting2 = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting2 = OptSettingManager.getShopSetting(" ec_commerce_action_condition_config", ExperimentEntityUtiilKt.setting(" ec_commerce_action_condition_config", ECMActionConditionData.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting2 = ExperimentEntityUtiilKt.setting(" ec_commerce_action_condition_config", ECMActionConditionData.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getmar9act7con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (ECMActionConditionData) shopSetting2;
    }

    @SettingPanel("订单列表和订单搜索页面配置")
    public static final OrderListSettingConfig getEC_ORDER_CONFIG() {
        Object shopSetting;
        Object orderListSettingConfig = new OrderListSettingConfig("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/yata_gul_container/app/template.js", "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Fffh.jinritemai.com%2Fforest%2Frender%2Ffe%2Ftemplate%2Fchannel%2Fecommerce_orders_yata%2Fhtml%2Fsearch_gyl.html%3F__pia_manifest__%3D%257B%2522page_name%2522%253A%2522search_gyl%2522%252C%2522public_path%2522%253A%2522https%253A%252F%252Flf-webcast-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252F10181%252Fgecko%252Fresource%252Fecommerce_orders_yata%252F%2522%257D&disable_host_jsb_method=1&disable_thread_spread=1&warmup_pia_worker=1&loader_name=forest&hide_nav_bar=1&status_bar_color=black&trans_status_bar=1&web_bg_color=%23FFFFFF&disable_input_scroll=1&use_pia=1&use_wk_falcon=1", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecommerce_lynx_event_page/lynx/views/app/template.js", false, true, 300, false, false, false, 1000L, false, 2000L, false, true);
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_order_config", OrderListSettingConfig.class, orderListSettingConfig, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_order_config", obj, orderListSettingConfig);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_config", OrderListSettingConfig.class, orderListSettingConfig, Setting.INSTANCE.isSticky());
                shopSetting = obj2;
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                    shopSetting = obj2;
                }
            }
            orderListSettingConfig = shopSetting;
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1con7", "java/lang/Throwable", ProfileManager.VERSION);
            return (OrderListSettingConfig) orderListSettingConfig;
        }
        return (OrderListSettingConfig) orderListSettingConfig;
    }

    @SettingPanel("订单列表大字模式_新")
    public static final boolean getEC_ORDER_LIST_BIG_FONT() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("orderlist_enable_big_font", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("orderlist_enable_big_font", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("orderlist_enable_big_font", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1lis1big1fon1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("订单列表缓存配置")
    public static final OrderCacheConfig getEC_ORDER_LIST_CACHE_CONFIG() {
        Object orderCacheConfig = new OrderCacheConfig(86400, false, 3, OrderCacheConfig.DEFAULT_BLACK_LIST, false);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_order_list_cache_config", OrderCacheConfig.class, orderCacheConfig, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                orderCacheConfig = OptSettingManager.getShopSetting("iesec_order_list_cache_config", obj, orderCacheConfig);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_list_cache_config", OrderCacheConfig.class, orderCacheConfig, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                orderCacheConfig = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_ORDER_LIST_CACHE_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (OrderCacheConfig) orderCacheConfig;
    }

    @SettingPanel("订单列表首屏耗时优化")
    public static final boolean getEC_ORDER_LIST_DURATION_PERF() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_order_list_duration_perf", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_order_list_duration_perf", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_list_duration_perf", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1lis1durper3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("订单列表商品卡扩展修复")
    public static final boolean getEC_ORDER_LIST_EXPAND() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_order_product_expand", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_order_product_expand", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_product_expand", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1lis1exp20", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("订单列表组件化流式请求tab_id控制")
    public static final List<Integer> getEC_ORDER_LIST_STREAM_TAB() {
        Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_ecommerce_order_stream_tab_config", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyList = OptSettingManager.getShopSetting("iesec_ecommerce_order_stream_tab_config", obj, objEmptyList);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_ecommerce_order_stream_tab_config", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyList = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1lis1str21tab2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (List) objEmptyList;
    }

    @SettingPanel("订单列表和订单搜索结果模版预加载配置")
    public static final List<Map<String, Object>> getEC_ORDER_SLICE_TEMPLATE() {
        Object shopSetting = C360901Lo.LIZ;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_order_slice_templates", List.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_order_slice_templates", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_slice_templates", List.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1slitem2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (List) shopSetting;
    }

    @SettingPanel("商详收藏去掉 law check 兜底")
    public static final boolean getEC_PDP_COLLECT_DISABLE_LAW_CHECK() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_collect_disable_law_check", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_collect_disable_law_check", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_collect_disable_law_check", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdcol9dis7law1che", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("修复商详猜喜 Fling 问题")
    public static final boolean getEC_PDP_FIX_GUL_FLING() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_fix_gul_fling", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_fix_gul_fling", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_fix_gul_fling", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_PDP_FIX_GUL_FLING", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("修复商详猜喜滑动问题")
    public static final boolean getEC_PDP_FIX_GUL_SCROLL() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_fix_gul_scroll", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_fix_gul_scroll", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_fix_gul_scroll", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdfix1gulscr9", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("预加载强制走pack")
    public static final boolean getEC_PDP_FORCE_PRELOAD_USE_PACK() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_force_preload_use_pack", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_force_preload_use_pack", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_force_preload_use_pack", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdfor10pre5use1pac3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详 Task 执行顺序优化-兜底开关")
    public static final boolean getEC_PDP_TASK_OPT_SETTING() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_task_execute_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_task_execute_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_task_execute_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdtas3opt1set4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详修复高斯模糊 crash 问题-兜底开关")
    public static final boolean getEC_PDP_TRY_FIX_BLUR_CRASH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_try_fix_blur_crash", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_try_fix_blur_crash", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_try_fix_blur_crash", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdtry1fix1blu4cra1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商品卡移除无用蒙层")
    public static final boolean getEC_PROMOTION_CARD_REMOVE_MASK() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_promotion_card_remove_mask", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_promotion_card_remove_mask", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_promotion_card_remove_mask", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpro29car4rem3mas1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商saas接入直播小窗")
    public static final int getEC_SAAS_LIVE_WINDOW_ENBLE() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_saas_live_window_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_saas_live_window_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_saas_live_window_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getsaa1liv1winenb", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("店铺第三方组件性能检测配置")
    public static final String getEC_SHOP_PREVIEW_PERF_CONFIG() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_preview_perf_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_preview_perf_config", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_preview_perf_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getsho3pre31per3con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("sku加购引导的频控逻辑")
    public static final List<String> getEC_SKU_ADD_CART_GUIDE_CONFIG() {
        Object objListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ProfileManager.VERSION, "4", "7"});
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("sku_add_cart_guide_config", List.class, objListOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objListOf = OptSettingManager.getShopSetting("sku_add_cart_guide_config", obj, objListOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("sku_add_cart_guide_config", List.class, objListOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objListOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getsku1add5car2guicon7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (List) objListOf;
    }

    @SettingPanel("Sku组件化页面配置")
    public static final C351890Dk8 getEC_SKU_PAGE_CONFIG() {
        Object c351890Dk8 = new C351890Dk8(1000, 5, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, true, true);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_sku_page_config", C351890Dk8.class, c351890Dk8, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c351890Dk8 = OptSettingManager.getShopSetting("iesec_sku_page_config", obj, c351890Dk8);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_sku_page_config", C351890Dk8.class, c351890Dk8, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c351890Dk8 = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getsku1pag2con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C351890Dk8) c351890Dk8;
    }

    @SettingPanel("SKU模版预加载配置")
    public static final List<Map<String, Object>> getEC_SKU_SLICE_TEMPLATE() {
        Object shopSetting = C01LM.LIZ;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_sku_slice_templates", List.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_sku_slice_templates", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_sku_slice_templates", List.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getsku1slitem2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (List) shopSetting;
    }

    @SettingPanel("Tabkit 优化配置")
    public static final String getEC_TABKIT_API_CACHE_CONFIG() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_tabkit_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_tabkit_config", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_tabkit_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "gettab8api1cac1con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("TabKit Router固定参数")
    public static final String getEC_TAB_KIT_ROUTER_PARAMS() {
        Object shopSetting = "[\"anchor_tab_id\"]";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_tabkit_api_param_keys", String.class, "[\"anchor_tab_id\"]", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_tabkit_api_param_keys", obj, "[\"anchor_tab_id\"]");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_tabkit_api_param_keys", String.class, "[\"anchor_tab_id\"]", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "gettab2kit1rou4par8", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("电商使用Annie Component")
    public static final boolean getEC_USE_ANNIE_COMPONENT() {
        Object objValueOf = Boolean.valueOf(ECAppInfoService.INSTANCE.isLegou());
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_use_annie_component", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = OptSettingManager.getShopSetting("ec_use_annie_component", obj, objValueOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_use_annie_component", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getuse1ann5com34", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @SettingPanel("橱窗动态强插gap")
    public static final int getEC_WINDOW_DYNAMIC_INSERT_CARD_GAP() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_dynamic_insert_card_gap", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_dynamic_insert_card_gap", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_dynamic_insert_card_gap", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getwindynins11car4gap1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("橱猜喜商品卡动态强插")
    public static final int getEC_WINDOW_DYNAMIC_INSERT_CARD_ON_GUESS_PRODUCT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_guess_you_like_show_window_vane", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_guess_you_like_show_window_vane", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_guess_you_like_show_window_vane", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getwindynins11car4ongue2pro9", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("橱窗普通商品卡动态强插")
    public static final int getEC_WINDOW_DYNAMIC_INSERT_CARD_ON_NORMAL_PRODUCT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_recommend_show_window_vane", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_recommend_show_window_vane", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_recommend_show_window_vane", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getwindynins11car4onnor3pro9", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("橱窗商品图片预加载")
    public static final int getEC_WINDOW_IMAGE_PRELOAD_ENABLE() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_window_image_preload_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_window_image_preload_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_window_image_preload_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getwinima1pre5ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("橱窗单列商卡强制打开扩展模块")
    public static final boolean getEC_WINDOW_SUPPORT_EXT_AREA() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_product_use_ext_module", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_product_use_ext_module", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_product_use_ext_module", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getwinsup3ext12are1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("橱窗使用电商entranceInfoSdk")
    public static final boolean getEC_WINDOW_USE_ENTRANCE_INFO_SDK() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_use_entrance_info_sdk", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_use_entrance_info_sdk", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_use_entrance_info_sdk", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getwinuse1ent7inf2sdk", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("橱窗视频商卡使用电商播放器")
    public static final boolean getEC_WINDOW_VIDEO_PRODUCT_USE_EC_PLAYER() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_video_product_use_ec_player", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_video_product_use_ec_player", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_video_product_use_ec_player", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getwinvidpro9use1ec1pla15", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("Yata小飞狗消息上报配置")
    public static final Map<String, Object> getEC_YATA_LARK_REPORT_CONFIG() {
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_yata_lark_report_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = OptSettingManager.getShopSetting("iesec_yata_lark_report_config", obj, objEmptyMap);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_yata_lark_report_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getyalar4rep6con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Map) objEmptyMap;
    }

    @SettingPanel("Yata事件上报配置")
    public static final Map<String, Object> getEC_YATA_REPORT_CONFIG() {
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_yata_report_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = OptSettingManager.getShopSetting("iesec_yata_report_config", obj, objEmptyMap);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_yata_report_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getyarep6con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Map) objEmptyMap;
    }

    @SettingPanel("是否打开小时达商详改版功能端上开关")
    public static final boolean getENABLE_INSTANT_REVISION() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_enable_instant_revision", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_enable_instant_revision", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_enable_instant_revision", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get8ins14rev7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("页面关闭时给所有容器发送页面关闭状态开关")
    public static final boolean getENABLE_SEND_VISIBILITY_TO_ALL_BOTTOM_LYNX() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_enable_send_visibility_to_all_bottom_lynx", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_enable_send_visibility_to_all_bottom_lynx", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_enable_send_visibility_to_all_bottom_lynx", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get8sen8vis4toall4bot2lyn", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("底部Lynx组件页面可见状态事件发送开关")
    public static final boolean getENABLE_SEND_VISIBILITY_TO_BOTTOM_LYNX() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_enable_send_visibility_to_bottom_lynx", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_enable_send_visibility_to_bottom_lynx", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_enable_send_visibility_to_bottom_lynx", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get8sen8vis4tobot2lyn", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("standard_product_marketing_param埋点优化")
    public static final boolean getENABLE_STANDARD_TRACK_PARAMS_REFACTOR() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_standard_track_params_refactor_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_standard_track_params_refactor_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_standard_track_params_refactor_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get8sta26tra15par8ref2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("极致提单页底部padding")
    public static final boolean getENABLE_UPDATE_ULTIMATE_BUY_RECYCLERVIEW_PADDING() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("enable_update_ultimate_buy_recycler_view_padding", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("enable_update_ultimate_buy_recycler_view_padding", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("enable_update_ultimate_buy_recycler_view_padding", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getENABLE_UPDATE_ULTIMATE_BUY_RECYCLERVIEW_PADDING", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商城关注tab首屏直")
    public static final int getENABLE_XTAB_FOLLOW_PAGE_OPT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("enable_xtab_follow_page_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("enable_xtab_follow_page_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("enable_xtab_follow_page_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get8xtfol5pag2opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    public static final boolean getFORCE_PREFETCH_PROMOTION_LIST_DATA() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("force_prefetch_promotion_list_data", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("force_prefetch_promotion_list_data", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("force_prefetch_promotion_list_data", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get41pre21pro29lis1dat1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("提单页 H5 组件化预请求")
    public static final boolean getIEC_BUYNOW_H5_PRE_FETCH() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buynow_h5_prefetch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buynow_h5_prefetch", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buynow_h5_prefetch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get22buy2h5pre22fet4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("提单页防暴击")
    public static final boolean getIEC_BUYNOW_ORDER_SUBMIT_REPEAT() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buynow_order_submit_repeat", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buynow_order_submit_repeat", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buynow_order_submit_repeat", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get22buy2ord1sub11rep18", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("地址SDK轻量级定位优化")
    public static final AddressSDKLightLocateAB getIESEC_ADDRESS_SDK_OPT_LIGHT_LOCATE() {
        Object addressSDKLightLocateAB = new AddressSDKLightLocateAB(0, 1000, true, true);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_address_sdk_opt_light_locate", AddressSDKLightLocateAB.class, addressSDKLightLocateAB, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                addressSDKLightLocateAB = OptSettingManager.getShopSetting("iesec_address_sdk_opt_light_locate", obj, addressSDKLightLocateAB);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_address_sdk_opt_light_locate", AddressSDKLightLocateAB.class, addressSDKLightLocateAB, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                addressSDKLightLocateAB = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2add2sdkopt1lig3loc6", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (AddressSDKLightLocateAB) addressSDKLightLocateAB;
    }

    @SettingPanel("地址 SDK 请求优化")
    public static final int getIESEC_ADDRESS_SDK_OPT_REQUEST() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_address_sdk_opt_request", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_address_sdk_opt_request", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_address_sdk_opt_request", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getIESEC_ADDRESS_SDK_OPT_REQUEST", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("提单页 参数校验接入 增加")
    public static final BuyNowSettingConfig getIESEC_BUY_NOW_CONFIG() {
        Object buyNowSettingConfig = new BuyNowSettingConfig(false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"all_products", "product_click_index", "product_click_event", "type", "is_scroll", "add_on_desc", MiPushMessage.KEY_TITLE, "products"}));
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_buynow_config", BuyNowSettingConfig.class, buyNowSettingConfig, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                buyNowSettingConfig = OptSettingManager.getShopSetting("iesec_buynow_config", obj, buyNowSettingConfig);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_buynow_config", BuyNowSettingConfig.class, buyNowSettingConfig, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                buyNowSettingConfig = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2buy1now1con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (BuyNowSettingConfig) buyNowSettingConfig;
    }

    @SettingPanel("电商优惠券面板schema下发")
    public static final String getIESEC_COUPON_PANEL_SCHEMA() {
        Object shopSetting = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_coupon_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_coupon_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_coupon_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_coupon_panel_schema", obj, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_coupon_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_coupon_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_coupon_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&mask_alpha=0.5&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2cou5pan3sch1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("电商商详直播容器Schema下发")
    public static final String getIESEC_GOODSDETAIL_HYBRID_SETTING() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_goodsdetail_hybrid_setting", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_goodsdetail_hybrid_setting", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_goodsdetail_hybrid_setting", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2goo3hybset4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("线上sku逻辑优化")
    public static final boolean getIESEC_ONLINE_SKU_OPTIMIZE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_online_sku_optimize", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_online_sku_optimize", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_online_sku_optimize", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2onl2sku1opt6", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("修复小窗释放问题开关")
    public static final boolean getIESEC_PDP_ENABLE_FIX_LIVE_FLOAT() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_enable_fix_live_float", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_enable_fix_live_float", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_enable_fix_live_float", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2pdena1fix1liv1flo3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详切品展示策略频控实验")
    public static final C362930E4q getIESEC_PDP_LIVE_SWITCH_SHOW_STRATEGY() {
        Object c362930E4q = new C362930E4q();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("time_control_strategy", C362930E4q.class, c362930E4q, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c362930E4q = OptSettingManager.getShopSetting("time_control_strategy", obj, c362930E4q);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("time_control_strategy", C362930E4q.class, c362930E4q, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c362930E4q = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2pdliv1swisho11str11", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C362930E4q) c362930E4q;
    }

    @SettingPanel("延迟 x 帧 pre_render 提单页")
    public static final int getIESEC_PDP_PRERENDER_FRAME_COUNT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buynow_h5_pdp_prerender_frame_count", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buynow_h5_pdp_prerender_frame_count", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buynow_h5_pdp_prerender_frame_count", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2pdpre15fra2cou3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("sku使用新的schema处理链路")
    public static final boolean getIESEC_SKU_USE_NEW_SCHEMA_HELPER() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_sku_use_new_schema_helper", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_sku_use_new_schema_helper", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_sku_use_new_schema_helper", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2sku1use1newsch1hel3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("提单订单首屏性能埋点降采样上报控制")
    public static final float getIESEC_TRADE_TTI_SAMPLING_RATE() {
        Object objValueOf = Float.valueOf(0.1f);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_trade_tti_sampling_rate", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = OptSettingManager.getShopSetting("iesec_trade_tti_sampling_rate", obj, objValueOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_trade_tti_sampling_rate", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2tra34ttisam6rat3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) objValueOf).floatValue();
    }

    @SettingPanel("小时达sku组件化新架构实验")
    public static final C01P3 getIES_EC_SKU_FORCE_SWITCH_YATA() {
        Object c01p3 = new C01P3(null);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ies_ec_sku_force_switch_yata", C01P3.class, c01p3, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c01p3 = OptSettingManager.getShopSetting("ies_ec_sku_force_switch_yata", obj, c01p3);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ies_ec_sku_force_switch_yata", C01P3.class, c01p3, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c01p3 = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get73ec1sku1for10swiya", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C01P3) c01p3;
    }

    @SettingPanel("内流兜底跳转评论schema")
    public static final String getINFLOW_FEED_JUMP_COMMENT_SCHEMA() {
        Object shopSetting = "sslocal://ec_goods_comment/?comment_entrance=product_flow_page&show_header=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_inflow_feed_jump_comment_schema", String.class, "sslocal://ec_goods_comment/?comment_entrance=product_flow_page&show_header=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_commerce_inflow_feed_jump_comment_schema", obj, "sslocal://ec_goods_comment/?comment_entrance=product_flow_page&show_header=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_inflow_feed_jump_comment_schema", String.class, "sslocal://ec_goods_comment/?comment_entrance=product_flow_page&show_header=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get14fee1jumcom18sch1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("内流兜底跳转商城schema")
    public static final String getINFLOW_FEED_JUMP_MALL_SCHEMA() {
        Object shopSetting = "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dproduct_flow_page_top%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_inflow_feed_jump_mall_schema", String.class, "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dproduct_flow_page_top%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_commerce_inflow_feed_jump_mall_schema", obj, "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dproduct_flow_page_top%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_inflow_feed_jump_mall_schema", String.class, "sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js%3Fenter_from%3Dproduct_flow_page_top%26origin_type%3D9902090000&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get14fee1jummal1sch1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("短视频内流页FPS优化")
    public static final int getINNER_FLOW_FPS_OPT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_inner_flow_fps_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_inner_flow_fps_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_inner_flow_fps_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get32flo4fpsopt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("法务弹窗文案")
    public static final String getLAW_HINT_DIALOG_DESC() {
        Object shopSetting = "{\"main_title\":\"服务授权\",\"desc\":\"同意授权小店获取你的账号信息（昵称、头像信息）\",\"agree_desc\":\"已经阅读并同意%laws_placeholder及%laws_placeholder\",\"laws\":[{\"link\":\"https://school.jinritemai.com/doudian/web/article/104868?noNav=true&from=douyin_shop_detail\",\"title\":\"《平台用户协议》\"},{\"link\":\"https://school.jinritemai.com/doudian/web/article/104870?noNav=true&from=douyin_shop_detail\",\"title\":\"《平台隐私政策》\"}],\"confirm\":\"授权\",\"later\":\"下次再说\"}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_disclaimer_description_new", String.class, "{\"main_title\":\"服务授权\",\"desc\":\"同意授权小店获取你的账号信息（昵称、头像信息）\",\"agree_desc\":\"已经阅读并同意%laws_placeholder及%laws_placeholder\",\"laws\":[{\"link\":\"https://school.jinritemai.com/doudian/web/article/104868?noNav=true&from=douyin_shop_detail\",\"title\":\"《平台用户协议》\"},{\"link\":\"https://school.jinritemai.com/doudian/web/article/104870?noNav=true&from=douyin_shop_detail\",\"title\":\"《平台隐私政策》\"}],\"confirm\":\"授权\",\"later\":\"下次再说\"}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_disclaimer_description_new", obj, "{\"main_title\":\"服务授权\",\"desc\":\"同意授权小店获取你的账号信息（昵称、头像信息）\",\"agree_desc\":\"已经阅读并同意%laws_placeholder及%laws_placeholder\",\"laws\":[{\"link\":\"https://school.jinritemai.com/doudian/web/article/104868?noNav=true&from=douyin_shop_detail\",\"title\":\"《平台用户协议》\"},{\"link\":\"https://school.jinritemai.com/doudian/web/article/104870?noNav=true&from=douyin_shop_detail\",\"title\":\"《平台隐私政策》\"}],\"confirm\":\"授权\",\"later\":\"下次再说\"}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_disclaimer_description_new", String.class, "{\"main_title\":\"服务授权\",\"desc\":\"同意授权小店获取你的账号信息（昵称、头像信息）\",\"agree_desc\":\"已经阅读并同意%laws_placeholder及%laws_placeholder\",\"laws\":[{\"link\":\"https://school.jinritemai.com/doudian/web/article/104868?noNav=true&from=douyin_shop_detail\",\"title\":\"《平台用户协议》\"},{\"link\":\"https://school.jinritemai.com/doudian/web/article/104870?noNav=true&from=douyin_shop_detail\",\"title\":\"《平台隐私政策》\"}],\"confirm\":\"授权\",\"later\":\"下次再说\"}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get17hin1dia2des11", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("自播进店引导文案配置")
    public static final String getLIVE_ENTER_STORE_TIPS() {
        Object shopSetting = "{\n  \"pullDownTipText\": \"下拉返回直播间\",\n  \"pullUpTipText\": \"上拉进入店铺\"\n}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_livefusion_tips", String.class, "{\n  \"pullDownTipText\": \"下拉返回直播间\",\n  \"pullUpTipText\": \"上拉进入店铺\"\n}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_livefusion_tips", obj, "{\n  \"pullDownTipText\": \"下拉返回直播间\",\n  \"pullUpTipText\": \"上拉进入店铺\"\n}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_livefusion_tips", String.class, "{\n  \"pullDownTipText\": \"下拉返回直播间\",\n  \"pullUpTipText\": \"上拉进入店铺\"\n}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get45ent3sto5tip2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("讲解回放倍速播放和直播入口实验")
    public static final int getLIVE_REPLAY_OPTIMIZE() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("live_replay_optimize", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("live_replay_optimize", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("live_replay_optimize", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get45rep3opt6", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("商城Lynx半屏页NativePrefetch配置")
    public static final String getLYNX_POPUP_NATIVE_PREFETCH_CONFIG() {
        Object shopSetting = "";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("lynx_popup_native_prefetch_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("lynx_popup_native_prefetch_config", obj, "");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("lynx_popup_native_prefetch_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get71pop4nat5pre21con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("商城内流指示器样式")
    public static final boolean getMALL_PRODUCT_INFLOW_INDICATOR_STYLE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_mall_inflow_auto_slide", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_mall_inflow_auto_slide", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_mall_inflow_auto_slide", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get30pro9inf8ind3sty1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商城首页关注tab优化配置")
    public static final String getMALL_SHOP_MOMENT_CONFIG() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("mall_shop_moment_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("mall_shop_moment_config", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("mall_shop_moment_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get30sho3mom1con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("NaPrefetch预加载缓存配置")
    public static final C608002Ip getNA_PREFETCH_REUSE_CONFIG() {
        Object c608002Ip = new C608002Ip(null);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("na_prefetch_reuse_config", C608002Ip.class, c608002Ip, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c608002Ip = OptSettingManager.getShopSetting("na_prefetch_reuse_config", obj, c608002Ip);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("na_prefetch_reuse_config", C608002Ip.class, c608002Ip, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c608002Ip = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getNA_PREFETCH_REUSE_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C608002Ip) c608002Ip;
    }

    @SettingPanel("商详bst上报配置")
    public static final boolean getPDP_BST_REPORT_CONFIG() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("pdp_bst_control", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("pdp_bst_control", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("pdp_bst_control", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4bst1rep6con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详性能优化-Slice 布局优化")
    public static final int getPDP_ENTER_PERF_OPT_SLICE_LAYOUT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_slice_layout", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_pdp_perf_opt_slice_layout", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_slice_layout", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4ent3per3opt1slilay2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("商详筛查未接入btm点位的埋点")
    public static final boolean getPDP_FILTER_STD_EVENT() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("pdp_filter_std_event_missing", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("pdp_filter_std_event_missing", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("pdp_filter_std_event_missing", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getPDP_FILTER_STD_EVENT", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详店铺推荐商品卡曝光点击去掉entrance_info")
    public static final boolean getPDP_RECOMMEND_GOODS_REMOVE_ENTRANCE_INFO() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("pdp_recommend_goods_remove_entrance_info", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("pdp_recommend_goods_remove_entrance_info", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("pdp_recommend_goods_remove_entrance_info", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4rec11goo2rem3ent7inf2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详slice模块数据merge逻辑优化")
    public static final boolean getPDP_SLICE_MERGE_DATA_OPT() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("pdp_slice_merge_data_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("pdp_slice_merge_data_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("pdp_slice_merge_data_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4slimer4dat1opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("讲解回放多码率开关")
    public static final boolean getPLAY_BACK_VIDEO_MBR_SWITCH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_playback_video_mbr_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_playback_video_mbr_switch", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_playback_video_mbr_switch", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get72bac3vidmbswi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("PriceView 统一重构")
    public static final boolean getPRICE_VIEW_REFACTOR() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shopping_priceview_refactor", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shopping_priceview_refactor", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shopping_priceview_refactor", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get64vie1ref2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("商详猜喜预请求偏移量")
    public static final float getPRODUCT_DETAIL_PRELOAD_THRESHOLD() {
        Object objValueOf = Float.valueOf(1.0f);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_gd_gyl_offset_multi_screen_w", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = OptSettingManager.getShopSetting("iesec_gd_gyl_offset_multi_screen_w", obj, objValueOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_gd_gyl_offset_multi_screen_w", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get21det3pre5thr5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) objValueOf).floatValue();
    }

    @SettingPanel("商详猜喜预请求偏移量V2")
    public static final float getPRODUCT_DETAIL_PRELOAD_THRESHOLD_V2() {
        Object objValueOf = Float.valueOf(Float.MIN_VALUE);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_gd_gyl_offset_multi_screen_w_v2", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = OptSettingManager.getShopSetting("iesec_gd_gyl_offset_multi_screen_w_v2", obj, objValueOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_gd_gyl_offset_multi_screen_w_v2", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get21det3pre5thr5v2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) objValueOf).floatValue();
    }

    @SettingPanel("Rifle性能监控白名单")
    public static final C337070D3e getRIFLE_MONITOR_WHITE_LIST() {
        Object shopSetting;
        C337070D3e c337070D3e = new C337070D3e();
        c337070D3e.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"fe_lynx_commerce_buynow", "fe_lynx_commerce_central"}));
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shopping_rifle_monitor_white_list", C337070D3e.class, c337070D3e, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shopping_rifle_monitor_white_list", obj, c337070D3e);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shopping_rifle_monitor_white_list", C337070D3e.class, c337070D3e, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get62monwhi1lis1", "java/lang/Throwable", ProfileManager.VERSION);
            shopSetting = c337070D3e;
        }
        return (C337070D3e) shopSetting;
    }

    @SettingPanel("Saas商城配置")
    public static final String getSAAS_MALL_CONFIG() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_saas_mall_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_saas_mall_config", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_saas_mall_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get66mal1con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("小黄车红点展示")
    public static final int getSHOPPING_CART_SHOW_RED_DOT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_cart_show_red_dot", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_cart_show_red_dot", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_cart_show_red_dot", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get46car2sho11red6dot1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("中台实验值预取缓存")
    public static final ECSettingsConfig getSHOPPING_SHOP_SETTINGS_OPT_CONFIG() {
        Object eCSettingsConfig = new ECSettingsConfig(false, false, 0L, 0, 200L);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_shop_settings_opt_config", ECSettingsConfig.class, eCSettingsConfig, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                eCSettingsConfig = OptSettingManager.getShopSetting("ecom_shop_settings_opt_config", obj, eCSettingsConfig);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_shop_settings_opt_config", ECSettingsConfig.class, eCSettingsConfig, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                eCSettingsConfig = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get46sho3set17opt1con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (ECSettingsConfig) eCSettingsConfig;
    }

    @SettingPanel("超市小时达地址未设置提示弹窗")
    public static final ECResultDialogContentVO getSHOP_HOUR_ADDRESS_NOTICE_DIALOG() {
        Object shopSetting = (ECResultDialogContentVO) JsonUtil.INSTANCE.fromJson("{\"title\":\"请先设置收货地址\",\"content\":\"为确保收货地址在门店可配送范围内，请先设置地址再选购\",\"confirm\":\"我知道了\",\"cancel\":\"取消\",\"url\":\"https://ffh.jinritemai.com/render/transfer?page_key=a1.b0440&enter_from=live&support_select=1&new_source_type=live&need_show_poi=1\"}", ECResultDialogContentVO.class);
        if (shopSetting != null) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_live_address_alert_config", ECResultDialogContentVO.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_live_address_alert_config", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_address_alert_config", ECResultDialogContentVO.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get5hou2add2not5dia2", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ECResultDialogContentVO eCResultDialogContentVO = (ECResultDialogContentVO) shopSetting;
            if (eCResultDialogContentVO != null) {
                return eCResultDialogContentVO;
            }
        }
        Object shopSetting2 = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting2 = OptSettingManager.getShopSetting(" ec_live_address_alert_config", ExperimentEntityUtiilKt.setting(" ec_live_address_alert_config", ECResultDialogContentVO.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting2 = ExperimentEntityUtiilKt.setting(" ec_live_address_alert_config", ECResultDialogContentVO.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get5hou2add2not5dia2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (ECResultDialogContentVO) shopSetting2;
    }

    @SettingPanel("店铺Lynx JSB管控配置规则")
    public static final String getSHOP_HYBRID_SECURITY_CONFIG() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_hybrid_security_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_hybrid_security_config", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_hybrid_security_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get5hybsec7con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("店铺lynx jsb管控开关")
    public static final String getSHOP_HYBRID_SECURITY_SWITCH() {
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_hybrid_security_switch", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_hybrid_security_switch", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_hybrid_security_switch", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get5hybsec7swi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("找相似功能说明落地页")
    public static final ECSimilarProductFunctionDescriptionViewUri getSIMILAR_PRODUCT_FUNCTION_DESCRIPTION_VIEW_URI() {
        Object shopSetting = (ECSimilarProductFunctionDescriptionViewUri) JsonUtil.INSTANCE.fromJson("{\"white_background_uri\":\"sslocal://webcast_lynxview?type=popup&height_percent=73&gravity=bottom&mask_alpha=0.5&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecommerce_address_aweme%2Faddress%2Flist%2Ftemplate.js&disable_input_scroll=1&window_floating=0&intercept_back=1&add_safe_area_height=0&input_smart_scroll=0&screen_size_adaptation=1&hide_nav_bar=1&status_bar_color=black&trans_status_bar=1&web_bg_color=%23ffffffff&top_level=1&use_real_screen_height=1&enter_from=live&new_source_type=live&enter_from_live_saas=&support_select=1&selected_id=&product_id=&shop_id=&previous_new_source_type=&need_show_poi=1&session_id=&store_id=&select_area_type=&hourly_purchase_shop_id=\"}", ECSimilarProductFunctionDescriptionViewUri.class);
        if (shopSetting != null) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_similar_product_function_description_view_uri", ECSimilarProductFunctionDescriptionViewUri.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_commerce_similar_product_function_description_view_uri", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_similar_product_function_description_view_uri", ECSimilarProductFunctionDescriptionViewUri.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get44pro9fun3des7vie1uri1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ECSimilarProductFunctionDescriptionViewUri eCSimilarProductFunctionDescriptionViewUri = (ECSimilarProductFunctionDescriptionViewUri) shopSetting;
            if (eCSimilarProductFunctionDescriptionViewUri != null) {
                return eCSimilarProductFunctionDescriptionViewUri;
            }
        }
        Object shopSetting2 = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting2 = OptSettingManager.getShopSetting(" ec_commerce_similar_product_function_description_view_uri", ExperimentEntityUtiilKt.setting(" ec_commerce_similar_product_function_description_view_uri", ECSimilarProductFunctionDescriptionViewUri.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting2 = ExperimentEntityUtiilKt.setting(" ec_commerce_similar_product_function_description_view_uri", ECSimilarProductFunctionDescriptionViewUri.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get44pro9fun3des7vie1uri1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (ECSimilarProductFunctionDescriptionViewUri) shopSetting2;
    }

    @SettingPanel("Slice Forest实例配置优化")
    public static final boolean getSLICE_FOREST_CONFIG_OPT() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_slice_forest_config_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_slice_forest_config_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_slice_forest_config_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get11for13con7opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("TabkitDebugTool")
    public static final String getTABKIT_DEBUG_TOOL_BUNDLE_URL() {
        Object shopSetting = "aweme://lynxview/?surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2F10180%2Fgecko%2Fresource%2Fecommerce_tabkit_aweme%2Fcontrol_panel%2Ftemplate.js";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("tabkit_debug_tool_bundle_url", String.class, "aweme://lynxview/?surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2F10180%2Fgecko%2Fresource%2Fecommerce_tabkit_aweme%2Fcontrol_panel%2Ftemplate.js", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("tabkit_debug_tool_bundle_url", obj, "aweme://lynxview/?surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2F10180%2Fgecko%2Fresource%2Fecommerce_tabkit_aweme%2Fcontrol_panel%2Ftemplate.js");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("tabkit_debug_tool_bundle_url", String.class, "aweme://lynxview/?surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2F10180%2Fgecko%2Fresource%2Fecommerce_tabkit_aweme%2Fcontrol_panel%2Ftemplate.js", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get34deb2too4bun2url1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("修复新商详更新时出现的crash")
    public static final boolean getTRY_FIX_ANCHOR_V4_CRASH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_try_fix_anchor_v4_crash", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_try_fix_anchor_v4_crash", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_try_fix_anchor_v4_crash", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get12fix1anc1v4cra1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("修复错误的直接调用notifyItemRangeChanged")
    public static final boolean getTRY_FIX_GUL_WRONG_REFRESH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_try_fix_gul_wrong_refresh", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_try_fix_gul_wrong_refresh", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_try_fix_gul_wrong_refresh", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get12fix1gulwroref5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("修复添加 kol Fragment 导致的 crash")
    public static final boolean getTRY_FIX_KOL_FRAGMENT_CRASH() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_try_fix_kol_fragment_crash", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_try_fix_kol_fragment_crash", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_try_fix_kol_fragment_crash", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get12fix1kofra8cra1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("屏蔽新商详异常")
    public static final boolean getTRY_STOP_ANCHOR_V4_EXCEPTION() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_try_stop_anchor_v4_exception", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_try_stop_anchor_v4_exception", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_try_stop_anchor_v4_exception", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get12sto10anc1v4exc11", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("极致提单页底部padding")
    public static final int getULTIMATE_BUY_RECYCLERVIEW_PADDING() {
        Object shopSetting = 40;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ultimate_buy_recycler_view_padding", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ultimate_buy_recycler_view_padding", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ultimate_buy_recycler_view_padding", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getULTIMATE_BUY_RECYCLERVIEW_PADDING", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("极致提单页SliceLayout优化")
    public static final boolean getULTIMATE_BUY_SLICE_LAYOUT_TWICE_OPT() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ultimate_buy_slice_layout_twice_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ultimate_buy_slice_layout_twice_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ultimate_buy_slice_layout_twice_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get19buy1slilay2twi2opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("极致提单页Slice文本优化")
    public static final boolean getULTIMATE_BUY_SLICE_TEXT_OPT() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ultimate_buy_slice_text_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ultimate_buy_slice_text_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ultimate_buy_slice_text_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get19buy1slitex4opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("提单页面ViewPool配置")
    public static final BuyNowViewPoolConfig getULTIMATE_BUY_VIEW_POOL_CONFIG() {
        Object buyNowViewPoolConfig = new BuyNowViewPoolConfig(CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ultimate_buy_view_pool_config", BuyNowViewPoolConfig.class, buyNowViewPoolConfig, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                buyNowViewPoolConfig = OptSettingManager.getShopSetting("ultimate_buy_view_pool_config", obj, buyNowViewPoolConfig);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ultimate_buy_view_pool_config", BuyNowViewPoolConfig.class, buyNowViewPoolConfig, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                buyNowViewPoolConfig = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get19buy1vie1poo2con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (BuyNowViewPoolConfig) buyNowViewPoolConfig;
    }

    @SettingPanel("讲解回放小窗对照组默认打开MDL，兜底开关")
    public static final int getVIDEO_LIVE_REPLAY_MDL_SWITCH() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_video_live_replay_mdl_switch", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_video_live_replay_mdl_switch", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_video_live_replay_mdl_switch", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get67liv1rep3mdl1swi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("橱窗启用大屏适配")
    public static final int getWINDOW_FEED_SCALE_ENABLE() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_window_feed_scale_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_window_feed_scale_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_window_feed_scale_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get1fee1sca11ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("橱窗头部接入商城混排列表")
    public static final int getWINDOW_HEADER_USE_HYBRID_LIST() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_header_use_list_kit", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_header_use_list_kit", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_header_use_list_kit", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get1hea2use1hyblis1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("橱窗七分屏动效优化")
    public static final int getWINDOW_SPLIT_OPT() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_split_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_split_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_split_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get1spl1opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("橱窗启用lynxEventCard")
    public static final boolean getWINDOW_USE_LYNX_EVENT_CARD() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("window_use_lynx_event_card", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("window_use_lynx_event_card", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("window_use_lynx_event_card", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get1use1lynevcar4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("橱窗适配宽屏")
    public static final int getWINDOW_WIDESCREEN_OPTIMIZE() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_window_header_scale_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_window_header_scale_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_window_header_scale_enable", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get1wid3opt6", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("购物车 不满一屏时自动加载分页")
    public final boolean getCART_LIST_AUTO_LOAD_MORE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_auto_load_more", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_auto_load_more", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_auto_load_more", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get15lis1aut3loa4mor1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("购物车 键盘收起时刷新")
    public final boolean getCART_LIST_REFRESH_BY_KEYBOARD() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_refresh_by_keyboard", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_refresh_by_keyboard", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_refresh_by_keyboard", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get15lis1ref5bykey7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("购物车 下拉刷新判定条件优化")
    public final boolean getCART_LIST_V2_PULL_DOWN_OPT() {
        Object objValueOf = Boolean.valueOf(ECAppInfoService.INSTANCE.isLegou());
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_list_v2_pull_down_opt", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = OptSettingManager.getShopSetting("yata_cart_list_v2_pull_down_opt", obj, objValueOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_list_v2_pull_down_opt", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get15lis1v2pul1dow10opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @SettingPanel("购物车 连续勾选启用")
    public final boolean getCART_MULTI_UPDATE_ENABLE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_multi_update_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_multi_update_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_multi_update_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get15mul2upd2ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("购物车 activity重建是否上报page_view")
    public final boolean getCART_REBUILD_PAGE_VIEW() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_rebuild_pv", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_rebuild_pv", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_rebuild_pv", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get15reb1pag2vie1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("讲解回放页面字幕能力")
    public final boolean getECOM_ENABLE_REPLAY_SUBTITLE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_enable_replay_subtitle", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_enable_replay_subtitle", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_enable_replay_subtitle", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3ena1rep3sub10", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商图片展示面板schema")
    public final String getIMAGES_PANEL_JUMP_URL() {
        Object shopSetting = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_images_show_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&use_real_screen_height=1";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_images_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_images_show_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_images_panel_schema", obj, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_images_show_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&use_real_screen_height=1");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_images_panel_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_reactlynx_ecommerce_images_show_panel%2Fapp%2Ftemplate.js&type=popup&gravity=bottom&add_safe_area_height=0&height_percent=73&top_level=1&use_real_screen_height=1", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get63pan3jumurl1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("Yata 购物车 猜喜生命周期曝光 启用")
    public final boolean getYATA_CART_GUL_EXPOSURE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_exposure_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_exposure_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_exposure_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9car2gulexp21", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("Yata 购物车 失效推荐 启用")
    public final boolean getYATA_CART_INVALID_RECOMMEND_ENABLE() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_invalid_recommend_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_invalid_recommend_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_invalid_recommend_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9car2inv10rec11ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("Yata 购物车是否开启 clear")
    public final boolean getYATA_CART_OPEN_CLEAR_LOGIC() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_open_clear_logic", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_open_clear_logic", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_open_clear_logic", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9car2ope3cle4log9", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("Yata 购物车 runOnUIThread 逻辑处理")
    public final boolean getYATA_CART_OPT_ENSURE_UI_THREAD_LOGIC() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_ensure_refresh_ui_thread_logic_v2", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_ensure_refresh_ui_thread_logic_v2", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_ensure_refresh_ui_thread_logic_v2", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9car2opt1ens1uithr8log9", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("Yata 购物车是否禁到 placeHolder")
    public final boolean getYATA_CART_PLACEHOLDER_FORBIDDEN() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_placeholder_forbidden", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_placeholder_forbidden", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_placeholder_forbidden", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9car2pla18for12", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("Yata 购物车触发下拉刷新阀值")
    public final int getYATA_CART_PULL_REFRESH_THRESHOLD() {
        Object shopSetting = 80;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_pull_refresh_threshold", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_pull_refresh_threshold", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_pull_refresh_threshold", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9car2pul1ref5thr5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("Yata 购物车 refresh protocol调用前校验")
    public final boolean getYATA_CART_REFRESH_PROTOCOL_CHECK() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_refresh_protocol_check", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_cart_refresh_protocol_check", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_refresh_protocol_check", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9car2ref5pro38che", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("Yata 购物车 tab tip提示 启用")
    public final boolean getYATA_CART_TAB_TIP_ENABLE() {
        Object objValueOf = Boolean.valueOf(ECAppInfoService.INSTANCE.isLegou());
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_cart_tab_tip_enable", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = OptSettingManager.getShopSetting("yata_cart_tab_tip_enable", obj, objValueOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_cart_tab_tip_enable", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objValueOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9car2tab2tip3ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @SettingPanel("Yata 提单页开启 empty popup_root_list 兜底")
    public final boolean getYATA_SDK_OPT_ENABLE_EMPTY_POPUP_ROOT_LIST_LOGIC() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("yata_sdk_opt_enable_empty_popup_root_list_logic", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("yata_sdk_opt_enable_empty_popup_root_list_logic", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("yata_sdk_opt_enable_empty_popup_root_list_logic", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9sdkopt1ena1emp2pop4roo1lis1log9", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        ECOM_BUYNOW_SLICE_ON_BLUR$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(16));
        ECOM_BUYNOW_NEW_KEYBOARD_MONITOR$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(15));
        ECOM_SKU_NEW_KEYBOARD_MONITOR$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(19));
        IESEC_BUY_NOW_OPT_FOOTER_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(21));
        ECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(14));
        BUYNOW_SUPPORT_LONG_LINK$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(9));
        IESEC_AUTO_COUPON_OPT_AB = 1;
        PDP_PRELOAD_USE_PITAYA$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.abtest.ECSettingKeys$PDP_PRELOAD_USE_PITAYA$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("pdp_preload_use_pitaya", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("pdp_preload_use_pitaya", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("pdp_preload_use_pitaya", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LIVE_FIRST_SHOW_PREFETCH$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.bytedance.android.ec.core.abtest.ECSettingKeys$LIVE_FIRST_SHOW_PREFETCH$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("live_first_show_prefetch", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("live_first_show_prefetch", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("live_first_show_prefetch", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Integer) hostSettings;
            }
        });
        LIVE_PRODUCT_CLICK_PREFETCH$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.bytedance.android.ec.core.abtest.ECSettingKeys$LIVE_PRODUCT_CLICK_PREFETCH$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("live_product_click_prefetch", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("live_product_click_prefetch", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("live_product_click_prefetch", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Integer) hostSettings;
            }
        });
        BUY_NOW_USE_NEW_STYLE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(12));
        BUY_NOW_STARTER_HOLDER_MEMORY_LEAK$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(11));
        BUY_NOW_LOADING_HIDE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(10));
        CART_ENTER_PERF_OPT_V1$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(13));
        ECOM_SKU_SLICE_ON_BLUR$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(20));
        ECOM_SKU_BUY_SCROLL_CONFLICT_OPT$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(17));
        ECOM_SKU_JS_EVENT_OPT$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS303S0000000_7.get$arr$(18));
    }

    @SettingPanel("Android电商业务网络接口监控开关")
    public static final boolean getBUSINESS_NET_MONITOR_SWITCH() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_business_net_monitor_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_business_net_monitor_switch", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_business_net_monitor_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get26net2monswi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_business_net_monitor_switch");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_business_net_monitor_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_business_net_monitor_switch", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_business_net_monitor_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get26net2monswi", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_business_net_monitor_switch", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get26net2monswi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("普通提单是否禁用蒙层点击消失，默认是false")
    public static final boolean getBUY_NOW_DISABLE_MASK_TOUCH() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("buynow_disable_mask_touch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("buynow_disable_mask_touch", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("buynow_disable_mask_touch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get10now1dis7mas1tou2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("buynow_disable_mask_touch");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("buynow_disable_mask_touch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("buynow_disable_mask_touch", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("buynow_disable_mask_touch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get10now1dis7mas1tou2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("buynow_disable_mask_touch", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get10now1dis7mas1tou2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("提单页折叠屏适配")
    public static final boolean getBUY_NOW_ENABLE_FOLDABLE_SCREEN_OPT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("buynow_enable_foldable_screen_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("buynow_enable_foldable_screen_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("buynow_enable_foldable_screen_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getBUY_NOW_ENABLE_FOLDABLE_SCREEN_OPT", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("buynow_enable_foldable_screen_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("buynow_enable_foldable_screen_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("buynow_enable_foldable_screen_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("buynow_enable_foldable_screen_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getBUY_NOW_ENABLE_FOLDABLE_SCREEN_OPT", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("buynow_enable_foldable_screen_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getBUY_NOW_ENABLE_FOLDABLE_SCREEN_OPT", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("普通提单是否支持蒙层点击显示挽留弹框，默认是false")
    public static final boolean getBUY_NOW_ENABLE_MASK_BACK_ALERT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("buynow_enable_mask_alert", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("buynow_enable_mask_alert", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("buynow_enable_mask_alert", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get10now1ena1mas1bac3ale1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("buynow_enable_mask_alert");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("buynow_enable_mask_alert", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("buynow_enable_mask_alert", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("buynow_enable_mask_alert", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get10now1ena1mas1bac3ale1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("buynow_enable_mask_alert", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get10now1ena1mas1bac3ale1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("组件化提单页模版预加载Fields配置")
    public static final String getBUY_NOW_SLICE_FIELDS_PRELOAD() {
        Object shopSetting;
        Object shopSetting2;
        Object obj = "{}";
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("iesec_buynow_slice_fields", String.class, "{}", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_buynow_slice_fields", obj2, "{}");
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("iesec_buynow_slice_fields", String.class, "{}", Setting.INSTANCE.isSticky());
                    shopSetting2 = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting2 = obj3;
                    }
                }
                obj = shopSetting2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get10now1slifie2pre5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj4 = C336040Czf.LIZLLL.get("iesec_buynow_slice_fields");
                if (obj4 == null || !(obj4 instanceof String)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj5 = ExperimentEntityUtiilKt.setting("iesec_buynow_slice_fields", String.class, "{}", Setting.INSTANCE.isSticky());
                            if (obj5 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_buynow_slice_fields", obj5, "{}");
                        } else {
                            Object obj6 = ExperimentEntityUtiilKt.setting("iesec_buynow_slice_fields", String.class, "{}", Setting.INSTANCE.isSticky());
                            shopSetting = obj6;
                            if (obj6 == null) {
                                Intrinsics.throwNpe();
                                shopSetting = obj6;
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get10now1slifie2pre5", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = "{}";
                    }
                    C336040Czf.LIZLLL.put("iesec_buynow_slice_fields", shopSetting);
                    shopSetting2 = shopSetting;
                } else {
                    shopSetting2 = obj4;
                }
                obj = shopSetting2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get10now1slifie2pre5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) obj;
    }

    @SettingPanel("组件化提单页模版预加载配置")
    public static final C351360DjH getBUY_NOW_SLICE_TEMPLATE_PRELOAD() {
        Object shopSetting;
        Object c351360DjH = new C351360DjH();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_buynow_slice_templates", C351360DjH.class, c351360DjH, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    c351360DjH = OptSettingManager.getShopSetting("iesec_buynow_slice_templates", obj, c351360DjH);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_buynow_slice_templates", C351360DjH.class, c351360DjH, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    c351360DjH = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get10now1slitem2pre5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_buynow_slice_templates");
                if (shopSetting == null || !(shopSetting instanceof C351360DjH)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_buynow_slice_templates", C351360DjH.class, c351360DjH, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_buynow_slice_templates", obj2, c351360DjH);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_buynow_slice_templates", C351360DjH.class, c351360DjH, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get10now1slitem2pre5", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = c351360DjH;
                    }
                    C336040Czf.LIZLLL.put("iesec_buynow_slice_templates", shopSetting);
                }
                c351360DjH = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get10now1slitem2pre5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (C351360DjH) c351360DjH;
    }

    @SettingPanel("打开购物车防暴击")
    public static final boolean getCART_ENTER_FREQUENCY_OPT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_cart_enter_frequency_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_cart_enter_frequency_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_cart_enter_frequency_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getCART_ENTER_FREQUENCY_OPT", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_cart_enter_frequency_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_cart_enter_frequency_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_cart_enter_frequency_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_cart_enter_frequency_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getCART_ENTER_FREQUENCY_OPT", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_cart_enter_frequency_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getCART_ENTER_FREQUENCY_OPT", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("购物车性能优化一期")
    public static final C351900Dk9 getCART_ENTER_PERF_OPT_V1_TEMP() {
        Object shopSetting;
        Object c351900Dk9 = new C351900Dk9(false, null, false, true, false, false, false, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_cart_perf_opt_v1", C351900Dk9.class, c351900Dk9, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    c351900Dk9 = OptSettingManager.getShopSetting("ec_cart_perf_opt_v1", obj, c351900Dk9);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_cart_perf_opt_v1", C351900Dk9.class, c351900Dk9, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    c351900Dk9 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get15ent3per3opt1v1tem3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_cart_perf_opt_v1");
                if (shopSetting == null || !(shopSetting instanceof C351900Dk9)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_cart_perf_opt_v1", C351900Dk9.class, c351900Dk9, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_cart_perf_opt_v1", obj2, c351900Dk9);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_cart_perf_opt_v1", C351900Dk9.class, c351900Dk9, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get15ent3per3opt1v1tem3", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = c351900Dk9;
                    }
                    C336040Czf.LIZLLL.put("ec_cart_perf_opt_v1", shopSetting);
                }
                c351900Dk9 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get15ent3per3opt1v1tem3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (C351900Dk9) c351900Dk9;
    }

    @SettingPanel("地址 SDK 定位优化开关")
    public static final boolean getECOM_ADDRESS_SDK_ENABLE_LOCATE_OPT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_address_sdk_enable_locate_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_address_sdk_enable_locate_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_address_sdk_enable_locate_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3add2sdkena1loc6opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_address_sdk_enable_locate_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_address_sdk_enable_locate_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_address_sdk_enable_locate_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_address_sdk_enable_locate_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3add2sdkena1loc6opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_address_sdk_enable_locate_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3add2sdkena1loc6opt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("组件化提单页下单参数优化")
    public static final boolean getECOM_BUYNOW_ORDER_PARAMS_OPT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("buynow_order_params_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("buynow_order_params_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("buynow_order_params_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3buy2ord1par8opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("buynow_order_params_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("buynow_order_params_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("buynow_order_params_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("buynow_order_params_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3buy2ord1par8opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("buynow_order_params_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3buy2ord1par8opt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("电商VmSdk实验开关")
    public static final boolean getECOM_ENABLE_VMSDK_PARAMS_VERIFY() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecom_enable_vmsdk_params_verify", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_enable_vmsdk_params_verify", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecom_enable_vmsdk_params_verify", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3ena1vmspar8ver3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecom_enable_vmsdk_params_verify");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_enable_vmsdk_params_verify", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_enable_vmsdk_params_verify", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecom_enable_vmsdk_params_verify", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3ena1vmspar8ver3", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecom_enable_vmsdk_params_verify", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3ena1vmspar8ver3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("电商网络监控path白名单")
    public static final String getECOM_NETWORK_MONITOR_SWITCHER() {
        Object shopSetting;
        Object shopSetting2;
        Object obj = "{\"paths\":[\"/aweme/v2/shop/promotion/pack/\"]}";
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ecom_network_monitor_switcher", String.class, "{\"paths\":[\"/aweme/v2/shop/promotion/pack/\"]}", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_network_monitor_switcher", obj2, "{\"paths\":[\"/aweme/v2/shop/promotion/pack/\"]}");
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("ecom_network_monitor_switcher", String.class, "{\"paths\":[\"/aweme/v2/shop/promotion/pack/\"]}", Setting.INSTANCE.isSticky());
                    shopSetting2 = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting2 = obj3;
                    }
                }
                obj = shopSetting2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3net3monswi2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj4 = C336040Czf.LIZLLL.get("ecom_network_monitor_switcher");
                if (obj4 == null || !(obj4 instanceof String)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj5 = ExperimentEntityUtiilKt.setting("ecom_network_monitor_switcher", String.class, "{\"paths\":[\"/aweme/v2/shop/promotion/pack/\"]}", Setting.INSTANCE.isSticky());
                            if (obj5 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_network_monitor_switcher", obj5, "{\"paths\":[\"/aweme/v2/shop/promotion/pack/\"]}");
                        } else {
                            Object obj6 = ExperimentEntityUtiilKt.setting("ecom_network_monitor_switcher", String.class, "{\"paths\":[\"/aweme/v2/shop/promotion/pack/\"]}", Setting.INSTANCE.isSticky());
                            shopSetting = obj6;
                            if (obj6 == null) {
                                Intrinsics.throwNpe();
                                shopSetting = obj6;
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3net3monswi2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = "{\"paths\":[\"/aweme/v2/shop/promotion/pack/\"]}";
                    }
                    C336040Czf.LIZLLL.put("ecom_network_monitor_switcher", shopSetting);
                    shopSetting2 = shopSetting;
                } else {
                    shopSetting2 = obj4;
                }
                obj = shopSetting2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3net3monswi2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) obj;
    }

    @SettingPanel("商详Setting故障演练")
    public static final boolean getECOM_PDP_DRILL_CLIENT_EXP() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecom_pdp_drill_client_exp", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_pdp_drill_client_exp", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_drill_client_exp", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3pddricli4exp9", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecom_pdp_drill_client_exp");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_pdp_drill_client_exp", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_pdp_drill_client_exp", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_drill_client_exp", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3pddricli4exp9", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecom_pdp_drill_client_exp", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3pddricli4exp9", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详故障演练能力开关")
    public static final boolean getECOM_PDP_DRILL_ENABLE() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecom_pdp_drill_enable", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_pdp_drill_enable", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_drill_enable", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3pddriena1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecom_pdp_drill_enable");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_pdp_drill_enable", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_pdp_drill_enable", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_drill_enable", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3pddriena1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecom_pdp_drill_enable", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3pddriena1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详端频控")
    public static final boolean getECOM_PDP_FREQUENCY_CONTROL() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecom_pdp_frequency_control", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_pdp_frequency_control", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_frequency_control", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3pdfre6con29", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecom_pdp_frequency_control");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_pdp_frequency_control", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_pdp_frequency_control", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_frequency_control", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3pdfre6con29", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecom_pdp_frequency_control", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3pdfre6con29", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详pack/detail接口融合图片尺寸控制")
    public static final boolean getECOM_PDP_PACK_DETAIL_IMG_CONSTRAINTS() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecom_pdp_pack_detail_img_constraints", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_pdp_pack_detail_img_constraints", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_pack_detail_img_constraints", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3pdpac3det3img1con46", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecom_pdp_pack_detail_img_constraints");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_pdp_pack_detail_img_constraints", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_pdp_pack_detail_img_constraints", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_pack_detail_img_constraints", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3pdpac3det3img1con46", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecom_pdp_pack_detail_img_constraints", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3pdpac3det3img1con46", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详分享按钮红点计数")
    public static final boolean getECOM_PDP_SHARE_BUTTON_TOUCH_POINT_COUNT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecom_pdp_share_button_touch_point_count", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_pdp_share_button_touch_point_count", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_share_button_touch_point_count", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3pdsha3but1tou2poi2cou3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecom_pdp_share_button_touch_point_count");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_pdp_share_button_touch_point_count", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_pdp_share_button_touch_point_count", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecom_pdp_share_button_touch_point_count", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3pdsha3but1tou2poi2cou3", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecom_pdp_share_button_touch_point_count", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3pdsha3but1tou2poi2cou3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详埋点问题修复开关")
    public static final boolean getECOM_PDP_SLICE_EVENT_FIX_SETTING() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_slice_event_fix", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_enable_slice_event_fix", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_slice_event_fix", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3pdslievfix1set4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_enable_slice_event_fix");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_slice_event_fix", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_enable_slice_event_fix", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_slice_event_fix", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3pdslievfix1set4", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_enable_slice_event_fix", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3pdslievfix1set4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详分享入口动画每日执行上限")
    public static final int getECOM_SHARE_BTN_ANIM_LIMIT() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("share_button_daily_change_times", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("share_button_daily_change_times", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("share_button_daily_change_times", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3sha3btnani6lim1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("share_button_daily_change_times");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("share_button_daily_change_times", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("share_button_daily_change_times", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("share_button_daily_change_times", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3sha3btnani6lim1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("share_button_daily_change_times", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3sha3btnani6lim1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("看评是否限制上传top_comment_id")
    public static final boolean getECOM_TOP_COMMENT_ID_CONTROL() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecom_top_comment_id_control", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_top_comment_id_control", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecom_top_comment_id_control", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getECOM_TOP_COMMENT_ID_CONTROL", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecom_top_comment_id_control");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_top_comment_id_control", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_top_comment_id_control", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecom_top_comment_id_control", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getECOM_TOP_COMMENT_ID_CONTROL", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecom_top_comment_id_control", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getECOM_TOP_COMMENT_ID_CONTROL", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("traxex页面曝光埋点新增schema")
    public static final boolean getECOM_TRAXEX_EVENT_SCHEMA() {
        Object shopSetting;
        if (!C337140D3l.LIZIZ.LJI()) {
            Object shopSetting2 = Boolean.FALSE;
            if (!C336040Czf.LIZ()) {
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj = ExperimentEntityUtiilKt.setting("ecom_traxex_event_schema", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                        if (obj == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting2 = OptSettingManager.getShopSetting("ecom_traxex_event_schema", obj, shopSetting2);
                    } else {
                        shopSetting = ExperimentEntityUtiilKt.setting("ecom_traxex_event_schema", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                        if (shopSetting == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting2 = shopSetting;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3tra21evsch1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                try {
                    shopSetting = C336040Czf.LIZLLL.get("ecom_traxex_event_schema");
                    if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_traxex_event_schema", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                                if (obj2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = OptSettingManager.getShopSetting("ecom_traxex_event_schema", obj2, shopSetting2);
                            } else {
                                shopSetting = ExperimentEntityUtiilKt.setting("ecom_traxex_event_schema", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                                if (shopSetting == null) {
                                    Intrinsics.throwNpe();
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get3tra21evsch1", "java/lang/Throwable", ProfileManager.VERSION);
                            shopSetting = shopSetting2;
                        }
                        C336040Czf.LIZLLL.put("ecom_traxex_event_schema", shopSetting);
                    }
                    shopSetting2 = shopSetting;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get3tra21evsch1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (((Boolean) shopSetting2).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @SettingPanel("电商Vmsdk下发资源")
    public static final String getECOM_VMSDK_RESOURCES_CONFIG() {
        Object shopSetting;
        Json.INSTANCE.getClass();
        Object json = GsonProtectorUtils.toJson((Gson) Json.LIZ.getValue(), new VmSdkResourceConfig("https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/init.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/live_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk_live_enter_check/index.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/goods_detail_page_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/video_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_enter_mall/index.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/shop_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/window_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/ecom_vmsdk_verify_live_api_request_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/ecom_vmsdk_verify_live_room_controller.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_live_splicing_params/index.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/buynow_yata_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_video.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/cart_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_live.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_channel.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_oneoff.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_product.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_search.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_tool.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/ecom_live_api_monitor.js", "https://tosv.byted.org/obj/gecko-internal/10997/gecko/resource/ecom_short_video_track_event/ecom_immersive_goods_feed.js"));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_vmsdk_resources_config", String.class, json, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_vmsdk_resources_config", obj, json);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_vmsdk_resources_config", String.class, json, Setting.INSTANCE.isSticky());
                shopSetting = obj2;
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                    shopSetting = obj2;
                }
            }
            json = shopSetting;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get3vmsres22con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) json;
    }

    @SettingPanel("商详在entrance_info兜底增加anchor_id字段")
    public static final boolean getEC_ANCHOR_V3_ADD_ANCHODID() {
        Object shopSetting;
        Object objValueOf = Boolean.valueOf(ECAppInfoService.INSTANCE.isSaas());
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_commerce_product_detail_params_add_authorid", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objValueOf = OptSettingManager.getShopSetting("ec_commerce_product_detail_params_add_authorid", obj, objValueOf);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_commerce_product_detail_params_add_authorid", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objValueOf = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getanc1v3add5anc3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_commerce_product_detail_params_add_authorid");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_product_detail_params_add_authorid", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_commerce_product_detail_params_add_authorid", obj2, objValueOf);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_commerce_product_detail_params_add_authorid", Boolean.class, objValueOf, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getanc1v3add5anc3", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objValueOf;
                    }
                    C336040Czf.LIZLLL.put("ec_commerce_product_detail_params_add_authorid", shopSetting);
                }
                objValueOf = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getanc1v3add5anc3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @SettingPanel("apt配置信息")
    public static final APTConfigVO getEC_APT_CONFIG() {
        Object shopSetting;
        Object aPTConfigVO = new APTConfigVO();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_apt_config", APTConfigVO.class, aPTConfigVO, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    aPTConfigVO = OptSettingManager.getShopSetting("iesec_apt_config", obj, aPTConfigVO);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_apt_config", APTConfigVO.class, aPTConfigVO, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    aPTConfigVO = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getaptcon7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_apt_config");
                if (shopSetting == null || !(shopSetting instanceof APTConfigVO)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_apt_config", APTConfigVO.class, aPTConfigVO, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_apt_config", obj2, aPTConfigVO);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_apt_config", APTConfigVO.class, aPTConfigVO, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getaptcon7", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = aPTConfigVO;
                    }
                    C336040Czf.LIZLLL.put("iesec_apt_config", shopSetting);
                }
                aPTConfigVO = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getaptcon7", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (APTConfigVO) aPTConfigVO;
    }

    @SettingPanel("商详头图3_4容器场景和类目白名单")
    public static final String getEC_BIG_HEADER_WHITE_LIST() {
        Object shopSetting;
        Object shopSetting2;
        Object obj = "";
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_big_header_white_list", String.class, "", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_goods_detail_big_header_white_list", obj2, "");
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_big_header_white_list", String.class, "", Setting.INSTANCE.isSticky());
                    shopSetting2 = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting2 = obj3;
                    }
                }
                obj = shopSetting2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getbig1hea2whi1lis1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj4 = C336040Czf.LIZLLL.get("iesec_goods_detail_big_header_white_list");
                if (obj4 == null || !(obj4 instanceof String)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj5 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_big_header_white_list", String.class, "", Setting.INSTANCE.isSticky());
                            if (obj5 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_goods_detail_big_header_white_list", obj5, "");
                        } else {
                            Object obj6 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_big_header_white_list", String.class, "", Setting.INSTANCE.isSticky());
                            shopSetting = obj6;
                            if (obj6 == null) {
                                Intrinsics.throwNpe();
                                shopSetting = obj6;
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getbig1hea2whi1lis1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = "";
                    }
                    C336040Czf.LIZLLL.put("iesec_goods_detail_big_header_white_list", shopSetting);
                    shopSetting2 = shopSetting;
                } else {
                    shopSetting2 = obj4;
                }
                obj = shopSetting2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getbig1hea2whi1lis1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) obj;
    }

    @SettingPanel("商详头图3_4容器类目白名单B")
    public static final String getEC_BIG_HEADER_WHITE_LIST_B() {
        Object shopSetting;
        Object shopSetting2;
        Object obj = "";
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_big_header_white_list_B", String.class, "", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_goods_detail_big_header_white_list_B", obj2, "");
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_big_header_white_list_B", String.class, "", Setting.INSTANCE.isSticky());
                    shopSetting2 = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting2 = obj3;
                    }
                }
                obj = shopSetting2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getbig1hea2whi1lis1b", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj4 = C336040Czf.LIZLLL.get("iesec_goods_detail_big_header_white_list_B");
                if (obj4 == null || !(obj4 instanceof String)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj5 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_big_header_white_list_B", String.class, "", Setting.INSTANCE.isSticky());
                            if (obj5 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_goods_detail_big_header_white_list_B", obj5, "");
                        } else {
                            Object obj6 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_big_header_white_list_B", String.class, "", Setting.INSTANCE.isSticky());
                            shopSetting = obj6;
                            if (obj6 == null) {
                                Intrinsics.throwNpe();
                                shopSetting = obj6;
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getbig1hea2whi1lis1b", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = "";
                    }
                    C336040Czf.LIZLLL.put("iesec_goods_detail_big_header_white_list_B", shopSetting);
                    shopSetting2 = shopSetting;
                } else {
                    shopSetting2 = obj4;
                }
                obj = shopSetting2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getbig1hea2whi1lis1b", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) obj;
    }

    @SettingPanel("na购物车页面配置")
    public static final C347250Dce getEC_CART_CONFIG() {
        Object shopSetting;
        Object obj = c347250Dce;
        Object c347250Dce = new C347250Dce(new C347240Dcd(4, "部分商品加载失败，请重试"), true, true, null, true, true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{12, 12, 12, 12}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{12, 12, 0, 12}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 12, 12, 12}), false, 350, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), true, true, true, true, true, false, false, null, 0);
        try {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("iesec_cart_config", C347250Dce.class, obj, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("iesec_cart_config", obj2, obj);
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("iesec_cart_config", C347250Dce.class, obj, Setting.INSTANCE.isSticky());
                    shopSetting = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting = obj3;
                    }
                }
                obj = shopSetting;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcar2con7", "java/lang/Throwable", ProfileManager.VERSION);
                return (C347250Dce) obj;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return (C347250Dce) obj;
    }

    @SettingPanel("电商防暴击限制时间配置")
    public static final int getEC_CLIENT_CLICK_INTERVAL_TIME() {
        Object shopSetting;
        Object shopSetting2 = 750;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_client_click_interval_time", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_client_click_interval_time", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_client_click_interval_time", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getcli4cli5int13tim5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_client_click_interval_time");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_client_click_interval_time", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_client_click_interval_time", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_client_click_interval_time", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getcli4cli5int13tim5", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_client_click_interval_time", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getcli4cli5int13tim5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("解决个人页商品收藏页商品卡的长按冲突")
    public static final boolean getEC_COLLECT_LONG_PRESS_OPT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_collect_long_press_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_collect_long_press_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_collect_long_press_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_COLLECT_LONG_PRESS_OPT", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_collect_long_press_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_collect_long_press_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_collect_long_press_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_collect_long_press_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_COLLECT_LONG_PRESS_OPT", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_collect_long_press_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_COLLECT_LONG_PRESS_OPT", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("修复售罄商品折叠状态开关")
    public static final boolean getEC_FIX_COLLAPSE_SWITCH() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_fix_collapse_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_fix_collapse_switch", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_fix_collapse_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getfix1col7swi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_fix_collapse_switch");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_fix_collapse_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_fix_collapse_switch", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_fix_collapse_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getfix1col7swi", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_fix_collapse_switch", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getfix1col7swi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详缓存优化实验")
    public static final ECCacheMonitorStruct getEC_GOODS_DETAIL_CACHE() {
        Object shopSetting;
        C0CU0.LIZ.getClass();
        Object eCCacheMonitorStruct = new ECCacheMonitorStruct();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_goods_detail_cache", ECCacheMonitorStruct.class, eCCacheMonitorStruct, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    eCCacheMonitorStruct = OptSettingManager.getShopSetting("iesec_goods_detail_cache", obj, eCCacheMonitorStruct);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_goods_detail_cache", ECCacheMonitorStruct.class, eCCacheMonitorStruct, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    eCCacheMonitorStruct = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getgoo2det3cac1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_goods_detail_cache");
                if (shopSetting == null || !(shopSetting instanceof ECCacheMonitorStruct)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_goods_detail_cache", ECCacheMonitorStruct.class, eCCacheMonitorStruct, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_goods_detail_cache", obj2, eCCacheMonitorStruct);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_goods_detail_cache", ECCacheMonitorStruct.class, eCCacheMonitorStruct, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getgoo2det3cac1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = eCCacheMonitorStruct;
                    }
                    C336040Czf.LIZLLL.put("iesec_goods_detail_cache", shopSetting);
                }
                eCCacheMonitorStruct = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getgoo2det3cac1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (ECCacheMonitorStruct) eCCacheMonitorStruct;
    }

    @SettingPanel("自动领券收敛到交易链路控制-内流")
    public static final int getEC_INNER_FEED_AUTO_COUPON_OPT_AB() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_inner_feed_auto_coupon_opt_ab", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_inner_feed_auto_coupon_opt_ab", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_inner_feed_auto_coupon_opt_ab", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getinn1fee1aut3cou5opt1ab", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_inner_feed_auto_coupon_opt_ab");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_inner_feed_auto_coupon_opt_ab", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_inner_feed_auto_coupon_opt_ab", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_inner_feed_auto_coupon_opt_ab", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getinn1fee1aut3cou5opt1ab", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_inner_feed_auto_coupon_opt_ab", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getinn1fee1aut3cou5opt1ab", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("电商直播策略服务开关")
    public static final boolean getEC_LIGO_STRATEGY_SWITCH() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_ligo_strategy_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_ligo_strategy_switch", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_ligo_strategy_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getlig2str11swi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_ligo_strategy_switch");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_ligo_strategy_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_ligo_strategy_switch", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_ligo_strategy_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getlig2str11swi", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_ligo_strategy_switch", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getlig2str11swi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详无障碍调整开关")
    public static final boolean getEC_NON_BARRIER_OPT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_non_barrier_opt_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_non_barrier_opt_switch", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_non_barrier_opt_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getnon1bar3opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_non_barrier_opt_switch");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_non_barrier_opt_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_non_barrier_opt_switch", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_non_barrier_opt_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getnon1bar3opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_non_barrier_opt_switch", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getnon1bar3opt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("订单列表新网络模块")
    public static final C337090D3g getEC_ORDER_ARCHITECTURE_OPT() {
        Object shopSetting;
        Object shopSetting2 = new Object() { // from class: X.0D3g

            @SerializedName("network_manager_opt")
            public final boolean LIZ;
        };
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_order_list_architecture_opt_config", C337090D3g.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_order_list_architecture_opt_config", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_order_list_architecture_opt_config", C337090D3g.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_ORDER_ARCHITECTURE_OPT", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_order_list_architecture_opt_config");
                if (shopSetting == null || !(shopSetting instanceof C337090D3g)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_list_architecture_opt_config", C337090D3g.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_order_list_architecture_opt_config", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_order_list_architecture_opt_config", C337090D3g.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_ORDER_ARCHITECTURE_OPT", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_order_list_architecture_opt_config", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_ORDER_ARCHITECTURE_OPT", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (C337090D3g) shopSetting2;
    }

    @SettingPanel("订单列表slice render info时机")
    public static final boolean getEC_ORDER_CREATE_SLICE_RENDER_INFO() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("order_create_slice_render_info", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("order_create_slice_render_info", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("order_create_slice_render_info", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1cre3sliren1inf2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("order_create_slice_render_info");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("order_create_slice_render_info", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("order_create_slice_render_info", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("order_create_slice_render_info", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getord1cre3sliren1inf2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("order_create_slice_render_info", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getord1cre3sliren1inf2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("订单详情容器prerender schema")
    public static final String getEC_ORDER_DETAIL_PRERENDER_SCHEMA() {
        Object shopSetting;
        Object shopSetting2;
        Object obj = "";
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("order_detail_container_prerender", String.class, "", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("order_detail_container_prerender", obj2, "");
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("order_detail_container_prerender", String.class, "", Setting.INSTANCE.isSticky());
                    shopSetting2 = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting2 = obj3;
                    }
                }
                obj = shopSetting2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1det3pre15sch1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj4 = C336040Czf.LIZLLL.get("order_detail_container_prerender");
                if (obj4 == null || !(obj4 instanceof String)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj5 = ExperimentEntityUtiilKt.setting("order_detail_container_prerender", String.class, "", Setting.INSTANCE.isSticky());
                            if (obj5 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("order_detail_container_prerender", obj5, "");
                        } else {
                            Object obj6 = ExperimentEntityUtiilKt.setting("order_detail_container_prerender", String.class, "", Setting.INSTANCE.isSticky());
                            shopSetting = obj6;
                            if (obj6 == null) {
                                Intrinsics.throwNpe();
                                shopSetting = obj6;
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getord1det3pre15sch1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = "";
                    }
                    C336040Czf.LIZLLL.put("order_detail_container_prerender", shopSetting);
                    shopSetting2 = shopSetting;
                } else {
                    shopSetting2 = obj4;
                }
                obj = shopSetting2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getord1det3pre15sch1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) obj;
    }

    @SettingPanel("订单列表 slice 布局计算优化")
    public static final boolean getEC_ORDER_LIST_ENABLE_DIRTY_OPT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("order_list_enable_dirty_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("order_list_enable_dirty_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("order_list_enable_dirty_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1lis1ena1dir6opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("order_list_enable_dirty_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("order_list_enable_dirty_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("order_list_enable_dirty_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("order_list_enable_dirty_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getord1lis1ena1dir6opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("order_list_enable_dirty_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getord1lis1ena1dir6opt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("订单列表slice优化布局绑定阶段耗时")
    public static final boolean getEC_ORDER_LIST_ENABLE_LAYOUT_PARAM() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("order_list_enable_layout_param", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("order_list_enable_layout_param", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("order_list_enable_layout_param", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1lis1ena1lay2par10", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("order_list_enable_layout_param");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("order_list_enable_layout_param", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("order_list_enable_layout_param", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("order_list_enable_layout_param", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getord1lis1ena1lay2par10", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("order_list_enable_layout_param", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getord1lis1ena1lay2par10", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("订单列表slice layout优化")
    public static final boolean getEC_ORDER_LIST_ENABLE_LAYOUT_TWICE() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("order_list_enable_layout_twice", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("order_list_enable_layout_twice", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("order_list_enable_layout_twice", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1lis1ena1lay2twi2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("order_list_enable_layout_twice");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("order_list_enable_layout_twice", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("order_list_enable_layout_twice", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("order_list_enable_layout_twice", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getord1lis1ena1lay2twi2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("order_list_enable_layout_twice", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getord1lis1ena1lay2twi2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("订单列表商城预加载时无需校验的 schema 字段")
    public static final List<String> getEC_ORDER_LIST_SCHEMA_CHECK_BLACK_LIST() {
        Object shopSetting;
        Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("scheme_check_black_list", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyList = OptSettingManager.getShopSetting("scheme_check_black_list", obj, objEmptyList);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("scheme_check_black_list", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyList = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_ORDER_LIST_SCHEMA_CHECK_BLACK_LIST", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("scheme_check_black_list");
                if (shopSetting == null || !(shopSetting instanceof List)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("scheme_check_black_list", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("scheme_check_black_list", obj2, objEmptyList);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("scheme_check_black_list", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_ORDER_LIST_SCHEMA_CHECK_BLACK_LIST", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objEmptyList;
                    }
                    C336040Czf.LIZLLL.put("scheme_check_black_list", shopSetting);
                }
                objEmptyList = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_ORDER_LIST_SCHEMA_CHECK_BLACK_LIST", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (List) objEmptyList;
    }

    @SettingPanel("订单列表白屏监控参数")
    public static final OrderSkeletonMonitorConfig getEC_ORDER_SKELETYON_MONITOR() {
        Object shopSetting;
        Object orderSkeletonMonitorConfig = new OrderSkeletonMonitorConfig(true, 3, 5000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 5000);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_order_list_skeleton_monitor_config", OrderSkeletonMonitorConfig.class, orderSkeletonMonitorConfig, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    orderSkeletonMonitorConfig = OptSettingManager.getShopSetting("iesec_order_list_skeleton_monitor_config", obj, orderSkeletonMonitorConfig);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_order_list_skeleton_monitor_config", OrderSkeletonMonitorConfig.class, orderSkeletonMonitorConfig, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    orderSkeletonMonitorConfig = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getord1skemon", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_order_list_skeleton_monitor_config");
                if (shopSetting == null || !(shopSetting instanceof OrderSkeletonMonitorConfig)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_list_skeleton_monitor_config", OrderSkeletonMonitorConfig.class, orderSkeletonMonitorConfig, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_order_list_skeleton_monitor_config", obj2, orderSkeletonMonitorConfig);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_order_list_skeleton_monitor_config", OrderSkeletonMonitorConfig.class, orderSkeletonMonitorConfig, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getord1skemon", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = orderSkeletonMonitorConfig;
                    }
                    C336040Czf.LIZLLL.put("iesec_order_list_skeleton_monitor_config", shopSetting);
                }
                orderSkeletonMonitorConfig = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getord1skemon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (OrderSkeletonMonitorConfig) orderSkeletonMonitorConfig;
    }

    @SettingPanel("商详是否开始广告日志-兜底开关")
    public static final boolean getEC_PDP_ENABLE_AD_LOG() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_enable_ad_log", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_enable_ad_log", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_enable_ad_log", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdena1adlog8", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_enable_ad_log");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_enable_ad_log", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_enable_ad_log", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_enable_ad_log", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getpdena1adlog8", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_enable_ad_log", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getpdena1adlog8", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详打开提单时是否上报广告埋点-兜底开关")
    public static final boolean getEC_PDP_ENABLE_BUY_NOW_AD_EVENT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_enable_buy_now_ad_event", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_enable_buy_now_ad_event", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_enable_buy_now_ad_event", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdena1buy1now1adev", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_enable_buy_now_ad_event");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_enable_buy_now_ad_event", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_enable_buy_now_ad_event", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_enable_buy_now_ad_event", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getpdena1buy1now1adev", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_enable_buy_now_ad_event", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getpdena1buy1now1adev", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详打开过程中增加埋点监控-兜底开关")
    public static final int getEC_PDP_ENABLE_OPEN_MONITOR() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_enable_open_monitor", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_enable_open_monitor", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_enable_open_monitor", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdena1ope3mon", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_enable_open_monitor");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_enable_open_monitor", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_enable_open_monitor", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_enable_open_monitor", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getpdena1ope3mon", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_enable_open_monitor", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getpdena1ope3mon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详视频UI调整")
    public static final int getEC_PDP_FLOAT_VIDEO_OPT() {
        int i;
        Object shopSetting;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isDouyinAndDefault() && !eCAppInfoService.isDyLite()) {
            i = 0;
        } else {
            i = 1;
        }
        Object objValueOf = Integer.valueOf(i);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_video_ui_opt", Integer.class, objValueOf, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objValueOf = OptSettingManager.getShopSetting("ec_pdp_video_ui_opt", obj, objValueOf);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_video_ui_opt", Integer.class, objValueOf, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objValueOf = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdflo3vidopt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_video_ui_opt");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_video_ui_opt", Integer.class, objValueOf, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_video_ui_opt", obj2, objValueOf);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_video_ui_opt", Integer.class, objValueOf, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getpdflo3vidopt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objValueOf;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_video_ui_opt", shopSetting);
                }
                objValueOf = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getpdflo3vidopt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) objValueOf).intValue();
    }

    @SettingPanel("商详直播小窗底部 margin")
    public static final int getEC_PDP_LIVE_WINDOW_BOTTOM_MARGIN() {
        Object shopSetting;
        Object shopSetting2 = 103;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_live_window_bottom_margin", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_live_window_bottom_margin", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_live_window_bottom_margin", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_PDP_LIVE_WINDOW_BOTTOM_MARGIN", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_live_window_bottom_margin");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_live_window_bottom_margin", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_live_window_bottom_margin", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_live_window_bottom_margin", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_PDP_LIVE_WINDOW_BOTTOM_MARGIN", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_live_window_bottom_margin", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_PDP_LIVE_WINDOW_BOTTOM_MARGIN", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详 Slice 缩放-兜底开关")
    public static final boolean getEC_PDP_OPT_SLICE_SCALE() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_opt_slice_scale", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_opt_slice_scale", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_opt_slice_scale", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_PDP_OPT_SLICE_SCALE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_opt_slice_scale");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_opt_slice_scale", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_opt_slice_scale", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_opt_slice_scale", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_PDP_OPT_SLICE_SCALE", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_opt_slice_scale", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_PDP_OPT_SLICE_SCALE", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详修复头图遮罩未下移问题-兜底开关")
    public static final boolean getEC_PDP_TRY_FIX_HEAD_COVER() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_try_fix_head_cover", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_try_fix_head_cover", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_try_fix_head_cover", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdtry1fix1hea5cov4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_try_fix_head_cover");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_try_fix_head_cover", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_try_fix_head_cover", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_try_fix_head_cover", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getpdtry1fix1hea5cov4", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_try_fix_head_cover", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getpdtry1fix1hea5cov4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("交易链路SaaS AB实验key")
    public static final List<String> getEC_SAAS_AB_KEY_LIST() {
        Object shopSetting;
        Object objListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"iesec_saas_shop_comment", "iesec_saas_pdp_search", "debug_flag"});
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_saas_ab_keys", List.class, objListOf, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objListOf = OptSettingManager.getShopSetting("iesec_saas_ab_keys", obj, objListOf);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_saas_ab_keys", List.class, objListOf, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objListOf = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getsaa1abkey4lis1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_saas_ab_keys");
                if (shopSetting == null || !(shopSetting instanceof List)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_saas_ab_keys", List.class, objListOf, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_saas_ab_keys", obj2, objListOf);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_saas_ab_keys", List.class, objListOf, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getsaa1abkey4lis1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objListOf;
                    }
                    C336040Czf.LIZLLL.put("iesec_saas_ab_keys", shopSetting);
                }
                objListOf = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getsaa1abkey4lis1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (List) objListOf;
    }

    @SettingPanel("Yata开关配置")
    public static final Map<String, Object> getEC_YATA_SWITCH_CONFIG() {
        Object shopSetting;
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_yata_switch_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyMap = OptSettingManager.getShopSetting("iesec_yata_switch_config", obj, objEmptyMap);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_yata_switch_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyMap = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getyaswicon7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_yata_switch_config");
                if (shopSetting == null || !(shopSetting instanceof Map)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_yata_switch_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_yata_switch_config", obj2, objEmptyMap);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_yata_switch_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getyaswicon7", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objEmptyMap;
                    }
                    C336040Czf.LIZLLL.put("iesec_yata_switch_config", shopSetting);
                }
                objEmptyMap = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getyaswicon7", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Map) objEmptyMap;
    }

    @SettingPanel("商详schema上报兜底开关")
    public static final boolean getENABLE_ECOM_PDP_SCHEMA_REPORT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("enable_ecom_pdp_schema_report", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("enable_ecom_pdp_schema_report", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("enable_ecom_pdp_schema_report", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getENABLE_ECOM_PDP_SCHEMA_REPORT", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("enable_ecom_pdp_schema_report");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("enable_ecom_pdp_schema_report", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("enable_ecom_pdp_schema_report", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("enable_ecom_pdp_schema_report", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getENABLE_ECOM_PDP_SCHEMA_REPORT", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("enable_ecom_pdp_schema_report", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getENABLE_ECOM_PDP_SCHEMA_REPORT", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("提单页开关汇总")
    public static final boolean getENABLE_FIRST_ENTER_QUICK_DISPATCH() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("enable_first_enter_quick_dispatch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("enable_first_enter_quick_dispatch", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("enable_first_enter_quick_dispatch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get8fir1ent3qui3dis13", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("enable_first_enter_quick_dispatch");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("enable_first_enter_quick_dispatch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("enable_first_enter_quick_dispatch", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("enable_first_enter_quick_dispatch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get8fir1ent3qui3dis13", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("enable_first_enter_quick_dispatch", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get8fir1ent3qui3dis13", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("entrance_info加工规则配置")
    public static final EntranceInfoWriteConfig getENTRANCE_INFO_CHECK_CONFIG() {
        Object shopSetting;
        Object entranceInfoWriteConfig = new EntranceInfoWriteConfig(null, null, Boolean.FALSE, null, null);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("entrance_info_check_config", EntranceInfoWriteConfig.class, entranceInfoWriteConfig, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    entranceInfoWriteConfig = OptSettingManager.getShopSetting("entrance_info_check_config", obj, entranceInfoWriteConfig);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("entrance_info_check_config", EntranceInfoWriteConfig.class, entranceInfoWriteConfig, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    entranceInfoWriteConfig = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get16inf2checon7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("entrance_info_check_config");
                if (shopSetting == null || !(shopSetting instanceof EntranceInfoWriteConfig)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("entrance_info_check_config", EntranceInfoWriteConfig.class, entranceInfoWriteConfig, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("entrance_info_check_config", obj2, entranceInfoWriteConfig);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("entrance_info_check_config", EntranceInfoWriteConfig.class, entranceInfoWriteConfig, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get16inf2checon7", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = entranceInfoWriteConfig;
                    }
                    C336040Czf.LIZLLL.put("entrance_info_check_config", shopSetting);
                }
                entranceInfoWriteConfig = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get16inf2checon7", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (EntranceInfoWriteConfig) entranceInfoWriteConfig;
    }

    @SettingPanel("entrance_info 白名单配置")
    public static final EntranceInfoReportConfig getENTRANCE_INFO_REPORT_TRACK() {
        Object shopSetting;
        Object entranceInfoReportConfig = new EntranceInfoReportConfig(5, Boolean.FALSE);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_entrance_info_report_track", EntranceInfoReportConfig.class, entranceInfoReportConfig, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    entranceInfoReportConfig = OptSettingManager.getShopSetting("ec_entrance_info_report_track", obj, entranceInfoReportConfig);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_entrance_info_report_track", EntranceInfoReportConfig.class, entranceInfoReportConfig, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    entranceInfoReportConfig = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get16inf2rep6tra15", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_entrance_info_report_track");
                if (shopSetting == null || !(shopSetting instanceof EntranceInfoReportConfig)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_entrance_info_report_track", EntranceInfoReportConfig.class, entranceInfoReportConfig, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_entrance_info_report_track", obj2, entranceInfoReportConfig);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_entrance_info_report_track", EntranceInfoReportConfig.class, entranceInfoReportConfig, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get16inf2rep6tra15", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = entranceInfoReportConfig;
                    }
                    C336040Czf.LIZLLL.put("ec_entrance_info_report_track", shopSetting);
                }
                entranceInfoReportConfig = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get16inf2rep6tra15", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (EntranceInfoReportConfig) entranceInfoReportConfig;
    }

    @SettingPanel("entrance_info 白名单配置")
    public static final EntranceInfoWhiteListConfig getENTRANCE_INFO_WHITE_LIST() {
        Object shopSetting;
        Object entranceInfoWhiteListConfig = new EntranceInfoWhiteListConfig(null, 0);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("entrance_info_white_list_config", EntranceInfoWhiteListConfig.class, entranceInfoWhiteListConfig, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    entranceInfoWhiteListConfig = OptSettingManager.getShopSetting("entrance_info_white_list_config", obj, entranceInfoWhiteListConfig);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("entrance_info_white_list_config", EntranceInfoWhiteListConfig.class, entranceInfoWhiteListConfig, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    entranceInfoWhiteListConfig = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get16inf2whi1lis1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("entrance_info_white_list_config");
                if (shopSetting == null || !(shopSetting instanceof EntranceInfoWhiteListConfig)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("entrance_info_white_list_config", EntranceInfoWhiteListConfig.class, entranceInfoWhiteListConfig, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("entrance_info_white_list_config", obj2, entranceInfoWhiteListConfig);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("entrance_info_white_list_config", EntranceInfoWhiteListConfig.class, entranceInfoWhiteListConfig, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get16inf2whi1lis1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = entranceInfoWhiteListConfig;
                    }
                    C336040Czf.LIZLLL.put("entrance_info_white_list_config", shopSetting);
                }
                entranceInfoWhiteListConfig = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get16inf2whi1lis1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (EntranceInfoWhiteListConfig) entranceInfoWhiteListConfig;
    }

    @SettingPanel("修复头图视频被遮挡问题开关")
    public static final boolean getHEAD_VIDEO_OPT_SWITCH() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_fix_head_video_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_fix_head_video_switch", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_fix_head_video_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get33vidopt1swi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_fix_head_video_switch");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_fix_head_video_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_fix_head_video_switch", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_fix_head_video_switch", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get33vidopt1swi", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_fix_head_video_switch", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get33vidopt1swi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("7分屏商详改版 1:1.5 样式-矮屏机单独生效")
    public static final int getIESEC_HALF_PDP_STYLE_SHORT_SCREEN() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_half_pdp_style_short_screen", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_half_pdp_style_short_screen", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_half_pdp_style_short_screen", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2hal1pdsty1sho12scr6", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_half_pdp_style_short_screen");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_half_pdp_style_short_screen", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_half_pdp_style_short_screen", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_half_pdp_style_short_screen", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get2hal1pdsty1sho12scr6", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_half_pdp_style_short_screen", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get2hal1pdsty1sho12scr6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详半屏分场景(ecom_scene_id)的开关配置，包括是否一次下滑关闭商详、1:1.5的类目ID等")
    public static final Map<String, Object> getIESEC_PDP_HALF_PANEL_SCENE_CONFIG() {
        Object shopSetting;
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_half_panel_scene_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyMap = OptSettingManager.getShopSetting("iesec_pdp_half_panel_scene_config", obj, objEmptyMap);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_half_panel_scene_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyMap = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getIESEC_PDP_HALF_PANEL_SCENE_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_half_panel_scene_config");
                if (shopSetting == null || !(shopSetting instanceof Map)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_half_panel_scene_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_half_panel_scene_config", obj2, objEmptyMap);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_half_panel_scene_config", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getIESEC_PDP_HALF_PANEL_SCENE_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objEmptyMap;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_half_panel_scene_config", shopSetting);
                }
                objEmptyMap = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getIESEC_PDP_HALF_PANEL_SCENE_CONFIG", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Map) objEmptyMap;
    }

    @SettingPanel("商详是否 pre_render 提单页")
    public static final boolean getIESEC_PDP_PRERENDER_BUY_NOW() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("buynow_h5_android_pdp_prerender", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("buynow_h5_android_pdp_prerender", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("buynow_h5_android_pdp_prerender", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2pdpre15buy1now1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("buynow_h5_android_pdp_prerender");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("buynow_h5_android_pdp_prerender", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("buynow_h5_android_pdp_prerender", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("buynow_h5_android_pdp_prerender", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get2pdpre15buy1now1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("buynow_h5_android_pdp_prerender", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get2pdpre15buy1now1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详 slice 更新 server time-兜底开关")
    public static final boolean getIESEC_PDP_UPDATE_SERVER_TIME() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_opt_slice_server_time", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_opt_slice_server_time", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_opt_slice_server_time", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getIESEC_PDP_UPDATE_SERVER_TIME", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_opt_slice_server_time");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_opt_slice_server_time", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_opt_slice_server_time", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_opt_slice_server_time", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getIESEC_PDP_UPDATE_SERVER_TIME", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_opt_slice_server_time", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getIESEC_PDP_UPDATE_SERVER_TIME", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("禁用SKU的APT")
    public static final boolean getIESEC_SKU_DISABLE_APT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_sku_disable_apt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_sku_disable_apt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_sku_disable_apt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get2sku1dis7apt", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_sku_disable_apt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_sku_disable_apt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_sku_disable_apt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_sku_disable_apt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get2sku1dis7apt", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_sku_disable_apt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get2sku1dis7apt", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("法务弹窗")
    public static final boolean getLAW_WINDOW_CONFIG() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecomterm_enable_law_window", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecomterm_enable_law_window", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecomterm_enable_law_window", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get17wincon7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecomterm_enable_law_window");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecomterm_enable_law_window", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecomterm_enable_law_window", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecomterm_enable_law_window", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get17wincon7", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecomterm_enable_law_window", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get17wincon7", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详展示弹窗")
    public static final int getLAW_WINDOW_SHOW_DELAY() {
        Object shopSetting;
        Object shopSetting2 = 3;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_disclaimer_optimize", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_disclaimer_optimize", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_disclaimer_optimize", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get17winsho11del5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_disclaimer_optimize");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_disclaimer_optimize", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_disclaimer_optimize", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_disclaimer_optimize", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get17winsho11del5", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_disclaimer_optimize", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get17winsho11del5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详打开二级页设置高度的白名单")
    public static final List<String> getPDP_ADJUST_SCHEMA_HEIGHT_WHITE_LIST() {
        Object shopSetting;
        Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_replace_secondary_page_height_percent", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyList = OptSettingManager.getShopSetting("iesec_pdp_replace_secondary_page_height_percent", obj, objEmptyList);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_replace_secondary_page_height_percent", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyList = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4adj1sch1heiwhi1lis1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_replace_secondary_page_height_percent");
                if (shopSetting == null || !(shopSetting instanceof List)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_replace_secondary_page_height_percent", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_replace_secondary_page_height_percent", obj2, objEmptyList);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_replace_secondary_page_height_percent", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4adj1sch1heiwhi1lis1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objEmptyList;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_replace_secondary_page_height_percent", shopSetting);
                }
                objEmptyList = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4adj1sch1heiwhi1lis1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (List) objEmptyList;
    }

    @SettingPanel("商详底部安全区适配-兜底开关")
    public static final boolean getPDP_BOTTOM_BAR_SAFE_AREA() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_bottom_bar_safe_area", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_bottom_bar_safe_area", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_bottom_bar_safe_area", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getPDP_BOTTOM_BAR_SAFE_AREA", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_bottom_bar_safe_area");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_bottom_bar_safe_area", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_bottom_bar_safe_area", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_bottom_bar_safe_area", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getPDP_BOTTOM_BAR_SAFE_AREA", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_bottom_bar_safe_area", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getPDP_BOTTOM_BAR_SAFE_AREA", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详chunk缓存问题修复")
    public static final boolean getPDP_CHUNK_CACHE_FIX() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("pdp_chunk_cache_fix", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("pdp_chunk_cache_fix", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("pdp_chunk_cache_fix", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4chu1cac1fix1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("pdp_chunk_cache_fix");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("pdp_chunk_cache_fix", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("pdp_chunk_cache_fix", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("pdp_chunk_cache_fix", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4chu1cac1fix1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("pdp_chunk_cache_fix", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4chu1cac1fix1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详加购动画优化-兜底开关")
    public static final boolean getPDP_ENABLE_OPT_ADD_CART_ANIMATION() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_opt_add_cart_animation", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_opt_add_cart_animation", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_opt_add_cart_animation", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getPDP_ENABLE_OPT_ADD_CART_ANIMATION", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_opt_add_cart_animation");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_opt_add_cart_animation", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_opt_add_cart_animation", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_opt_add_cart_animation", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getPDP_ENABLE_OPT_ADD_CART_ANIMATION", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_opt_add_cart_animation", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getPDP_ENABLE_OPT_ADD_CART_ANIMATION", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详头图图片加载优化-兜底开关")
    public static final boolean getPDP_ENABLE_OPT_PDP_HEAD_PIC_LOAD() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_opt_head_pic_load", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_opt_head_pic_load", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_opt_head_pic_load", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getPDP_ENABLE_OPT_PDP_HEAD_PIC_LOAD", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_opt_head_pic_load");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_opt_head_pic_load", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_opt_head_pic_load", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_opt_head_pic_load", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getPDP_ENABLE_OPT_PDP_HEAD_PIC_LOAD", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_opt_head_pic_load", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getPDP_ENABLE_OPT_PDP_HEAD_PIC_LOAD", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详性能优化-消息队列")
    public static final C0D3Z getPDP_ENTER_PERF_OPT_MESSAGE() {
        Object shopSetting;
        Object c0d3z = new C0D3Z(false, false, false, 300L, false, null, null);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_msg", C0D3Z.class, c0d3z, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    c0d3z = OptSettingManager.getShopSetting("ec_pdp_perf_opt_msg", obj, c0d3z);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_msg", C0D3Z.class, c0d3z, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    c0d3z = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4ent3per3opt1mes2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_perf_opt_msg");
                if (shopSetting == null || !(shopSetting instanceof C0D3Z)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_msg", C0D3Z.class, c0d3z, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_perf_opt_msg", obj2, c0d3z);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_msg", C0D3Z.class, c0d3z, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4ent3per3opt1mes2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = c0d3z;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_perf_opt_msg", shopSetting);
                }
                c0d3z = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4ent3per3opt1mes2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (C0D3Z) c0d3z;
    }

    @SettingPanel("商详性能优化一期")
    public static final C337150D3m getPDP_ENTER_PERF_OPT_V1() {
        Object shopSetting;
        C337150D3m c337150D3m = new C337150D3m(PageSessionHandleDelay.DEFAULT, 2000L, false, false, 1, 80, 50L, 2, false, false, true);
        if (!C336040Czf.LIZ()) {
            try {
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_v1", C337150D3m.class, c337150D3m, Setting.INSTANCE.isSticky());
                        if (obj == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = OptSettingManager.getShopSetting("ec_pdp_perf_opt_v1", obj, c337150D3m);
                    } else {
                        shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_v1", C337150D3m.class, c337150D3m, Setting.INSTANCE.isSticky());
                        if (shopSetting == null) {
                            Intrinsics.throwNpe();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4ent3per3opt1v1", "java/lang/Throwable", ProfileManager.VERSION);
                    shopSetting = c337150D3m;
                    return (C337150D3m) shopSetting;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_perf_opt_v1");
                if (shopSetting == null || !(shopSetting instanceof C337150D3m)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_v1", C337150D3m.class, c337150D3m, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_perf_opt_v1", obj2, c337150D3m);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_v1", C337150D3m.class, c337150D3m, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.e.co.ab.ec", "get4ent3per3opt1v1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = c337150D3m;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_perf_opt_v1", shopSetting);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4ent3per3opt1v1", "java/lang/Exception", ProfileManager.VERSION);
                shopSetting = c337150D3m;
                return (C337150D3m) shopSetting;
            }
        }
        return (C337150D3m) shopSetting;
    }

    @SettingPanel("商详性能优化二期")
    public static final C333820Cw5 getPDP_ENTER_PERF_OPT_V2() {
        Object shopSetting;
        C333820Cw5 c333820Cw5 = new C333820Cw5(4.0f, false, false, false, false, true, false, null, null, false, 0, 0, 0, false, 0);
        if (!C336040Czf.LIZ()) {
            try {
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_v2", C333820Cw5.class, c333820Cw5, Setting.INSTANCE.isSticky());
                        if (obj == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = OptSettingManager.getShopSetting("ec_pdp_perf_opt_v2", obj, c333820Cw5);
                    } else {
                        shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_v2", C333820Cw5.class, c333820Cw5, Setting.INSTANCE.isSticky());
                        if (shopSetting == null) {
                            Intrinsics.throwNpe();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4ent3per3opt1v2", "java/lang/Throwable", ProfileManager.VERSION);
                    shopSetting = c333820Cw5;
                    return (C333820Cw5) shopSetting;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_perf_opt_v2");
                if (shopSetting == null || !(shopSetting instanceof C333820Cw5)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_v2", C333820Cw5.class, c333820Cw5, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_perf_opt_v2", obj2, c333820Cw5);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_v2", C333820Cw5.class, c333820Cw5, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.e.co.ab.ec", "get4ent3per3opt1v2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = c333820Cw5;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_perf_opt_v2", shopSetting);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4ent3per3opt1v2", "java/lang/Exception", ProfileManager.VERSION);
                shopSetting = c333820Cw5;
                return (C333820Cw5) shopSetting;
            }
        }
        return (C333820Cw5) shopSetting;
    }

    @SettingPanel("商详修复视频直播小窗声音冲突-兜底开关")
    public static final boolean getPDP_FIX_VIDEO_LIVE_AUDIO_CONFLICT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_fix_video_live_audio_conflict", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_fix_video_live_audio_conflict", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_fix_video_live_audio_conflict", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4fix1vidliv1aud1con47", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_fix_video_live_audio_conflict");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_fix_video_live_audio_conflict", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_fix_video_live_audio_conflict", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_fix_video_live_audio_conflict", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4fix1vidliv1aud1con47", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_fix_video_live_audio_conflict", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4fix1vidliv1aud1con47", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详头图视频自动播放")
    public static final int getPDP_HEAD_VIDEO_AUTO_PLAY() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_video_auto_play", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_video_auto_play", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_video_auto_play", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4hea5vidaut3pla9", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_video_auto_play");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_video_auto_play", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_video_auto_play", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_video_auto_play", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4hea5vidaut3pla9", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_video_auto_play", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4hea5vidaut3pla9", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详大字模式适配")
    public static final int getPDP_LARGE_FONT_MODE() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_new_large_font_mode", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_new_large_font_mode", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_new_large_font_mode", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4lar1fon1mod8", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_new_large_font_mode");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_new_large_font_mode", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_new_large_font_mode", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_new_large_font_mode", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4lar1fon1mod8", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_new_large_font_mode", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4lar1fon1mod8", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详底部系统导航栏颜色适配-兜底开关")
    public static final boolean getPDP_NAV_BAR_COLOR() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_nav_bar_color", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_nav_bar_color", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_nav_bar_color", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getPDP_NAV_BAR_COLOR", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_nav_bar_color");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_nav_bar_color", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_nav_bar_color", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_nav_bar_color", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getPDP_NAV_BAR_COLOR", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_nav_bar_color", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getPDP_NAV_BAR_COLOR", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详底部系统导航栏颜色适配-生效的 schema 集合")
    public static final Map<String, String> getPDP_NAV_BAR_COLOR_SCHEMA_MAP() {
        Object shopSetting;
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_nav_bar_color_schema_map", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyMap = OptSettingManager.getShopSetting("ec_pdp_nav_bar_color_schema_map", obj, objEmptyMap);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_nav_bar_color_schema_map", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyMap = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getPDP_NAV_BAR_COLOR_SCHEMA_MAP", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_nav_bar_color_schema_map");
                if (shopSetting == null || !(shopSetting instanceof Map)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_nav_bar_color_schema_map", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_nav_bar_color_schema_map", obj2, objEmptyMap);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_nav_bar_color_schema_map", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getPDP_NAV_BAR_COLOR_SCHEMA_MAP", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objEmptyMap;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_nav_bar_color_schema_map", shopSetting);
                }
                objEmptyMap = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getPDP_NAV_BAR_COLOR_SCHEMA_MAP", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Map) objEmptyMap;
    }

    @SettingPanel("商详讲解回放视频优化")
    public static final int getPDP_OPT_REPLAY_VIDEO() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_replay_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_replay_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_replay_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4opt1rep3vid", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_replay_opt");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_replay_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_replay_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_replay_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4opt1rep3vid", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_replay_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4opt1rep3vid", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详筛查btm及埋点关系")
    public static final boolean getPDP_SAVE_BTM_EVENT_RELATIONS() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("pdp_save_btm_event_relations", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("pdp_save_btm_event_relations", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("pdp_save_btm_event_relations", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getPDP_SAVE_BTM_EVENT_RELATIONS", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("pdp_save_btm_event_relations");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("pdp_save_btm_event_relations", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("pdp_save_btm_event_relations", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("pdp_save_btm_event_relations", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getPDP_SAVE_BTM_EVENT_RELATIONS", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("pdp_save_btm_event_relations", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getPDP_SAVE_BTM_EVENT_RELATIONS", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详小屏机尺寸实验")
    public static final float getPDP_SMALL_DEVICE_RATIO_AB() {
        Object shopSetting;
        Object objValueOf = Float.valueOf(2.0f);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_small_device_ratio_ab", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objValueOf = OptSettingManager.getShopSetting("ec_pdp_small_device_ratio_ab", obj, objValueOf);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_small_device_ratio_ab", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objValueOf = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4sma2dev5rat2ab", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_small_device_ratio_ab");
                if (shopSetting == null || !(shopSetting instanceof Float)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_small_device_ratio_ab", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_small_device_ratio_ab", obj2, objValueOf);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_small_device_ratio_ab", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4sma2dev5rat2ab", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objValueOf;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_small_device_ratio_ab", shopSetting);
                }
                objValueOf = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4sma2dev5rat2ab", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) objValueOf).floatValue();
    }

    @SettingPanel("商详顶部新增高斯模糊")
    public static final boolean getPDP_TOP_GUIDE_GAUSS() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("pdp_top_guide_gauss", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("pdp_top_guide_gauss", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("pdp_top_guide_gauss", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get4top1guigau", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("pdp_top_guide_gauss");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("pdp_top_guide_gauss", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("pdp_top_guide_gauss", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("pdp_top_guide_gauss", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get4top1guigau", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("pdp_top_guide_gauss", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get4top1guigau", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("极致提单/组件化SKU上行报文裁剪")
    public static final boolean getSKU_UP_PACK_OPT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("sku_up_pack_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("sku_up_pack_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("sku_up_pack_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get35up1pac3opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("sku_up_pack_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("sku_up_pack_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("sku_up_pack_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("sku_up_pack_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get35up1pac3opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("sku_up_pack_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get35up1pac3opt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("Slice SDK 标签模板URL")
    public static final String getSLICE_ECTAG_TEMPLATE_URL() {
        Object shopSetting;
        Object shopSetting2;
        Object obj = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json";
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("iesec_slice_ectag_template", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_slice_ectag_template", obj2, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json");
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("iesec_slice_ectag_template", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json", Setting.INSTANCE.isSticky());
                    shopSetting2 = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting2 = obj3;
                    }
                }
                obj = shopSetting2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get11ecttem2url1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj4 = C336040Czf.LIZLLL.get("iesec_slice_ectag_template");
                if (obj4 == null || !(obj4 instanceof String)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj5 = ExperimentEntityUtiilKt.setting("iesec_slice_ectag_template", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json", Setting.INSTANCE.isSticky());
                            if (obj5 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_slice_ectag_template", obj5, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json");
                        } else {
                            Object obj6 = ExperimentEntityUtiilKt.setting("iesec_slice_ectag_template", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json", Setting.INSTANCE.isSticky());
                            shopSetting = obj6;
                            if (obj6 == null) {
                                Intrinsics.throwNpe();
                                shopSetting = obj6;
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get11ecttem2url1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json";
                    }
                    C336040Czf.LIZLLL.put("iesec_slice_ectag_template", shopSetting);
                    shopSetting2 = shopSetting;
                } else {
                    shopSetting2 = obj4;
                }
                obj = shopSetting2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get11ecttem2url1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) obj;
    }

    @SettingPanel("修复新商详异步 diff 可能导致的数据不一致问题")
    public static final boolean getTRY_FIX_ANCHOR_V4_DIFF_ERROR() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_try_fix_anchor_v4_diff_error", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_try_fix_anchor_v4_diff_error", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_try_fix_anchor_v4_diff_error", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get12fix1anc1v4dif1err1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_try_fix_anchor_v4_diff_error");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_try_fix_anchor_v4_diff_error", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_try_fix_anchor_v4_diff_error", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_try_fix_anchor_v4_diff_error", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get12fix1anc1v4dif1err1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_try_fix_anchor_v4_diff_error", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get12fix1anc1v4dif1err1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("第一帧缓存数据略过")
    public static final boolean getTRY_SKIP_FIRST_CACHE_FRAME() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_try_skip_first_cache_frame", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_try_skip_first_cache_frame", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_try_skip_first_cache_frame", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get12ski1fir1cac1fra2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_try_skip_first_cache_frame");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_try_skip_first_cache_frame", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_try_skip_first_cache_frame", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_try_skip_first_cache_frame", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get12ski1fir1cac1fra2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_try_skip_first_cache_frame", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get12ski1fir1cac1fra2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("Android获取ttnet监控网络耗时开放的path")
    public static final String getTTNET_MONITOR_PATH_LIST() {
        Object shopSetting;
        Object shopSetting2;
        Object obj = "{\"paths\":[\"\"]}";
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_ttnet_monitor_path_list", String.class, "{\"paths\":[\"\"]}", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_ttnet_monitor_path_list", obj2, "{\"paths\":[\"\"]}");
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("ec_ttnet_monitor_path_list", String.class, "{\"paths\":[\"\"]}", Setting.INSTANCE.isSticky());
                    shopSetting2 = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting2 = obj3;
                    }
                }
                obj = shopSetting2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get31monpat4lis1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj4 = C336040Czf.LIZLLL.get("ec_ttnet_monitor_path_list");
                if (obj4 == null || !(obj4 instanceof String)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj5 = ExperimentEntityUtiilKt.setting("ec_ttnet_monitor_path_list", String.class, "{\"paths\":[\"\"]}", Setting.INSTANCE.isSticky());
                            if (obj5 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_ttnet_monitor_path_list", obj5, "{\"paths\":[\"\"]}");
                        } else {
                            Object obj6 = ExperimentEntityUtiilKt.setting("ec_ttnet_monitor_path_list", String.class, "{\"paths\":[\"\"]}", Setting.INSTANCE.isSticky());
                            shopSetting = obj6;
                            if (obj6 == null) {
                                Intrinsics.throwNpe();
                                shopSetting = obj6;
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get31monpat4lis1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = "{\"paths\":[\"\"]}";
                    }
                    C336040Czf.LIZLLL.put("ec_ttnet_monitor_path_list", shopSetting);
                    shopSetting2 = shopSetting;
                } else {
                    shopSetting2 = obj4;
                }
                obj = shopSetting2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get31monpat4lis1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) obj;
    }

    @SettingPanel("极致提单缓存配置")
    public static final UltimateBuyCacheConfig getULTIMATE_BUY_CACHE_CONFIG() {
        Object shopSetting;
        Object ultimateBuyCacheConfig = new UltimateBuyCacheConfig(5, 300L, null);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ultimate_buy_cache_config", UltimateBuyCacheConfig.class, ultimateBuyCacheConfig, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    ultimateBuyCacheConfig = OptSettingManager.getShopSetting("ultimate_buy_cache_config", obj, ultimateBuyCacheConfig);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ultimate_buy_cache_config", UltimateBuyCacheConfig.class, ultimateBuyCacheConfig, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    ultimateBuyCacheConfig = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get19buy1cac1con7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ultimate_buy_cache_config");
                if (shopSetting == null || !(shopSetting instanceof UltimateBuyCacheConfig)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ultimate_buy_cache_config", UltimateBuyCacheConfig.class, ultimateBuyCacheConfig, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ultimate_buy_cache_config", obj2, ultimateBuyCacheConfig);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ultimate_buy_cache_config", UltimateBuyCacheConfig.class, ultimateBuyCacheConfig, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get19buy1cac1con7", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = ultimateBuyCacheConfig;
                    }
                    C336040Czf.LIZLLL.put("ultimate_buy_cache_config", shopSetting);
                }
                ultimateBuyCacheConfig = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get19buy1cac1con7", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (UltimateBuyCacheConfig) ultimateBuyCacheConfig;
    }

    @SettingPanel("Yata业务参数上报配置")
    public static final Map<String, Object> getYATA_INNER_TRACKER_BIZ_PARAMS() {
        Object shopSetting;
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("yata_inner_tracker_biz_params", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyMap = OptSettingManager.getShopSetting("yata_inner_tracker_biz_params", obj, objEmptyMap);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("yata_inner_tracker_biz_params", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    objEmptyMap = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get9inn1tra20biz1par8", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("yata_inner_tracker_biz_params");
                if (shopSetting == null || !(shopSetting instanceof Map)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("yata_inner_tracker_biz_params", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("yata_inner_tracker_biz_params", obj2, objEmptyMap);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("yata_inner_tracker_biz_params", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get9inn1tra20biz1par8", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = objEmptyMap;
                    }
                    C336040Czf.LIZLLL.put("yata_inner_tracker_biz_params", shopSetting);
                }
                objEmptyMap = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get9inn1tra20biz1par8", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Map) objEmptyMap;
    }

    @SettingPanel("购物车半屏适配直播开关")
    public final boolean getEC_CART_HALF_PANEL_ADAPT_LIVE() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_cart_half_panel_adapt_live", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_cart_half_panel_adapt_live", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_cart_half_panel_adapt_live", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_CART_HALF_PANEL_ADAPT_LIVE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_cart_half_panel_adapt_live");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_cart_half_panel_adapt_live", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_cart_half_panel_adapt_live", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_cart_half_panel_adapt_live", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_CART_HALF_PANEL_ADAPT_LIVE", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_cart_half_panel_adapt_live", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_CART_HALF_PANEL_ADAPT_LIVE", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("购物车半屏适配商详开关")
    public final boolean getEC_CART_HALF_PANEL_ADAPT_PDP() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_cart_half_panel_adapt_pdp", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_cart_half_panel_adapt_pdp", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_cart_half_panel_adapt_pdp", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_CART_HALF_PANEL_ADAPT_PDP", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_cart_half_panel_adapt_pdp");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_cart_half_panel_adapt_pdp", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_cart_half_panel_adapt_pdp", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_cart_half_panel_adapt_pdp", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_CART_HALF_PANEL_ADAPT_PDP", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_cart_half_panel_adapt_pdp", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_CART_HALF_PANEL_ADAPT_PDP", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("sku一步提单动画")
    public final boolean getEC_SKU_BUY_PANEL_ANIM() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_sku_buy_panel_anim", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_sku_buy_panel_anim", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_sku_buy_panel_anim", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_SKU_BUY_PANEL_ANIM", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_sku_buy_panel_anim");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_sku_buy_panel_anim", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_sku_buy_panel_anim", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_sku_buy_panel_anim", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_SKU_BUY_PANEL_ANIM", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_sku_buy_panel_anim", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_SKU_BUY_PANEL_ANIM", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("uplink失败时清除事件链缓存")
    public final boolean getEC_SKU_CLEAR_CLICK_AFTER_UPLINK() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_sku_clear_click_after_uplink", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_sku_clear_click_after_uplink", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_sku_clear_click_after_uplink", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getEC_SKU_CLEAR_CLICK_AFTER_UPLINK", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_sku_clear_click_after_uplink");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_sku_clear_click_after_uplink", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_sku_clear_click_after_uplink", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_sku_clear_click_after_uplink", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "getEC_SKU_CLEAR_CLICK_AFTER_UPLINK", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_sku_clear_click_after_uplink", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "getEC_SKU_CLEAR_CLICK_AFTER_UPLINK", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("提单页大字设置")
    public final boolean getIEC_BUYNOW_ENABLE_BIG_FONT() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("buynow_enable_big_font", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("buynow_enable_big_font", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("buynow_enable_big_font", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "get22buy2ena1big1fon1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("buynow_enable_big_font");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("buynow_enable_big_font", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("buynow_enable_big_font", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("buynow_enable_big_font", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ec", "get22buy2ena1big1fon1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("buynow_enable_big_font", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ec", "get22buy2ena1big1fon1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详Slice业务模板地址")
    public static final List<Map<String, Object>> getEC_PDP_SLICE_TEMPLATE_CONFIG() {
        Object shopSetting;
        ArrayList arrayList = new ArrayList();
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "base_info_title"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/base_info_title/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "base_info_price"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/base_info_price/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "base_info_offset"), TuplesKt.to("num", 2), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/base_info_offset/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "base_info_mask"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/base_info_mask/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "sku_preview"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/sku_preview/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "base_info_endorsement"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/base_info_endorsement/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "sku_specifications"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/sku_specifications/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "girdle_area"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/girdle_area/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "sale_mode"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/sale_mode/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "divider"), TuplesKt.to("num", 3), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/divider/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "logistics_title"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/logistics_title/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "logistics_desc"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/logistics_desc/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "guarantee_title"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/guarantee_title/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "base_info_brand_tag"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/base_info_brand_tag/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "collapse_detail"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/collapse_detail/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "discounts_coupons"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/discounts_coupons/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "activity_title"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/activity_title/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "product_properties"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/product_properties/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "product_rank"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/product_rank/main.json")));
        arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", "duty_free_progress"), TuplesKt.to("num", 1), TuplesKt.to("url", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/duty_free_progress/main.json")));
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_slice_templates", List.class, arrayList, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_pdp_slice_templates", obj, arrayList);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_slice_templates", List.class, arrayList, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ec", "getpdslitem2con7", "java/lang/Throwable", ProfileManager.VERSION);
            shopSetting = arrayList;
        }
        return (List) shopSetting;
    }
}
