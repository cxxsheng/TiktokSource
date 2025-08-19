package com.bytedance.android.live.broadcast.monitor;

import X.C07RH;
import X.C07Y3;
import X.C1447190nec;
import X.C1447230neg;
import X.C1448120ng7;
import X.C1621630sBy;
import X.C1950207dh;
import X.C2359291HGy;
import X.C289910BHu;
import X.C944660aa5;
import X.InterfaceC944590aZy;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MonitorLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveBroadcastBaseMonitor {
    public static String LIZ;
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();

    @JvmStatic
    public static final void LIZJ() {
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_CREATE_ROOM_BUTTON_CLICK_DURATION;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, -1L);
    }

    @JvmStatic
    public static final void LJII(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, "start_live_fragment_show")) {
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_START_LIVE_FRAGMENT_SHOW_TIME;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, lValueOf);
            return;
        }
        if (Intrinsics.areEqual(tag, "room_create_info_end")) {
            PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_ROOM_CREATE_INFO_API_END_TIME;
            Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, lValueOf2);
            return;
        }
        PluginProperty<Long> pluginProperty3 = LivePluginProperties.LIVE_START_LIVE_FRAGMENT_SHOW_TIME;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, -1L);
        PluginProperty<Long> pluginProperty4 = LivePluginProperties.LIVE_ROOM_CREATE_INFO_API_END_TIME;
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, -1L);
    }

    @JvmStatic
    public static final void LJ(int i, String str, boolean z) {
        HashMap map = new HashMap();
        map.put("business_api_name", "anchor_click_close_room");
        BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
        int i2 = 0;
        broadcastFullLink.biz(LiveTracingMonitor.EventModule.OPEN_LIVE, broadcastFullLink.asArgs(map, 0));
        MonitorLogger monitorLogger = new MonitorLogger();
        monitorLogger.add("errorCode", Integer.valueOf(i));
        monitorLogger.add("errorDesc", str);
        if (!z) {
            i2 = 1;
        }
        monitorLogger.send("hotsoon_live_anchor_close_room", i2);
    }

    @JvmStatic
    public static final void LIZIZ(LiveMode liveMode, String tag, boolean z) {
        long jLongValue;
        String str;
        String strName;
        Object obj;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(LIZ, tag)) {
            return;
        }
        LIZ = tag;
        String str4 = "button_click";
        if (!Intrinsics.areEqual(tag, "button_click") && !Intrinsics.areEqual(tag, "continue_button_click")) {
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_CREATE_ROOM_BUTTON_CLICK_DURATION;
            Long lLIZ = pluginProperty.LIZ();
            if (lLIZ != null && lLIZ.longValue() == -1) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLIZ2 = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(lLIZ2, "getValue(...)");
            jLongValue = jCurrentTimeMillis - lLIZ2.longValue();
        } else {
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_CREATE_ROOM_IS_CONTINUE;
            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(tag, "continue_button_click"));
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf);
            PluginProperty<Long> pluginProperty3 = LivePluginProperties.LIVE_CREATE_ROOM_BUTTON_CLICK_DURATION;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, lValueOf);
            if (!Intrinsics.areEqual(tag, "button_click")) {
                str4 = "continue_button_click";
            }
            LJII(str4);
            jLongValue = 0;
        }
        Boolean boolLIZ = LivePluginProperties.LIVE_CREATE_ROOM_IS_CONTINUE.LIZ();
        String str5 = "";
        String str6 = "true";
        if (liveMode != LiveMode.VIDEO) {
            str = "";
        } else if (boolLIZ.booleanValue()) {
            str = "continue room";
        } else if (z) {
            str = "true";
        } else {
            str = "false";
        }
        if (Intrinsics.areEqual(tag, "stream_started")) {
            PluginProperty<Long> pluginProperty4 = LivePluginProperties.LIVE_BROADCAST_START_PUSH_TIME;
            if (pluginProperty4.LIZ().longValue() > 0) {
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CREATE_ROOM_DURATION, null, liveMode, null);
                c944660aa5LIZJ.LIZJ(tag);
                if (boolLIZ.booleanValue()) {
                    str3 = "true";
                } else {
                    str3 = "false";
                }
                c944660aa5LIZJ.LIZLLL(str3);
                c944660aa5LIZJ.LJ("start_live_optimization", str);
                c944660aa5LIZJ.LJII(jLongValue);
                c944660aa5LIZJ.LIZ().LIZ();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Long lLIZ3 = pluginProperty4.LIZ();
                Intrinsics.checkNotNullExpressionValue(lLIZ3, "getValue(...)");
                long jLongValue2 = jCurrentTimeMillis2 - lLIZ3.longValue();
                C944660aa5 c944660aa5LIZJ2 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_START_PUSH_STREAM_DURATION, null, liveMode, null);
                c944660aa5LIZJ2.LIZJ(tag);
                if (!boolLIZ.booleanValue()) {
                    str6 = "false";
                }
                c944660aa5LIZJ2.LIZLLL(str6);
                c944660aa5LIZJ2.LJ("start_live_optimization", str);
                c944660aa5LIZJ2.LJII(jLongValue2);
                c944660aa5LIZJ2.LIZ().LIZ();
                PluginProperty<Long> pluginProperty5 = LivePluginProperties.LIVE_CREATE_ROOM_BUTTON_CLICK_DURATION;
                pluginProperty5.getClass();
                C289910BHu.LJ(pluginProperty5, -1L);
                C289910BHu.LJ(pluginProperty4, -1L);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitor createRoomDuration tag:");
        sb.append(tag);
        sb.append(" live mode:");
        if (liveMode == null || (strName = liveMode.name()) == null) {
            strName = "null";
        }
        sb.append(strName);
        sb.append(" duration:");
        sb.append(jLongValue);
        sb.append(" continue:");
        sb.append(boolLIZ);
        ALogger.d("LiveBroadcastBaseMonitor", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("stage", tag);
        linkedHashMap.put("duration", String.valueOf(jLongValue));
        if (liveMode != null && (str2 = liveMode.sceneName) != null) {
            str5 = str2;
        }
        linkedHashMap.put("live_mode", str5);
        boolean zBooleanValue = boolLIZ.booleanValue();
        String str7 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_continue_room", obj);
        if (!z) {
            str7 = "0";
        }
        linkedHashMap.put("start_live_optimization", str7);
        C2359291HGy.LIZLLL().sendLog("livesdk_start_live_step", linkedHashMap, new Object[0]);
        if (Intrinsics.areEqual(tag, "stream_started")) {
            LIZJ();
        }
    }

    public static void LJFF(String str, int i, int i2) {
        InterfaceC944590aZy interfaceC944590aZy;
        Room roomK6;
        String string;
        String str2;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if (i != 112 && (interfaceC944590aZy = NewBroadcastMonitor.LIZIZ) != null && (roomK6 = interfaceC944590aZy.k6()) != null && (string = Long.valueOf(roomK6.getId()).toString()) != null) {
            Map<String, Integer> map = LIZIZ;
            if (!map.containsKey(string)) {
                map.put(string, Integer.valueOf(i));
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CLOSE_ROOM_REASON, null, null, null);
                c944660aa5LIZJ.LJIILIIL(0);
                c944660aa5LIZJ.LIZJ(String.valueOf(i));
                c944660aa5LIZJ.LJIIIIZZ(C1447230neg.LIZ(i), "status_msg");
                if (str != null) {
                    c944660aa5LIZJ.LJIIIIZZ(str, "err_msg");
                }
                c944660aa5LIZJ.LIZ().LIZ();
                if (C07RH.LIZ.getValue().booleanValue() && PermissionUtil.hasOverlayPermission(C1621630sBy.LJI()) && LivePluginProperties.LIVE_BROADCAST_VIDEO_WINDOW_CLICK.LIZ().booleanValue()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                C2359291HGy.LIZLLL().sendLog("livesdk_close_room_reason", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, String.valueOf(i)), TuplesKt.to("is_mini_window_on", str2)), new Object[0]);
                C1448120ng7.LJIIIZ(false, null);
                if (C07Y3.LIZ()) {
                    HashMap map2 = new HashMap();
                    map2.put("user_action_cnt", String.valueOf(C1447190nec.LIZ));
                    map2.put("keyword_cnt", String.valueOf(C1447190nec.LIZIZ));
                    map2.put("keyword_discard_cnt", String.valueOf(C1447190nec.LIZJ));
                    map2.put("user_action_check_keyword_failed_cnt", String.valueOf(C1447190nec.LIZLLL));
                    map2.put("asr_check_keyword_failed_cnt", String.valueOf(C1447190nec.LJ));
                    map2.put("asr_start_cnt", String.valueOf(C1447190nec.LJFF));
                    map2.put("asr_network_err_cnt", String.valueOf(C1447190nec.LJI));
                    map2.put("asr_service_err_cnt", String.valueOf(C1447190nec.LJII));
                    map2.put("asr_timeout1_cnt", String.valueOf(C1447190nec.LJIIIIZZ));
                    map2.put("asr_timeout2_cnt", String.valueOf(C1447190nec.LJIIIZ));
                    map2.put("asr_complete_cnt", String.valueOf(C1447190nec.LJIIJ));
                    map2.put("match_success_cnt", String.valueOf(C1447190nec.LJIIJJI));
                    map2.put("match_failed_cnt", String.valueOf(C1447190nec.LJIIL));
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_asr_stats", map2, new Object[0]);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stats: ");
                    sb.append(GsonProtectorUtils.toJson(GsonHelper.get(), map2));
                    C1950207dh.LIZJ(StringBuilderCache.release(sb));
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZ(LiveMode liveMode, String str, int i, String str2) {
        String strName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitor closeRoomMonitor live mode:");
        if (liveMode != null) {
            strName = liveMode.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(", type: ");
        sb.append(str);
        sb.append(", error_code: ");
        sb.append(i);
        sb.append(", , error_msg: ");
        sb.append(str2);
        ALogger.d("LiveBroadcastBaseMonitor", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJI(int i, String errMsg, String logId, Throwable th) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(logId, "logId");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_PREVIEW_CREATE_INFO, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LJIIIIZZ(logId, "log_id");
        c944660aa5LIZJ.LJIIIIZZ(errMsg, "err_msg");
        c944660aa5LIZJ.LJIILL(th);
        c944660aa5LIZJ.LIZ().LIZ();
        LJII("room_create_info_end");
    }

    public static void LIZLLL(String stage, long j, LiveMode liveMode, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(stage, "stage");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        if (liveMode == null || (str = liveMode.sceneName) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        if (z) {
            str2 = "single_page";
        } else {
            str2 = "take_page";
        }
        pairArr[1] = TuplesKt.to("start_live_page_mode", str2);
        pairArr[2] = TuplesKt.to("duration", String.valueOf(j));
        pairArr[3] = TuplesKt.to("stage", stage);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_perf_monitor", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }
}
