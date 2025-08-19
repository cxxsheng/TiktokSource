package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NFX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFX {
    @JvmStatic
    public static String LIZ() {
        if (C0OEE.LIZ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null && bottomTabAbility.getTabCount() - 2 == bottomTabAbility.getTabPosition("homepage_mall")) {
                return "homepage_bottom_3tab";
            }
            return "homepage_bottom_tab";
        }
        return "homepage_top_tab";
    }

    @JvmStatic
    public static void LIZJ(String previousPage, HashMap btmParams) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(btmParams, "btmParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam("page_name", "xtab_homepage");
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) btmParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_ecom_return_button_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger", "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger$Companion", "reportClickReturnButtonSuccess", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    @JvmStatic
    public static void LIZLLL(String previousPage, String type, HashMap btmParams) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(btmParams, "btmParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam("page_name", "xtab_homepage");
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) btmParams);
        eventMapBuilderNewBuilder.appendParam("type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("disappear_ecom_return_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger", "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger$Companion", "reportDisappearReturnButton", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    @JvmStatic
    public static void LJ(int i, String str, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String queryParameter = uri.getQueryParameter("enter_from_second");
        if (queryParameter == null) {
            queryParameter = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_second", queryParameter);
        String queryParameter2 = uri.getQueryParameter("delivery_type");
        if (queryParameter2 != null) {
            str2 = queryParameter2;
        }
        eventMapBuilderNewBuilder.appendParam("delivery_type", str2);
        eventMapBuilderNewBuilder.appendParam("gd_label", uri.getQueryParameter("gd_label"));
        eventMapBuilderNewBuilder.appendParam("schema", schema);
        eventMapBuilderNewBuilder.appendParam("is_force", i);
        eventMapBuilderNewBuilder.appendParam("is_native_mall", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_ecom_intro_begin", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger", "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger$Companion", "reportLandingToMallBegin", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "0");
    }

    public static void LIZIZ(String str, long j, String str2, String str3, String str4, String str5, String str6, String str7, C0NFY c0nfy, String str8, Map map, Map map2, int i) {
        Set<String> setKeySet;
        String str9;
        Set<String> setKeySet2;
        String str10;
        String str11 = str2;
        String str12 = str6;
        String previousPage = str4;
        String str13 = str3;
        Map map3 = map2;
        Map map4 = map;
        String str14 = str8;
        C0NFY c0nfy2 = c0nfy;
        String str15 = "";
        if ((i & 4) != 0) {
            str11 = "";
        }
        if ((i & 8) != 0) {
            str13 = "";
        }
        if ((i & 16) != 0) {
            previousPage = "homepage_bottom_tab";
        }
        if ((i & 32) == 0) {
            str15 = str5;
        }
        String str16 = "0";
        if ((i & 64) != 0) {
            str12 = "0";
        }
        if ((i & 128) == 0) {
            str16 = str7;
        }
        JSONObject jSONObject = null;
        if ((i & 256) != 0) {
            c0nfy2 = null;
        }
        if ((i & 512) != 0) {
            str14 = null;
        }
        if ((i & 1024) != 0) {
            map4 = null;
        }
        if ((i & 2048) != 0) {
            map3 = null;
        }
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str11);
        eventMapBuilderNewBuilder.appendParam("group_id", str13);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("enter_count", C594970NFc.LIZ - 1);
        eventMapBuilderNewBuilder.appendParam("enter_interval", C594970NFc.LIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_with_toast", str12);
        eventMapBuilderNewBuilder.appendParam("is_toast_showing", str16);
        eventMapBuilderNewBuilder.appendParam("to_tab", str15);
        if (c0nfy2 != null && (str10 = c0nfy2.LJIIIIZZ) != null) {
            eventMapBuilderNewBuilder.appendParam("video_guide_mall", str10);
        }
        if (map4 != null && (setKeySet2 = map4.keySet()) != null) {
            for (String str17 : setKeySet2) {
                eventMapBuilderNewBuilder.appendParam(str17, (String) map4.get(str17));
            }
        }
        if (c0nfy2 != null && (str9 = c0nfy2.LJIIJJI) != null) {
            if (C01ZB.LIZ) {
                JSONObject jSONObjectLJ = C1027390cjW.LJ(str9);
                if (jSONObjectLJ != null) {
                    jSONObjectLJ.put("enter_method", str11);
                    jSONObject = jSONObjectLJ;
                }
                eventMapBuilderNewBuilder.appendParam("xtab_toast_info", jSONObject);
            } else {
                eventMapBuilderNewBuilder.appendParam("xtab_toast_info", str9);
            }
        }
        if (map3 != null && (setKeySet = map3.keySet()) != null) {
            for (String str18 : setKeySet) {
                eventMapBuilderNewBuilder.appendParam(str18, map3.get(str18));
            }
        }
        if (str14 != null) {
            eventMapBuilderNewBuilder.appendParam("btm_id", str14);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_homepage_ecom", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger", "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger$Companion", "logExitEvent", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/commerce/sdk/multitabpage/MallEnterEventData;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "0");
        C594970NFc.LIZIZ = Long.valueOf(System.currentTimeMillis());
    }
}
