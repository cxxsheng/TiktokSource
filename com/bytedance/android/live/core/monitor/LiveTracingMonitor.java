package com.bytedance.android.live.core.monitor;

import X.C468020IGv;
import X.C936980aNh;
import X.C937400aON;
import X.InterfaceC936920aNb;
import X.InterfaceC936960aNf;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveTracingMonitor {
    public static final SettingKey<Boolean> LIZ;

    /* loaded from: classes50.dex */
    public enum EventModule {
        common("common"),
        vs("vs"),
        FORMAT("format_room"),
        FORMAT_LIVE("format_live"),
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
        INTERACTIVITY("interactivty"),
        PK("pk"),
        GIFT("gift"),
        RECHARGE("recharge"),
        VOICE_CHAT("voice_chat"),
        IMAGE_PICKER("image_picker"),
        EXCHANGE("exchange"),
        AUDIENCE_INTERACT("audience_interact"),
        FM_INTERACT("fm_interact"),
        MULTI_AUDIO("multi_audio"),
        BIG_PARTY("big_party"),
        MULTI_LINKER("muti_linker"),
        MEDIA_MULTI_LINKER("media_muti_linker"),
        SCREEN_LINKER("screen_linker"),
        TEXT_MESSAGE("text_message"),
        DYNAMIC_STRATEGY("dynamic_strategy"),
        INTERACTION_OPT("interaction_opt"),
        REAL_NAME("real_name"),
        ACTIVITY("activity"),
        KTV("ktv"),
        KTV_CHORUS("ktv_chorus"),
        SOLO_KTV("solo_ktv"),
        HAMLET_AVATAR("hamlet_avatar"),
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
        PAY_GRADE("pay_grade"),
        GIFT_PANEL_TOUCH("gift_panel_touch"),
        PRIVILEGE_DANMAKU("privilege_danmaku"),
        AUDIENCE("audience"),
        MSG_WINDOW_CARD("msg_window_card"),
        COMMON_CARD("common_card"),
        GAME_ORDER("game_order"),
        PREDICTOR_PLAYING("predictor_playing"),
        ROOM_BATTLE("room_battle"),
        TEAM_FIGHT("team_fight"),
        GUEST_BATTLE("guest_battle"),
        ADVENTURE("adventure"),
        DANMU_GAME("danmu_game"),
        INTERACT_XPLAY("interact_xplay"),
        MULTI_LINK_DYNAMIC("multi_link_dynamic"),
        MULTI_LINK_GIFT("multi_link_gift"),
        FEED("feed"),
        FEED_TAB("feed_tab"),
        SWITCH_RESOLUTION("switch_resolution"),
        WRDS("wrds"),
        CHAT_CHANNEL("chat_channel"),
        MULTI_TAB("multi_tab"),
        ANCHOR_ASR("anchor_asr"),
        AI_CLONE("ai_clone"),
        PERSONALIZED_CHANNEL("personalized_channel"),
        INPUT_PANEL("input_panel"),
        IMAGE_RECOGNITION("image_recognition"),
        CLOUD_GAME("cloud_game"),
        XPLAY("xplay"),
        MATCH_TRAY("match_tray"),
        PAID_LINK_MIC("paid_linkmic"),
        CLEAR_SCREEN("clear_screen"),
        OPEN_ASSET("open_asset"),
        INTERACTIVITY_DEGRADE("interactivity_degrade"),
        USER_ENTER("user_enter"),
        SHORT_TOUCH("short_touch"),
        INTERACTION("interaction"),
        BANNER("banner"),
        BACKEND("backend");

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

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new SettingKey<>("live_sdk_enable_dolphin_platform_test_key", "dolphin平台精准熔断演练", bool, bool);
    }

    public static void LIZ() {
        try {
            if (LIZ.getValue().booleanValue()) {
                Ensure.ensureNotReachHereWithLogType("LOG_TYPE_PUBLISH_FUSED_TEST", new RuntimeException("PUBLISH_FUSED_TEST_EXCEPTION"), "PUBLISH_FUSED_TEST_EXCEPTION");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.mon.liv90", "ensnot1rea5hertes", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("ensureNotReachHereTest", "error occur!");
        }
    }

    public static void LJIIJ(JSONObject jSONObject, String str, long j) throws JSONException {
        try {
            jSONObject.put(str, j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv90", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJIIJJI(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv90", "safpu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(String str, EventModule eventModule, EventType eventType, JSONObject jSONObject) throws JSONException {
        LIZLLL(str, eventModule, eventType, null, null, jSONObject);
    }

    public static void LJII(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (C937400aON.LIZ(InterfaceC936960aNf.class) == null || LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        if (!str.startsWith("ttlive_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        LJIIJJI(jSONObject3, "tag", "ttlive_sdk");
        LJIIJJI(jSONObject3, "ttlive_sdk_version", String.valueOf(C468020IGv.LIZ));
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
        if (interfaceC936920aNbLJIIIZ != null) {
            interfaceC936920aNbLJIIIZ.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void LJI(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        String str2;
        if (C937400aON.LIZ(InterfaceC936960aNf.class) == null) {
            return;
        }
        if (!str.startsWith("ttlive_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        LJIIJJI(jSONObject3, "event_source", "live_platform_client");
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
            LJIIJJI(jSONObject4, "tag", "ttlive_sdk");
            LJIIJJI(jSONObject4, "ttlive_sdk_version", String.valueOf(C468020IGv.LIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv90", "gefin3ex", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
        if (interfaceC936920aNbLJIIIZ != null) {
            interfaceC936920aNbLJIIIZ.monitorEvent(str, jSONObject, jSONObject2, jSONObject4);
        }
    }

    public static void LJ(String str, EventModule eventModule, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        LJIIJJI(jSONObject3, "event_module", eventModule.getName());
        LJIIJJI(jSONObject3, "event_type", EventType.BUSSINESS_API_CALL.getName());
        LJI(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LJIIIIZZ(String str, EventModule eventModule, int i, long j, JSONObject jSONObject) throws JSONException {
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        LJIIJ(jSONObject2, "status_code", i);
        if (j > 0) {
            LJIIJ(jSONObject3, "latency", j);
        }
        LIZLLL(str, eventModule, EventType.BUSSINESS_API_CALL, jSONObject2, jSONObject3, jSONObject);
    }

    public static void LJFF(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str3) throws JSONException {
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        LJIIJJI(jSONObject3, "event_module", str2);
        LJIIJJI(jSONObject3, "event_type", str3);
        LJI(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LIZLLL(String str, EventModule eventModule, EventType eventType, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        LJIIJJI(jSONObject3, "event_module", eventModule.getName());
        LJIIJJI(jSONObject3, "event_type", eventType.getName());
        LJI(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LJIIIZ(String str, EventModule eventModule, long j, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        if (j > 0) {
            LJIIJ(jSONObject2, "latency", j);
        }
        LJIIJJI(jSONObject3, "event_module", eventModule.getName());
        LJIIJJI(jSONObject3, "event_type", EventType.BUSSINESS_API_CALL.getName());
        LJI(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LIZIZ(String str, EventModule eventModule, EventType eventType, int i, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        JSONObject jSONObject4 = jSONObject3;
        if (LiveEventMonitorUtils.LIZ(str)) {
            return;
        }
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        LJIIJJI(jSONObject4, "status_code", String.valueOf(i));
        LJIIJJI(jSONObject4, "status_msg", String.valueOf(str2));
        LIZLLL(str, eventModule, eventType, jSONObject, jSONObject2, jSONObject4);
    }
}
