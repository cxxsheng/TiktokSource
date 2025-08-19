package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.SlimRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.settings.LiveUserGsonOpt;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930890aDs {
    public static void LJIIL(String str, String str2) {
        HashMap map = new HashMap();
        map.put("enter_from_merge", str);
        map.put("_param_live_platform", "live");
        if (!TextUtils.isEmpty(str2)) {
            map.put("gd_label", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_enter_live_merge", map, "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "livesdkEnterLiveMerge", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJIILL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
        eventMapBuilderNewBuilder.appendParam("room_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_push_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "logPushClick", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJIILLIIL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", str2);
        eventMapBuilderNewBuilder.appendParam("_param_live_platform", "live");
        eventMapBuilderNewBuilder.appendParam("event_page", "live_take_page");
        eventMapBuilderNewBuilder.appendParam("event_belong", "live_take");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "logVerifyShow", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static Map<String, String> LIZJ(Room room, Aweme aweme) {
        if (room != null) {
            try {
                if (room.isMergeVSRoom()) {
                    LiveVSLog.p.getClass();
                    Map<String, String> mapLIZ = C930870aDq.LIZIZ(room).LIZ();
                    HashMap map = (HashMap) mapLIZ;
                    map.put("vs_screen_type", "portrait");
                    if (aweme != null) {
                        map.put("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                        map.put("video_id", aweme.getAid());
                    }
                    return mapLIZ;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.l.LiveLogger", "getVSExtra", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static Map LIZLLL(Aweme aweme, User user) {
        SlimRoom slimRoom;
        if (user != null) {
            try {
                Object slimRoom2 = user.getSlimRoom();
                if (slimRoom2 != null) {
                    LiveUserGsonOpt liveUserGsonOpt = LiveUserGsonOpt.LIZ;
                }
                if (slimRoom2 instanceof SlimRoom) {
                    slimRoom = (SlimRoom) slimRoom2;
                } else {
                    slimRoom = (SlimRoom) GsonUtil.fromJson(user.roomData, SlimRoom.class);
                }
                if (slimRoom != null && slimRoom.isMergeVSRoom()) {
                    LiveVSLog.p.getClass();
                    Map<String, String> mapLIZ = C930870aDq.LIZJ(slimRoom).LIZ();
                    HashMap map = (HashMap) mapLIZ;
                    map.put("vs_screen_type", "portrait");
                    if (aweme != null) {
                        map.put("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                        map.put("video_id", aweme.getAid());
                    }
                    return mapLIZ;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.l.LiveLogger", "getVSExtra", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static void LJIILJJIL(long j, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_id", str);
        eventMapBuilderNewBuilder.appendParam("anchor_status", str2);
        if (j <= 0) {
            j = 0;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(j));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_push_click_lookup_anchor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "logPushCheckLiveState", "(Ljava/lang/String;JLjava/lang/String;)V", ProfileManager.VERSION);
    }

    public static JSONObject LIZIZ(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("position", str);
            if (TextUtils.equals(AppContextManager.INSTANCE.getAppName(), "musical_ly")) {
                if (TextUtils.equals(str, "push")) {
                    str2 = "click_push";
                } else {
                    if (!TextUtils.equals(str, "homepage_follow") || !TextUtils.equals(str2, "head")) {
                        if (!TextUtils.equals(str, "others_homepage") && !TextUtils.equals(str2, UGCMonitor.TYPE_VIDEO)) {
                            if (TextUtils.equals(str, "message")) {
                            }
                        } else {
                            str2 = "click_head";
                        }
                    }
                    str2 = "click_watch_button";
                }
                jSONObject.put("enter_method", str2);
            } else {
                jSONObject.put("style", str2);
            }
            jSONObject.put("request_id", str3);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.l.LiveLogger", "getLiveJsonObject", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static void LJFF(Context context, String str, long j, String str2) {
        LJIILIIL(context, 0, str2, j, LIZIZ("homepage_hot", UGCMonitor.TYPE_VIDEO, str));
    }

    public static void LJII(Context context, String str, long j, String str2) {
        LJIILIIL(context, 0, str2, j, LIZIZ("homepage_follow", UGCMonitor.TYPE_VIDEO, str));
    }

    public static void LJIILIIL(Context context, int i, String str, long j, JSONObject jSONObject) {
        if (i == 0) {
            MobClickHelper.onEvent(context, "impression", "live", str, j, jSONObject);
        } else {
            if (i != 1) {
                return;
            }
            MobClickHelper.onEvent(context, "enter_detail", "live_aud", str, j, jSONObject);
        }
    }

    public static void LJI(Context context, String str, String str2, long j, String str3) {
        JSONObject jSONObjectLIZIZ = LIZIZ("homepage_follow", UGCMonitor.TYPE_VIDEO, str);
        try {
            jSONObjectLIZIZ.put("page_name", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.l.LiveLogger", "liveFromFollowFeedHead", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJIILIIL(context, 0, str2, j, jSONObjectLIZIZ);
    }

    public static void LJIIIZ(long j, String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("anchor_id", str);
        map.put("room_id", String.valueOf(j));
        map.put("enter_from_merge", str2);
        map.put("scene_id", "1003");
        map.put("action_type", "click");
        map.put("video_id", str4);
        map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        map.put("previous_page", null);
        map.put("request_id", str3);
        if ("live_merge".equals(str2) || "homepage_fresh".equals(str2) || "homepage_channel".equals(str2)) {
            map.put("order", String.valueOf(-1));
        }
        map.put("enter_method", "video_head");
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
            if (mapCreateReportParams.isEmpty()) {
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
            }
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    map.put(key, value.toString());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.l.LiveLogger", "liveShow", "java/lang/Exception", ProfileManager.VERSION);
        }
        map.put("_param_live_platform", "live");
        map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", map, "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "liveShow", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4 A[LOOP:0: B:37:0x00ce->B:39:0x00d4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0122 A[LOOP:1: B:46:0x011c->B:48:0x0122, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme r12, com.ss.android.ugc.aweme.profile.model.User r13, java.lang.String r14, java.lang.String r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C930890aDs.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.model.User, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void LJIIIIZZ(int i, long j, FragmentActivity fragmentActivity, String str, String str2, boolean z) {
        String str3;
        if (z) {
            str3 = "homepage";
        } else {
            str3 = "others_homepage";
        }
        LJIILIIL(fragmentActivity, i, str2, j, LIZIZ(str3, "head", str));
    }

    public static void LJ(Context context, String str, String str2, String str3, long j, String str4) throws JSONException {
        JSONObject jSONObjectLIZIZ = LIZIZ(str, UGCMonitor.TYPE_VIDEO, str2);
        try {
            jSONObjectLIZIZ.put("video_value", str4);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.l.LiveLogger", "getLiveJsonObject", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJIILIIL(context, 1, str3, j, jSONObjectLIZIZ);
    }

    public static void LJIIJJI(int i, int i2, long j, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("anchor_id", str);
        map.put("room_id", String.valueOf(j));
        map.put("enter_from_merge", "homepage_fresh");
        map.put("scene_id", "1003");
        map.put("action_type", "click");
        map.put("video_id", null);
        map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        map.put("previous_page", null);
        map.put("request_id", str2);
        map.put("live_reason", str3);
        map.put("order", String.valueOf(i));
        map.put("enter_method", "live_cover");
        map.put("_param_live_platform", "live");
        if (i2 != -1) {
            map.put("visibility_range", String.valueOf(i2));
        }
        map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
            if (mapCreateReportParams.isEmpty()) {
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
            }
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    map.put(key, value.toString());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.l.LiveLogger", "liveShowWithReason", "java/lang/Exception", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", map, "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "liveShowWithReason", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    public static void LJIIJ(String str, long j, String str2, String str3, String str4, String str5, String str6, Map map) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", (Map<String, String>) LIZ(str, j, str2, str3, str4, str5, str6, map), "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "liveShow", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    public static Map LIZ(String str, long j, String str2, String str3, String str4, String str5, String str6, Map map) {
        String str7;
        String str8;
        HashMap map2 = new HashMap();
        map2.put("anchor_id", str);
        map2.put("room_id", String.valueOf(j));
        map2.put("enter_from_merge", str2);
        map2.put("scene_id", "1003");
        map2.put("action_type", "click");
        map2.put("video_id", str4);
        map2.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        map2.put("previous_page", str6);
        map2.put("request_id", str3);
        if ("live_merge".equals(str2) || "homepage_fresh".equals(str2) || "homepage_channel".equals(str2)) {
            map2.put("order", String.valueOf(-1));
        }
        if (str5 != null) {
            map2.put("enter_method", str5);
        }
        map2.put("_param_live_platform", "live");
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            map2.put(entry.getKey(), entry.getValue());
        }
        if (TiktokSkinHelper.isNightMode()) {
            str7 = "dark";
        } else {
            str7 = "light";
        }
        map2.put("vs_app_theme", str7);
        map2.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            str8 = ProfileManager.VERSION;
        } else {
            str8 = "0";
        }
        map2.put("is_from_pad", str8);
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
            if (mapCreateReportParams.isEmpty()) {
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
            }
            for (Map.Entry<String, Object> entry2 : mapCreateReportParams.entrySet()) {
                String key = entry2.getKey();
                Object value = entry2.getValue();
                if (key != null && value != null) {
                    map2.put(key, value.toString());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.l.LiveLogger", "configMobParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        return map2;
    }
}
