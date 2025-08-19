package com.bytedance.android.gamecp.common.monitor;

import X.C1681010tjk;
import com.bytedance.android.gamecp.common.setting.LiveConfigSettingKeys;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LiveTracingMonitor {

    /* loaded from: classes50.dex */
    public enum EventModule {
        common("common"),
        vs("vs"),
        NETWORK("network"),
        ROOM_APM("room_apm"),
        ENTER_ROOM("enter_room"),
        OPEN_LIVE("anchor_live"),
        PUSH_STREAM("push_stream"),
        PULL_STREAM("pull_stream"),
        INTERACT_STREAM("interact_stream"),
        BEAUTY("beauty"),
        FACE_STICKER("face_sticker"),
        EFFECT_GAME("effect_game"),
        PK("pk"),
        AUDIENCE_INTERACT("audience_interact"),
        FM_INTERACT("fm_interact"),
        MULTI_AUDIO("multi_audio"),
        BIG_PARTY("big_party"),
        MULTI_LINKER("muti_linker"),
        TEXT_MESSAGE("text_message"),
        INTERACTION_OPT("interaction_opt"),
        REAL_NAME("real_name"),
        ACTIVITY("activity"),
        KTV("ktv"),
        DIGG("digg"),
        OPEN_PLATFORM("interactive_open_platform"),
        PLAYER("palyer"),
        PREVIEW("preview"),
        GAME_LIVE("game_live"),
        LIVE_MESSAGE("live_message"),
        SETTING("setting"),
        FRIEND_ROOM_BASE("friend_room_base"),
        FRIEND_ROOM_COMMON("friend_room_common"),
        SHORT_VIDEO(UGCMonitor.TYPE_SHORT_VIDEO),
        GAME_PROMOTE("cooperation_partner"),
        GAME_PLAY_TOGETHER("game_play_together"),
        LIVE_CORE("livecore"),
        hybrid("hybrid"),
        LIVE_GIFT("live_gift"),
        ENTER_ANIM("enter_anim"),
        LIVE_PROFIT("live_profit"),
        INNER_DRAW("inner_draw"),
        PCDN("pcdn"),
        LIVE_ROOM_OBSERVER("live_room_observer"),
        STRATEGY("strategy"),
        AUDIO("audio"),
        DRESS("dress"),
        DANMAKU("danmaku"),
        COMMENT(UGCMonitor.EVENT_COMMENT),
        PIN_COMMENT("pin_comment"),
        TEXT_RENDER_ENGINE("text_render_engine"),
        FANS_CLUB("fans_club"),
        SUBSCRIBE_VIP("subscribe_vip"),
        PRIVILEGE_INFO("privilege_info"),
        PRIVILEGE_DANMAKU("privilege_danmaku"),
        RANK("rank"),
        PORTAL("portal"),
        GAME_ORDER("game_order"),
        CLOUD_GAME("cloud_game");

        public String mName;

        public String getName() {
            return this.mName;
        }

        EventModule(String str) {
            this.mName = str;
        }
    }

    /* loaded from: classes52.dex */
    public enum EventType {
        BUSSINESS_API_CALL("bussiness_api_call"),
        SERVER_API_CALL("server_api_call"),
        MESSAGE_RECEIVED("message_received"),
        SDK_INTERFACE_CALL("sdk_interface_call"),
        SDK_CALLBACK("sdk_callback");

        public String mName;

        public String getName() {
            return this.mName;
        }

        EventType(String str) {
            this.mName = str;
        }
    }

    public static void LJ(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.mon.liv90", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        String str2;
        if (HostProxy.getHostService().getHostMonitorService() == null) {
            return;
        }
        if (!str.startsWith("ttlive_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        LJ(jSONObject3, "event_source", "live_platform_client");
        JSONObject jSONObject4 = new JSONObject();
        try {
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                int length = jSONArrayNames.length();
                for (int i = 0; i < length; i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayNames, i);
                    if (string == null) {
                        str2 = "";
                    } else {
                        str2 = string;
                    }
                    Object obj = jSONObject3.get(str2);
                    if (!(obj instanceof String)) {
                        jSONObject3.put(string, String.valueOf(obj));
                    }
                }
            }
            jSONObject4.put(MiPushMessage.KEY_EXTRA, jSONObject3);
            LJ(jSONObject4, "tag", "ttlive_sdk");
            LJ(jSONObject4, "ttlive_sdk_version", HostProxy.getHostService().getLiveService().getLiveSdkVersion());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.mon.liv90", "gefin3ex", "java/lang/Exception", ProfileManager.VERSION);
        }
        IHostMonitorService hostMonitorService = HostProxy.getHostService().getHostMonitorService();
        if (hostMonitorService != null) {
            hostMonitorService.monitorEvent(str, jSONObject, jSONObject2, jSONObject4);
        }
    }

    public static void LIZJ(String str, EventModule eventModule, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        LJ(jSONObject3, "event_module", eventModule.getName());
        LJ(jSONObject3, "event_type", EventType.BUSSINESS_API_CALL.getName());
        LIZLLL(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LIZIZ(String str, EventModule eventModule, EventType eventType, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        LJ(jSONObject3, "event_module", eventModule.getName());
        LJ(jSONObject3, "event_type", eventType.getName());
        LIZLLL(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LIZ(String str, EventModule eventModule, EventType eventType, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        LJ(jSONObject3, "event_module", eventModule.getName());
        LJ(jSONObject3, "event_type", eventType.getName());
        LIZLLL(str, jSONObject, jSONObject2, jSONObject3);
        if (LiveConfigSettingKeys.LIVE_GMCP_XPLAY_GAME_ENABLE_TRACE.getValue().LIZ()) {
            C1681010tjk.LIZ("slardarmonitor", "slardarmonitor", str, null, null, null, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
