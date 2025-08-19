package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.NextShowTabConfig;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabItemData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabList;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabListBffData;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592530N5s implements InterfaceC584340MpB {
    public static final C592530N5s LIZ = new C592530N5s();
    public static final List<TabItemData> LIZIZ = new ArrayList();
    public static TabListBffData LIZJ;
    public static String LIZLLL;
    public static boolean LJ;

    public static boolean LIZIZ() {
        TabList lynxData;
        List<TabItemData> tabs;
        TabListBffData tabListBffData;
        TabList lynxData2;
        NextShowTabConfig nextShowTabConfig;
        List<String> tabList;
        TabListBffData tabListBffData2 = LIZJ;
        if (tabListBffData2 == null || (lynxData = tabListBffData2.getLynxData()) == null || (tabs = lynxData.getTabs()) == null || !(!tabs.isEmpty()) || (tabListBffData = LIZJ) == null || (lynxData2 = tabListBffData.getLynxData()) == null || (nextShowTabConfig = lynxData2.getNextShowTabConfig()) == null || (tabList = nextShowTabConfig.getTabList()) == null || !(!tabList.isEmpty()) || !(!((ArrayList) LIZIZ).isEmpty())) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        String jSONString;
        TabList lynxData;
        TabList lynxData2;
        List<TabItemData> tabs;
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "MultiTabDataFetcher#generateDefaultTabData");
        try {
            TabListBffData tabListBffData = (TabListBffData) GsonUtil.fromJson("{\"lynx_schema\":\"hybrid://lynxview?biz_tag=ec_na_mall&enable_code_cache=1&enable_js_runtime=true&scene_tag=ec_na_mall_tab_header&surl=https%3A%2F%2Flf-ecom-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fecom%2Flynx%2Fecom_mall_cards%2Fcards%2Ftab_header%2Ftemplate.js&use_ecom_image=1\",\"lynx_data\":{\"left_entrance\":{\"item_list\":[{\"tab_id\":\"mall_tab_message\",\"tab_title\":\"消息\",\"icon_url_light\":\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/94da8b32612a4aa1b96fc105cd03c0af~tplv-8jisjyls3a-image.image\",\"icon_url_dark\":\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/7effd586df2f40379282fc853091595f~tplv-8jisjyls3a-image.image\",\"icon_lottie_light\":\"\",\"icon_lottie_dark\":\"\",\"template_url\":\"\",\"link\":\"aweme://ecomcs_im/message_list?origin_enter_from=mall\",\"tab_container_type\":2,\"btm\":\"c09928.d719875\",\"corner_mark_data_list\":[],\"bubble_msg\":[],\"launch_extra\":\"{\\\"btm\\\": \\\"c09928.d719875\\\", \\\"icon_url_dark\\\": \\\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/7effd586df2f40379282fc853091595f~tplv-8jisjyls3a-image.image\\\", \\\"component_type\\\": 1, \\\"container_type\\\": 2, \\\"icon_url_light\\\": \\\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/94da8b32612a4aa1b96fc105cd03c0af~tplv-8jisjyls3a-image.image\\\"}\",\"module_id\":\"top_multi_tab\",\"benefit_freq_config\":{\"tab_id\":\"\",\"bubble_day_show_times\":0,\"red_tag_day_show_times\":0},\"component_id\":\"5\",\"tab_order\":1,\"icon_list\":[],\"extra\":{\"tip_msg\":\"\"}}]},\"tab_list\":[{\"tab_id\":\"mall_tab_feed\",\"tab_title\":\"逛街\",\"icon_url_light\":\"\",\"icon_url_dark\":\"\",\"icon_lottie_light\":\"\",\"icon_lottie_dark\":\"\",\"link\":\"\",\"tab_container_type\":1,\"btm\":\"a1.b510958\",\"corner_mark_data_list\":[],\"bubble_msg\":[],\"launch_extra\":\"{\\\"btm\\\": \\\"a1.b510958\\\", \\\"component_type\\\": 2, \\\"container_type\\\": 1, \\\"icon_lottie_dark\\\": \\\"\\\", \\\"icon_lottie_light\\\": \\\"\\\"}\",\"module_id\":\"top_multi_tab\",\"benefit_freq_config\":{\"tab_id\":\"\",\"bubble_day_show_times\":20,\"red_tag_day_show_times\":20},\"component_id\":\"7\",\"tab_order\":1,\"icon_list\":[],\"extra\":{}},{\"tab_id\":\"mall_tab_shopping\",\"tab_title\":\"购物\",\"icon_url_light\":\"\",\"icon_url_dark\":\"\",\"icon_lottie_light\":\"\",\"icon_lottie_dark\":\"\",\"template_url\":\"\",\"link\":\"\",\"tab_container_type\":1,\"btm\":\"a1.b250658\",\"corner_mark_data_list\":[],\"bubble_msg\":[],\"launch_extra\":\"{\\\"btm\\\": \\\"a1.b250658\\\", \\\"component_type\\\": 2, \\\"container_type\\\": 1}\",\"module_id\":\"top_multi_tab\",\"benefit_freq_config\":{\"tab_id\":\"\",\"bubble_day_show_times\":20,\"red_tag_day_show_times\":20},\"component_id\":\"2\",\"tab_order\":2,\"icon_list\":[],\"extra\":{}}],\"right_entrance\":{\"item_list\":[{\"tab_id\":\"mall_tab_cart\",\"tab_title\":\"购物车\",\"icon_url_light\":\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/b12c996975d44746918cd8df320af6ac~tplv-8jisjyls3a-image.image\",\"icon_url_dark\":\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/5db6af1709ae450cb7ca434ae0aaf95f~tplv-8jisjyls3a-image.image\",\"icon_lottie_light\":\"\",\"icon_lottie_dark\":\"\",\"template_url\":\"\",\"link\":\"sslocal://ecom_cart?new_source_type=xtab_homepage&ecom_scene_id=&cart_ids=&shop_ids=&anchor_cart_id=&dialog_coupon_consult_type=\",\"tab_container_type\":2,\"btm\":\"c09928.d587241\",\"corner_mark_data_list\":[],\"bubble_msg\":[],\"launch_extra\":\"{\\\"btm\\\": \\\"c09928.d587241\\\", \\\"icon_url_dark\\\": \\\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/5db6af1709ae450cb7ca434ae0aaf95f~tplv-8jisjyls3a-image.image\\\", \\\"component_type\\\": 1, \\\"container_type\\\": 2, \\\"icon_url_light\\\": \\\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/b12c996975d44746918cd8df320af6ac~tplv-8jisjyls3a-image.image\\\"}\",\"module_id\":\"top_multi_tab\",\"benefit_freq_config\":{\"tab_id\":\"\",\"bubble_day_show_times\":20,\"red_tag_day_show_times\":20},\"component_id\":\"6\",\"tab_order\":1,\"icon_list\":[],\"extra\":{\"tip_msg\":\"\"}}]},\"track_data\":{\"exposure_data\":[{\"event_name\":\"show_mall_tab\",\"params\":{\"tab_id\":\"mall_tab_feed\",\"tab_name\":\"逛街\",\"tab_order\":\"0\"}},{\"event_name\":\"show_mall_tab\",\"params\":{\"tab_id\":\"mall_tab_shopping\",\"tab_name\":\"购物\",\"tab_order\":\"1\"}}]},\"default_tab_id\":\"mall_tab_shopping\",\"next_show_tab_config\":{\"left_entrance\":[\"mall_tab_message\"],\"tab_list\":[\"mall_tab_feed\",\"mall_tab_shopping\"],\"right_entrance\":[\"mall_tab_cart\"]},\"corner_mark_priority_by_tab\":[\"mall_tab_order\",\"mall_tab_cart\",\"mall_tab_shopping\",\"mall_tab_feed\",\"mall_tab_live\",\"mall_tab_follow\",\"mall_tab_message\"],\"default_tab_header_height\":44,\"ecom_scene_id\":\"1099,1031\",\"next_show_data\":{\"left_entrance\":{\"item_list\":[{\"tab_id\":\"mall_tab_message\",\"tab_title\":\"消息\",\"icon_url_light\":\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/94da8b32612a4aa1b96fc105cd03c0af~tplv-8jisjyls3a-image.image\",\"icon_url_dark\":\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/7effd586df2f40379282fc853091595f~tplv-8jisjyls3a-image.image\",\"icon_lottie_light\":\"\",\"icon_lottie_dark\":\"\",\"template_url\":\"\",\"link\":\"aweme://ecomcs_im/message_list?origin_enter_from=mall\",\"tab_container_type\":2,\"btm\":\"c09928.d719875\",\"corner_mark_data_list\":[],\"bubble_msg\":[],\"launch_extra\":\"{\\\"btm\\\": \\\"c09928.d719875\\\", \\\"icon_url_dark\\\": \\\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/7effd586df2f40379282fc853091595f~tplv-8jisjyls3a-image.image\\\", \\\"component_type\\\": 1, \\\"container_type\\\": 2, \\\"icon_url_light\\\": \\\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/94da8b32612a4aa1b96fc105cd03c0af~tplv-8jisjyls3a-image.image\\\"}\",\"module_id\":\"top_multi_tab\",\"benefit_freq_config\":{\"tab_id\":\"\",\"bubble_day_show_times\":0,\"red_tag_day_show_times\":0},\"component_id\":\"5\",\"tab_order\":1,\"icon_list\":[],\"extra\":{\"tip_msg\":\"\"}}]},\"tab_list\":[{\"tab_id\":\"mall_tab_feed\",\"tab_title\":\"逛街\",\"icon_url_light\":\"\",\"icon_url_dark\":\"\",\"icon_lottie_light\":\"\",\"icon_lottie_dark\":\"\",\"template_url\":\"\",\"link\":\"\",\"tab_container_type\":1,\"btm\":\"a1.b510958\",\"corner_mark_data_list\":[],\"bubble_msg\":[],\"launch_extra\":\"{\\\"btm\\\": \\\"a1.510958\\\", \\\"container_url\\\": \\\"\\\", \\\"component_type\\\": 2, \\\"container_type\\\": 1, \\\"icon_lottie_dark\\\": \\\"\\\", \\\"icon_lottie_light\\\": \\\"\\\"}\",\"module_id\":\"top_multi_tab\",\"benefit_freq_config\":{\"tab_id\":\"\",\"bubble_day_show_times\":20,\"red_tag_day_show_times\":20},\"component_id\":\"7\",\"tab_order\":1,\"icon_list\":[],\"extra\":{}},{\"tab_id\":\"mall_tab_shopping\",\"tab_title\":\"购物\",\"icon_url_light\":\"\",\"icon_url_dark\":\"\",\"icon_lottie_light\":\"\",\"icon_lottie_dark\":\"\",\"template_url\":\"\",\"link\":\"\",\"tab_container_type\":1,\"btm\":\"a1.b250658\",\"corner_mark_data_list\":[],\"bubble_msg\":[],\"launch_extra\":\"{\\\"btm\\\": \\\"a1.b250658\\\", \\\"component_type\\\": 2, \\\"container_type\\\": 1}\",\"module_id\":\"top_multi_tab\",\"benefit_freq_config\":{\"tab_id\":\"\",\"bubble_day_show_times\":20,\"red_tag_day_show_times\":20},\"component_id\":\"2\",\"tab_order\":2,\"icon_list\":[],\"extra\":{}}],\"right_entrance\":{\"item_list\":[{\"tab_id\":\"mall_tab_cart\",\"tab_title\":\"购物车\",\"icon_url_light\":\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/b12c996975d44746918cd8df320af6ac~tplv-8jisjyls3a-image.image\",\"icon_url_dark\":\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/5db6af1709ae450cb7ca434ae0aaf95f~tplv-8jisjyls3a-image.image\",\"icon_lottie_light\":\"\",\"icon_lottie_dark\":\"\",\"template_url\":\"\",\"link\":\"sslocal://ecom_cart?new_source_type=xtab_homepage&ecom_scene_id=&cart_ids=&shop_ids=&anchor_cart_id=&dialog_coupon_consult_type=\",\"tab_container_type\":2,\"btm\":\"c09928.d587241\",\"corner_mark_data_list\":[],\"bubble_msg\":[],\"launch_extra\":\"{\\\"btm\\\": \\\"c09928.d587241\\\", \\\"icon_url_dark\\\": \\\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/5db6af1709ae450cb7ca434ae0aaf95f~tplv-8jisjyls3a-image.image\\\", \\\"component_type\\\": 1, \\\"container_type\\\": 2, \\\"icon_url_light\\\": \\\"https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/b12c996975d44746918cd8df320af6ac~tplv-8jisjyls3a-image.image\\\"}\",\"module_id\":\"top_multi_tab\",\"benefit_freq_config\":{\"tab_id\":\"\",\"bubble_day_show_times\":20,\"red_tag_day_show_times\":20},\"component_id\":\"6\",\"tab_order\":1,\"icon_list\":[],\"extra\":{\"tip_msg\":\"\"}}]}}}}", TabListBffData.class);
            LIZJ = tabListBffData;
            if (tabListBffData != null && (lynxData2 = tabListBffData.getLynxData()) != null && (tabs = lynxData2.getTabs()) != null) {
                ((ArrayList) LIZIZ).addAll(tabs);
            }
            TabListBffData tabListBffData2 = LIZJ;
            if (tabListBffData2 != null && (lynxData = tabListBffData2.getLynxData()) != null) {
                jSONString = FormatExtensionKtKt.toJSONString(lynxData);
            } else {
                jSONString = null;
            }
            LIZLLL = jSONString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.vie1.mul40", "gedeftabd", "java/lang/Exception", ProfileManager.VERSION);
            String strC = O.C("MultiMallTabPreloadUtils:generateDefaultTabData error: ", e.getMessage());
            Lazy lazy2 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, strC);
            EnsureManager.ensureNotReachHere(e, strC);
        }
    }

    public static TabListBffData LIZLLL(Context context) {
        if (context == null) {
            return null;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "MultiTabDataFetcher#fetchTabDataOrCache");
        if (!LIZIZ()) {
            LIZJ(context);
        }
        return LIZJ;
    }

    public static void LJFF(TabListBffData data) {
        String jSONString;
        TabList lynxData;
        List<TabItemData> tabs;
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "MultiTabDataFetcher#setTabData");
        LIZJ = data;
        TabList lynxData2 = data.getLynxData();
        if (lynxData2 != null && (tabs = lynxData2.getTabs()) != null) {
            ((ArrayList) LIZIZ).addAll(tabs);
        }
        TabListBffData tabListBffData = LIZJ;
        if (tabListBffData != null && (lynxData = tabListBffData.getLynxData()) != null) {
            jSONString = FormatExtensionKtKt.toJSONString(lynxData);
        } else {
            jSONString = null;
        }
        LIZLLL = jSONString;
    }

    public static void LIZJ(Context context) {
        TabListBffData tabListBffData;
        TabListBffData tabListBffData2;
        TabList lynxData;
        NextShowTabConfig nextShowTabConfig;
        List<String> tabList;
        TabList lynxData2;
        List<TabItemData> tabs;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "MultiTabDataFetcher#fetchTabData");
        new Object() { // from class: X.0N5t
        }.getClass();
        C037K c037k = (C037K) SettingsManager.getInstance().getValueSafely("mall_clear_top_multi_tab_config", C037K.class, null);
        String string = "";
        if (c037k != null && (numLIZ = c037k.LIZ()) != null && numLIZ.intValue() == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLIZJ = c037k.LIZJ();
            if (lLIZJ != null) {
                long jLongValue = lLIZJ.longValue();
                Long lLIZIZ = c037k.LIZIZ();
                if (lLIZIZ != null) {
                    long jLongValue2 = lLIZIZ.longValue();
                    if (jLongValue + 1 <= jCurrentTimeMillis && jCurrentTimeMillis < jLongValue2) {
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "ec_mall_lynx_cache", 0);
                        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                        sharedPreferences.edit().remove("top_multi_tab").apply();
                        C0NHX.LIZ.putString("top_multi_tab", "");
                    }
                }
            }
        }
        if (C592550N5u.LIZ == null) {
            C592550N5u.LIZ = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mall_multi_tab_storage_opt", true));
        }
        if (Intrinsics.areEqual(C592550N5u.LIZ, Boolean.TRUE)) {
            string = C0NHX.LIZ.getString("top_multi_tab", "");
        } else {
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "ec_mall_lynx_cache", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
            String string2 = sharedPreferences2.getString("top_multi_tab", "");
            if (string2 != null) {
                string = string2;
            }
        }
        ((ArrayList) LIZIZ).clear();
        if (string.length() > 0) {
            try {
                TabListBffData tabListBffData3 = (TabListBffData) GsonUtil.fromJson(string, TabListBffData.class);
                if (tabListBffData3 != null) {
                    LJFF(tabListBffData3);
                }
                TabListBffData tabListBffData4 = LIZJ;
                if (tabListBffData4 != null && tabListBffData4.getLynxData() != null && (((tabListBffData = LIZJ) == null || (lynxData2 = tabListBffData.getLynxData()) == null || (tabs = lynxData2.getTabs()) == null || !tabs.isEmpty()) && ((tabListBffData2 = LIZJ) == null || (lynxData = tabListBffData2.getLynxData()) == null || (nextShowTabConfig = lynxData.getNextShowTabConfig()) == null || (tabList = nextShowTabConfig.getTabList()) == null || !tabList.isEmpty()))) {
                    return;
                }
                LJ();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.vie1.mul40", "fettabd", "java/lang/Exception", ProfileManager.VERSION);
                LJ();
                return;
            }
        }
        LJ();
    }

    @Override // X.InterfaceC584340MpB
    public final Object LIZ(Context context, String pageName) {
        TabListBffData tabListBffData;
        String lynxSchema;
        String strLJIILIIL;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(pageName, "xtab_homepage") && C0NA8.LJFF() && ABManager.getInstance().getBooleanValue(true, "mall_multi_tab_pre_load", 31744, false)) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "MultiTabDataFetcher#getCardList");
            LIZJ(context);
            String str = LIZLLL;
            if (str == null || (tabListBffData = LIZJ) == null || (lynxSchema = tabListBffData.getLynxSchema()) == null || (strLJIILIIL = C589700Mxp.LJIILIIL(lynxSchema)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C0NAV(51034, lynxSchema, null, strLJIILIIL, str, null));
            return arrayList;
        }
        return null;
    }
}
