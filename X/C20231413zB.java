package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13zB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20231413zB {
    public static String LIZ = "";
    public static String LIZIZ = "";

    public static String LIZ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : "notice_function" : "mp_landing_page" : "homepage" : "sidebar_function" : "main_function";
    }

    public static String LIZIZ(int i) {
        return i == 4 ? "feed_card" : "solid_entrance";
    }

    public static String LIZLLL(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : "notice_function" : "feed_card_landing_page" : "homepage" : "setting_page" : "personal_homepage_mp";
    }

    public static String LJII(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : "notice_function" : "feed_card" : "homepage" : "sidebar_function" : "main_function";
    }

    public static String LIZJ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                    } else {
                        return "feed_card";
                    }
                }
                return LIZ;
            }
            return "sidebar_function";
        }
        return "main_function";
    }

    public static String LJ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        String str = MicroConstants.Scene.HOMEPAGE;
                        Intrinsics.checkNotNull(str);
                        return str;
                    }
                    String str2 = MicroConstants.Scene.FEED_CARD;
                    Intrinsics.checkNotNull(str2);
                    return str2;
                }
                String str3 = MicroConstants.Scene.HOMEPAGE;
                Intrinsics.checkNotNull(str3);
                return str3;
            }
            String str4 = MicroConstants.Scene.SETTING_PAGE;
            Intrinsics.checkNotNull(str4);
            return str4;
        }
        String str5 = MicroConstants.Scene.PERSONAL_HOMEPAGE_MP;
        Intrinsics.checkNotNull(str5);
        return str5;
    }

    public static void LJIILJJIL(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_bottom_bar_click", mapBuilder);
    }

    public static void LJIILL(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_bottom_bar_show", mapBuilder);
    }

    public static void LJIIZILJ(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_click_search", mapBuilder);
    }

    public static void LJIJJ(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("if_more_detail", "0");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_deep_module_draw", mapBuilder);
    }

    public static LandingPageMiniAppInfo LJJIJ(String str) {
        String appId;
        int techType;
        SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(str).build();
        LandingPageMiniAppInfo landingPageMiniAppInfo = new LandingPageMiniAppInfo();
        if (schemaInfoBuild != null) {
            appId = schemaInfoBuild.getAppId();
        } else {
            appId = null;
        }
        landingPageMiniAppInfo.setAppId(appId);
        if (schemaInfoBuild != null) {
            techType = schemaInfoBuild.getTechType();
        } else {
            techType = 1;
        }
        landingPageMiniAppInfo.setType(techType);
        return landingPageMiniAppInfo;
    }

    public static void LJIIIIZZ(String subSource, String str) {
        Intrinsics.checkNotNullParameter(subSource, "subSource");
        LIZ = subSource;
        try {
            if (str == null) {
                str = "";
            }
            String strOptString = new JSONObject(str).optString("subscribe_msg_extra", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            LIZIZ = strOptString;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.com.uti.lan3", "ind", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIJ(int i, String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", LIZJ(i));
        eventMapBuilderNewBuilder.appendParam("click_module_name", moduleName);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landpage_fix_module_click", mapBuilder);
    }

    public static void LJIIJJI(int i, String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", LIZJ(i));
        eventMapBuilderNewBuilder.appendParam("module_name", moduleName);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landpage_fix_module_show", mapBuilder);
    }

    public static void LJIIL(int i, String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", LIZJ(i));
        eventMapBuilderNewBuilder.appendParam("module_name", moduleName);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landpage_fixsub_module_show", mapBuilder);
    }

    public static void LJIJ(int i, String searchSource) {
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("search_source", searchSource);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_click_search", mapBuilder);
    }

    public static void LJIL(int i, LandingPageMiniAppInfo miniAppInfo) {
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", miniAppInfo.getAppName());
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_long_press_collect", mapBuilder);
    }

    public static void LJJIIZI(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        if (!StringsKt__StringsKt.isBlank(LIZ)) {
            map.put("sub_source", LIZ);
        }
        if (!StringsKt__StringsKt.isBlank(LIZIZ)) {
            try {
                JSONObject jSONObject = new JSONObject(LIZIZ);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next, ""));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.com.uti.lan3", "oev3", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (Map<String, String>) map, "com.ss.android.ugc.aweme.miniapp_impl.landingpage.common.util.LandingPageDataReporter", "com.ss.android.ugc.aweme.miniapp_impl.landingpage.common.util.LandingPageDataReporter", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LJIILLIIL(int i, int i2, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        if (i2 != 1001) {
            if (i2 != 1002) {
                str2 = "recommend";
            } else {
                str2 = "collection";
            }
        } else {
            str2 = "recently";
        }
        eventMapBuilderNewBuilder.appendParam("click_position", str2);
        eventMapBuilderNewBuilder.appendParam("tab", str);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_click_more", mapBuilder);
    }

    public static void LJIJJLI(int i, LandingPageMiniAppInfo miniAppInfo, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", miniAppInfo.getAppName());
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        if (z) {
            str = "recently";
        } else {
            str = "collection";
        }
        eventMapBuilderNewBuilder.appendParam("position", str);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_long_press_cancel_collect", mapBuilder);
    }

    public static void LJJ(int i, LandingPageMiniAppInfo miniAppInfo, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", miniAppInfo.getAppName());
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("whether_collect", str);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_long_press_delete", mapBuilder);
    }

    public static void LJJIIJ(int i, int i2, HomePageLandingParam homePageLandingParam) {
        String homepageEnterFrom;
        String homepageEnterMethod;
        String homepageEntranceStatus;
        String homepageGroupId;
        String homepageBizId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MicroConstants.Key.VERSION, i2);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        String homepageComponentId = null;
        if (homePageLandingParam != null) {
            homepageEnterFrom = homePageLandingParam.getHomepageEnterFrom();
        } else {
            homepageEnterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_enter_from", homepageEnterFrom);
        if (homePageLandingParam != null) {
            homepageEnterMethod = homePageLandingParam.getHomepageEnterMethod();
        } else {
            homepageEnterMethod = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_enter_method", homepageEnterMethod);
        if (homePageLandingParam != null) {
            homepageEntranceStatus = homePageLandingParam.getHomepageEntranceStatus();
        } else {
            homepageEntranceStatus = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_entrance_status", homepageEntranceStatus);
        if (homePageLandingParam != null) {
            homepageGroupId = homePageLandingParam.getHomepageGroupId();
        } else {
            homepageGroupId = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_group_id", homepageGroupId);
        if (homePageLandingParam != null) {
            homepageBizId = homePageLandingParam.getHomepageBizId();
        } else {
            homepageBizId = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_biz_id", homepageBizId);
        if (homePageLandingParam != null) {
            homepageComponentId = homePageLandingParam.getHomepageComponentId();
        }
        eventMapBuilderNewBuilder.appendParam("homepage_component_id", homepageComponentId);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_show", mapBuilder);
    }

    public static void LJJIIJZLJL(int i, long j, HomePageLandingParam homePageLandingParam) {
        String homepageEnterFrom;
        String homepageEnterMethod;
        String homepageEntranceStatus;
        String homepageGroupId;
        String homepageBizId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        String homepageComponentId = null;
        if (homePageLandingParam != null) {
            homepageEnterFrom = homePageLandingParam.getHomepageEnterFrom();
        } else {
            homepageEnterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_enter_from", homepageEnterFrom);
        if (homePageLandingParam != null) {
            homepageEnterMethod = homePageLandingParam.getHomepageEnterMethod();
        } else {
            homepageEnterMethod = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_enter_method", homepageEnterMethod);
        if (homePageLandingParam != null) {
            homepageEntranceStatus = homePageLandingParam.getHomepageEntranceStatus();
        } else {
            homepageEntranceStatus = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_entrance_status", homepageEntranceStatus);
        if (homePageLandingParam != null) {
            homepageGroupId = homePageLandingParam.getHomepageGroupId();
        } else {
            homepageGroupId = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_group_id", homepageGroupId);
        if (homePageLandingParam != null) {
            homepageBizId = homePageLandingParam.getHomepageBizId();
        } else {
            homepageBizId = null;
        }
        eventMapBuilderNewBuilder.appendParam("homepage_biz_id", homepageBizId);
        if (homePageLandingParam != null) {
            homepageComponentId = homePageLandingParam.getHomepageComponentId();
        }
        eventMapBuilderNewBuilder.appendParam("homepage_component_id", homepageComponentId);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_stay_duration", mapBuilder);
    }

    public static void LJIILIIL(int i, int i2, String moduleName, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", LIZJ(i));
        eventMapBuilderNewBuilder.appendParam("module_name", moduleName);
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_empty", str);
        eventMapBuilderNewBuilder.appendParam("mp_num", i2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landpage_module_show", mapBuilder);
    }

    public static void LJIJI(int i, int i2, String enterSource, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("if_more_detail", str);
        eventMapBuilderNewBuilder.appendParam("mp_show_num", i2);
        eventMapBuilderNewBuilder.appendParam("enter_source", enterSource);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_collection_module_enter", mapBuilder);
    }

    public static void LJJI(int i, int i2, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_source", LJII(i));
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        eventMapBuilderNewBuilder.appendParam("err_no", i2);
        eventMapBuilderNewBuilder.appendParam("err_msg", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_lynx_load_result", mapBuilder);
    }

    public static void LJJIFFI(int i, LandingPageMiniAppInfo landingPageMiniAppInfo, String moduleName, String clickPosition) throws NumberFormatException {
        String appId;
        int i2;
        String index;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("from_page", LIZJ(i));
        eventMapBuilderNewBuilder.appendParam("module_name", moduleName);
        String appName = null;
        if (landingPageMiniAppInfo != null) {
            appId = landingPageMiniAppInfo.getAppId();
        } else {
            appId = null;
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", appId);
        if (landingPageMiniAppInfo != null) {
            appName = landingPageMiniAppInfo.getAppName();
        }
        eventMapBuilderNewBuilder.appendParam("mp_name", appName);
        if (landingPageMiniAppInfo != null && (index = landingPageMiniAppInfo.getIndex()) != null) {
            i2 = Integer.parseInt(index);
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("position", i2 + 1);
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landingpage_press_click", mapBuilder);
    }

    public static void LJJIII(int i, int i2, int i3, String query) {
        String str;
        Intrinsics.checkNotNullParameter(query, "query");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", LJII(i));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("mp_result_num", i2);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    str = "";
                } else {
                    str = "collection";
                }
            } else {
                str = "recently";
            }
        } else {
            str = "main";
        }
        eventMapBuilderNewBuilder.appendParam("search_source", str);
        eventMapBuilderNewBuilder.appendParam("query", query);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_search_result", mapBuilder);
    }

    public static void LJIIIZ(String location, int i, LandingPageMiniAppInfo miniAppInfo, String logExtra, Map map) {
        String str;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", miniAppInfo.getAppName());
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, LJ(i));
        eventMapBuilderNewBuilder.appendParam("launch_from", LIZLLL(i));
        eventMapBuilderNewBuilder.appendParam("location", location);
        int type = miniAppInfo.getType();
        if (type != -2) {
            if (type != 4) {
                if (type != 1 && type == 2) {
                    str = "micro_game";
                } else {
                    str = "micro_app";
                }
            } else {
                str = "sonic_game";
            }
        } else {
            str = "cloud_game";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
        eventMapBuilderNewBuilder.appendParam("entrance_form", LIZIZ(i));
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", LIZ(i));
        eventMapBuilderNewBuilder.appendParam("enter_position", location);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (StringExtKt.isNotNullOrEmpty(logExtra)) {
            try {
                JSONObject jSONObject = new JSONObject(logExtra);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.com.uti.lan3", "mpcl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String logExtra2 = miniAppInfo.getLogExtra();
        if (logExtra2 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(logExtra2);
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    eventMapBuilderNewBuilder.appendParam(next2, JSONObjectProtectorUtils.getString(jSONObject2, next2));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.com.uti.lan3", "mpcl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_click", mapBuilder);
    }

    public static void LJJIIZ(String location, int i, LandingPageMiniAppInfo miniAppInfo, String logExtra, Map map) {
        String str;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", miniAppInfo.getAppId());
        eventMapBuilderNewBuilder.appendParam("mp_name", miniAppInfo.getAppName());
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, LJ(i));
        eventMapBuilderNewBuilder.appendParam("launch_from", LIZLLL(i));
        eventMapBuilderNewBuilder.appendParam("location", location);
        int type = miniAppInfo.getType();
        if (type != -2) {
            if (type != 4) {
                if (type != 1 && type == 2) {
                    str = "micro_game";
                } else {
                    str = "micro_app";
                }
            } else {
                str = "sonic_game";
            }
        } else {
            str = "cloud_game";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
        eventMapBuilderNewBuilder.appendParam("entrance_form", LIZIZ(i));
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", LIZ(i));
        eventMapBuilderNewBuilder.appendParam("enter_position", location);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (StringExtKt.isNotNullOrEmpty(logExtra)) {
            try {
                JSONObject jSONObject = new JSONObject(logExtra);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.com.uti.lan3", "mps", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String logExtra2 = miniAppInfo.getLogExtra();
        if (logExtra2 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(logExtra2);
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    eventMapBuilderNewBuilder.appendParam(next2, JSONObjectProtectorUtils.getString(jSONObject2, next2));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.com.uti.lan3", "mps", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_show", mapBuilder);
    }

    public static String LJFF(LandingPageMiniAppInfo miniAppInfo, String position, int i, String logExtra, Map map, String str) throws JSONException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        SchemaInfo.Builder builder = new SchemaInfo.Builder(miniAppInfo.getSchema());
        builder.bdpLogField("entrance_form", LIZIZ(i));
        builder.bdpLogField("enter_from_merge", LIZ(i));
        builder.bdpLogField("enter_position", position);
        if (!StringsKt__StringsKt.isBlank(LIZ)) {
            builder.bdpLogField("sub_source", LIZ);
        }
        if (!StringsKt__StringsKt.isBlank(LIZIZ)) {
            try {
                JSONObject jSONObject = new JSONObject(LIZIZ);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    String strOptString = jSONObject.optString(next, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    builder.bdpLogField(next, strOptString);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.com.uti.lan3", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (StringExtKt.isNotNullOrEmpty(logExtra)) {
            try {
                JSONObject jSONObject2 = new JSONObject(logExtra);
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    Intrinsics.checkNotNull(next2);
                    String string = JSONObjectProtectorUtils.getString(jSONObject2, next2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    builder.bdpLogField(next2, string);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.com.uti.lan3", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                builder.bdpLogField((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (str != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("tab", str);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("event_extra", jSONObject3);
            builder.customField(MiPushMessage.KEY_EXTRA, jSONObject4);
        }
        String logExtra2 = miniAppInfo.getLogExtra();
        if (logExtra2 != null) {
            try {
                JSONObject jSONObject5 = new JSONObject(logExtra2);
                Iterator<String> itKeys3 = jSONObject5.keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    Intrinsics.checkNotNull(next3);
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject5, next3);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    builder.bdpLogField(next3, string2);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.min.lan1.com.uti.lan3", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return schemaInfoBuild.toSchema();
        }
        return null;
    }

    public static void LJJII(long j, int i, String path, Integer num, String str, Exception exc, int i2) {
        Intrinsics.checkNotNullParameter(path, "path");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String str2 = "";
        int iIntValue = -1;
        if (exc != null) {
            String message = exc.getMessage();
            if (message != null) {
                str2 = message;
            }
        } else {
            if (num != null) {
                iIntValue = num.intValue();
            }
            if (str == null) {
                str = "";
            }
            str2 = str;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_source", i);
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        eventMapBuilderNewBuilder.appendParam("err_no", iIntValue);
        eventMapBuilderNewBuilder.appendParam("err_msg", str2);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam(MicroConstants.Key.VERSION, i2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LJJIIZI("mp_landing_page_req_result", mapBuilder);
    }
}
