package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543580LDl {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LJFF(String logStr) {
        Intrinsics.checkNotNullParameter(logStr, "logStr");
        try {
            return (HashMap) new Gson().fromJson(logStr, new TypeToken<HashMap<String, String>>() { // from class: X.08A1
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.cro11", "str2tma", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.d("CrossDiversionMobHelper", O.C("strToMap error: ", th.getMessage()));
            return null;
        }
    }

    public static void LJ(String str, HashMap map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("jy_reward_over_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "mobRewardOverPopupClickEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LIZ(Integer num, HashMap map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("popup_type", "album_authorization");
        eventMapBuilderNewBuilder.appendParam("click_position", num);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_sys_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "mobAwemeSysPopupClickEvent", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/HashMap;)V", "0");
    }

    public static void LIZLLL(String str, HashMap map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tj_enter_from", (String) null);
        eventMapBuilderNewBuilder.appendParam("tj_search_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("tj_search_query", (String) null);
        eventMapBuilderNewBuilder.appendParam("tj_group_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("show_type", str);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tj_daoliang_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "mobBuoyShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LIZIZ(String str, String str2, HashMap map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tj_enter_from", (String) null);
        eventMapBuilderNewBuilder.appendParam("tj_search_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("tj_search_query", (String) null);
        eventMapBuilderNewBuilder.appendParam("tj_group_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("click_position", str2);
        eventMapBuilderNewBuilder.appendParam("show_type", str);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tj_daoliang_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "mobBuoyClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LIZJ(String str, String str2, String str3, String str4, String str5, String str6) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        eventMapBuilderNewBuilder.appendParam("from_app", str2);
        eventMapBuilderNewBuilder.appendParam("landing_scene", str3);
        eventMapBuilderNewBuilder.appendParam("switch_scene", str4);
        eventMapBuilderNewBuilder.appendParam("show_type", str5);
        eventMapBuilderNewBuilder.appendParam("has_close_button", str6);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cross_diversion_buoy_dismiss", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper", "mobBuoyDismissEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
