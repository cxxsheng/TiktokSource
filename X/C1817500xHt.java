package X;

import X.C1817500xHt;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xr.ab.XrFixEnterFromAndMethodExp;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrApiUtilsKt;
import com.bytedance.android.xr.xrsdk_api.business.XRSceneEnv$XRScene;
import com.bytedance.android.xrsdk.api.host.applog.IXQAppLogApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817500xHt {
    public static final String LIZ;
    public static final String[] LIZIZ;

    static {
        String simpleName = new C1817500xHt().getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        LIZ = simpleName;
        LIZIZ = new String[]{"livesdk_co_play_take", "livesdk_co_play_link_success", "livesdk_co_play_over", "livesdk_co_play_enter", "sf_task_result_toast", "video_call_start", "video_call_end", "video_call_click_effect"};
    }

    public static void LJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("function_type", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplclret1fuscre", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJIIZI("livesdk_return_full_screen", jSONObject);
    }

    public static void LJJI(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("page_translucent", z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalflwiactra10", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJIIZI("video_call_float_window_activity_translucent", jSONObject);
    }

    public static void LJIILJJIL(String toUid) throws JSONException {
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "co_play");
        jSONObject.put("enter_method", "co_play_token_click");
        jSONObject.put("to_user_id", toUid);
        LJJIIZI("follow", jSONObject);
    }

    public static void LJJIFFI(boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        try {
            jSONObject.put("is_granted", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalflwicon13", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJIIZI("video_call_float_window_confirm", jSONObject);
    }

    public static String LIZ(XrRoomInfo xrRoomInfo) {
        String enterFrom;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        ServerRoom serverRoom2;
        C1816900xGv roomMetaData2;
        XrEvnModel xrEvnModel;
        String strLJIILLIIL = null;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            enterFrom = xrEvnModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (!TextUtils.equals(enterFrom, "co_play_back_push")) {
            XrFeedShareSceneManager.a.getClass();
            if (!XrFeedShareSceneManager.j) {
                XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null && (roomMetaData2 = serverRoom2.getRoomMetaData()) != null && roomMetaData2.LJIIZILJ()) {
                    return "co_play_watch";
                }
                if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null) {
                    strLJIILLIIL = roomMetaData.LJIILLIIL();
                }
                if (Intrinsics.areEqual(strLJIILLIIL, "2")) {
                    return "co_play_game";
                }
                return C1814390xCs.LIZ(xrRoomInfo);
            }
            return "co_play_watch";
        }
        return "co_play_watch";
    }

    public static void LJJIII(XrRoomInfo xrRoomInfo) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        if (xrRoomInfo != null && Intrinsics.areEqual(xrRoomInfo.LJIILJJIL, Boolean.FALSE)) {
            RoomRole roomRole = null;
            if (xrRoomInfo != null) {
                try {
                    roomRole = xrRoomInfo.LIZ;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalsefbute", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            String str = "0";
            if (roomRole != RoomRole.CALLER) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("is_host", obj);
            if (xrRoomInfo != null && xrRoomInfo.LJIIZILJ() != null) {
                jSONObject.put("room_id", xrRoomInfo.LJIIZILJ());
            }
            jSONObject.put("media_type", C1816950xH0.LIZLLL(xrRoomInfo));
            jSONObject.put("chat_type", C1816950xH0.LIZ(xrRoomInfo));
            if (xrRoomInfo != null && xrRoomInfo.LJJIIZI()) {
                str = ProfileManager.VERSION;
            }
            jSONObject.put("is_answer", str);
            LJJIIZI("video_call_show_effect_button", jSONObject);
            xrRoomInfo.LJIILJJIL = Boolean.TRUE;
        }
    }

    public static void LIZLLL(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplclpltog1e", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("event_page", "co_play_mini");
        jSONObject.put("click_type", str2);
        LJJIIZI("livesdk_click_video_play_toggle", jSONObject);
    }

    public static void LJIJI(String sceneType, String chatType) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        try {
            jSONObject.put("scene_type", sceneType);
            jSONObject.put("chat_type", chatType);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lviautdec17e", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJIIZI("video_call_auto_decline", jSONObject);
    }

    public static String LIZIZ(String str, XRSceneEnv$XRScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str.length() != 0 && Intrinsics.areEqual(str, "app_top_banner")) {
            switch (C1818220xJ3.LIZ[scene.ordinal()]) {
                case 1:
                    return "feed";
                case 2:
                    return "video_detail_page";
                case 3:
                    return "live_host";
                case 4:
                case 5:
                    return "live_watching";
                case 6:
                    return "xs";
                default:
                    return "others";
            }
        }
        return null;
    }

    public static void LJIILIIL(XrRoomInfo xrRoomInfo, String event) throws JSONException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (xrRoomInfo == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", xrRoomInfo.LJIIZILJ());
        if (xrRoomInfo.LJJIII()) {
            str = "co_play_game";
        } else if (xrRoomInfo.LJJIIJ()) {
            str = "co_play_watch";
        } else if (xrRoomInfo.LJJIJL()) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "audio";
        }
        jSONObject.put("media_type", str);
        String lowerCase = xrRoomInfo.LIZ.name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jSONObject.put("role", lowerCase);
        if (xrRoomInfo.LJJIIZI()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        jSONObject.put("is_answer", str2);
        jSONObject.put("chat_type", C1816950xH0.LIZ(xrRoomInfo));
        jSONObject.put("conversation_id", C1816950xH0.LIZIZ(xrRoomInfo));
        jSONObject.put("to_user_id", C1816950xH0.LJFF(xrRoomInfo));
        LJJIIZI(event, jSONObject);
    }

    public static void LJJIIZI(String str, JSONObject jSONObject) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event = ");
        sb.append(str);
        sb.append(", params = ");
        sb.append(jSONObject);
        xrRtcLogger.LJI(str2, StringBuilderCache.release(sb));
        if (jSONObject != null && ArraysKt___ArraysKt.contains(LIZIZ, str)) {
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJIIJZLJL()) {
                jSONObject.put("params_for_special", "flower");
                jSONObject.put("params_for_activity", "ug_activity");
            }
        }
        IXQAppLogApi iXQAppLogApiLIZ = XrApiUtilsKt.LIZ();
        if (iXQAppLogApiLIZ != null) {
            iXQAppLogApiLIZ.onEventV3(str, jSONObject);
        }
    }

    public static void LJIIIZ(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcopllivsha4swe", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("click_type", str2);
        if (str3 != null) {
            jSONObject.put("content_type", str3);
        }
        LJJIIZI("livesdk_co_play_landscape_click", jSONObject);
    }

    public static void LJIIL(String str, String isHost, String actionType) throws JSONException {
        Intrinsics.checkNotNullParameter(isHost, "isHost");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("room_id", str);
        jSONObject.put("is_host", isHost);
        jSONObject.put("action_type", actionType);
        LJJIIZI("livesdk_co_play_create_group_entrance", jSONObject);
    }

    public static void LJIILLIIL(Integer num, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "linv3bubende", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("play_type", str2);
        if (num != null) {
            jSONObject.put("show_cnt", num.intValue());
        }
        LJJIIZI("co_play_invite_bubble_end", jSONObject);
    }

    public static void LJJ(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_answer", str2);
            jSONObject.put("is_host", str);
            if (str3 != null) {
                jSONObject.put("room_id", str3);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalenseae", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJIIZI("video_call_effect_enter_seach", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032 A[PHI: r8
      0x0032: PHI (r8v5 java.lang.String) = (r8v1 java.lang.String), (r8v6 java.lang.String) binds: [B:91:0x0120, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035 A[PHI: r8 r11
      0x0035: PHI (r8v2 java.lang.String) = (r8v5 java.lang.String), (r8v6 java.lang.String) binds: [B:17:0x0033, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r11v0 java.lang.String) = (r11v3 java.lang.String), (r11v4 java.lang.String) binds: [B:17:0x0033, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080 A[PHI: r12 r17 r20
      0x0080: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v7 java.lang.String), (r12v7 java.lang.String) binds: [B:79:0x00fa, B:41:0x0078, B:43:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r17v2 int) = (r17v1 int), (r17v6 int), (r17v6 int) binds: [B:79:0x00fa, B:41:0x0078, B:43:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r20v2 java.lang.Long) = (r20v1 java.lang.Long), (r20v6 java.lang.Long), (r20v6 java.lang.Long) binds: [B:79:0x00fa, B:41:0x0078, B:43:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083 A[PHI: r9 r12 r17 r20
      0x0083: PHI (r9v3 java.lang.String) = (r9v0 java.lang.String), (r9v4 java.lang.String) binds: [B:45:0x0081, B:43:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r12v6 java.lang.String) = (r12v3 java.lang.String), (r12v7 java.lang.String) binds: [B:45:0x0081, B:43:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r17v5 int) = (r17v2 int), (r17v6 int) binds: [B:45:0x0081, B:43:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r20v5 java.lang.Long) = (r20v2 java.lang.Long), (r20v6 java.lang.Long) binds: [B:45:0x0081, B:43:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3 A[PHI: r9 r12 r17 r20
      0x00e3: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String), (r9v3 java.lang.String), (r9v3 java.lang.String) binds: [B:45:0x0081, B:51:0x008f, B:53:0x0095, B:55:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v6 java.lang.String), (r12v6 java.lang.String), (r12v6 java.lang.String) binds: [B:45:0x0081, B:51:0x008f, B:53:0x0095, B:55:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r17v3 int) = (r17v2 int), (r17v5 int), (r17v5 int), (r17v5 int) binds: [B:45:0x0081, B:51:0x008f, B:53:0x0095, B:55:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r20v3 java.lang.Long) = (r20v2 java.lang.Long), (r20v5 java.lang.Long), (r20v5 java.lang.Long), (r20v5 java.lang.Long) binds: [B:45:0x0081, B:51:0x008f, B:53:0x0095, B:55:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f2 A[PHI: r12
      0x00f2: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v9 java.lang.String), (r12v9 java.lang.String) binds: [B:73:0x00ee, B:31:0x005e, B:33:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8 A[PHI: r12 r17
      0x00f8: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v8 java.lang.String), (r12v8 java.lang.String) binds: [B:76:0x00f4, B:36:0x006a, B:38:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x00f8: PHI (r17v1 int) = (r17v0 int), (r17v7 int), (r17v7 int) binds: [B:76:0x00f4, B:36:0x006a, B:38:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fe A[PHI: r8 r11
      0x00fe: PHI (r8v4 java.lang.String) = (r8v2 java.lang.String), (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:19:0x0037, B:21:0x003d, B:17:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:19:0x0037, B:21:0x003d, B:17:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJ(com.bytedance.android.xr.group.room.XrRoomInfo r20, final java.lang.String r21, final java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817500xHt.LJIJJ(com.bytedance.android.xr.group.room.XrRoomInfo, java.lang.String, java.lang.String):void");
    }

    public static void LJIIZILJ(String roomId, String userRole, String mediaType, String imUid) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(userRole, "userRole");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(imUid, "imUid");
        jSONObject.put("room_id", roomId);
        jSONObject.put("rtc_user_role", userRole);
        jSONObject.put("to_im_uid", imUid);
        jSONObject.put("rtc_media_type", mediaType);
        LJJIIZI("video_call_network_bad_toast_show", jSONObject);
    }

    public static void LJJIIJZLJL(String str, String str2, String str3, Long l) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("before_layout", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalstysta9", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (l != null) {
            jSONObject.put("stay_time", l.longValue());
        }
        if (str3 != null) {
            jSONObject.put("room_id", str3);
        }
        jSONObject.put("default_layout", str2);
        LJJIIZI("video_call_stay_main_screen", jSONObject);
    }

    public static void LJJIIZ(String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("before_layout", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalswmaiscr", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            jSONObject.put("after_layout", str2);
        }
        if (str4 != null) {
            jSONObject.put("room_id", str4);
        }
        jSONObject.put("default_layout", str3);
        LJJIIZI("video_call_switch_main_screen", jSONObject);
    }

    public static void LJI(String str, String str2, String str3, int i) throws JSONException {
        String str4;
        String str5;
        JSONObject params = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str4 = null;
        } else {
            str4 = "co_play_watch";
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        } else {
            str5 = "call";
        }
        if ((i & 32) != 0) {
            params = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            try {
                params.put("enter_from", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcopliccle", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str4 != null) {
            params.put("function_type", str4);
        }
        if (str2 != null) {
            params.put("event_page", str2);
        }
        if (str3 != null) {
            params.put("is_host", str3);
        }
        if (str5 != null) {
            params.put("privacy_status", str5);
        }
        LJJIIZI("livesdk_co_play_icon_click", params);
    }

    public static void LIZJ(long j, long j2, String source, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            jSONObject.put("source", source);
            jSONObject.put("room_id", j);
            jSONObject.put("sequence_id", j2);
            jSONObject.put("is_push_showing", z);
            jSONObject.put("need_dismiss", z2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcal11pusdiswhpulbac", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJIIZI("calling_push_dismiss_when_pull_back", jSONObject);
    }

    public static void LJIJ(String from, String type, boolean z, boolean z2, Integer num) throws JSONException {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", from);
            jSONObject.put("to_surface", z);
            jSONObject.put("type", type);
            jSONObject.put("immediately", z2);
            jSONObject.put("success", num);
            LJJIIZI("event_surface_switch", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "logSurfaceSwitch", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJFF(String str, String str2, String str3, String str4, int i) throws JSONException {
        JSONObject params = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            params = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            try {
                params.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplenflwie", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            params.put("member_cnt", str2);
        }
        if (str3 != null) {
            params.put("event_type", str3);
        }
        if (str4 != null) {
            params.put("function_type", str4);
        }
        LJJIIZI("livesdk_enter_co_play_mini", params);
    }

    public static void LJIL(String tabName, String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        try {
            if (Intrinsics.areEqual(tabName, "Search")) {
                tabName = "搜索";
            }
            jSONObject.put("tab_name", tabName);
            jSONObject.put("is_answer", str2);
            jSONObject.put("is_host", str);
            jSONObject.put("chat_type", str3);
            if (str4 != null) {
                jSONObject.put("room_id", str4);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalcleftabe", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJIIZI("video_call_enter_effect_tab", jSONObject);
    }

    public static void LJIIIIZZ(String str, String str2, String str3, String str4, Long l, String str5, String str6) {
        JSONObject jSONObject = new JSONObject();
        if (str4 != null) {
            try {
                jSONObject.put("room_id", str4);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcopllivitplende", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("enter_from_merge", "co_play");
        if (str != null) {
            jSONObject.put("enter_method", str);
        }
        if (str2 != null) {
            jSONObject.put("anchor_id", str2);
        }
        if (str3 != null) {
            jSONObject.put("live_room_id", str3);
        }
        if (l != null) {
            jSONObject.put("duration", l.longValue());
        }
        jSONObject.put("is_answer", str5);
        jSONObject.put("is_host", str6);
        LJJIIZI("livesdk_co_play_live_duration", jSONObject);
    }

    public static void LJIIJ(String str, String str2, String str3, String str4, String str5, String str6, String str7) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("anchor_id", str);
            if (str2 != null) {
                jSONObject.put("room_id", str2);
            }
            jSONObject.put("privacy_status", "call");
            if (str3 != null) {
                jSONObject.put("enter_from", str3);
            }
            jSONObject.put("co_play_user_type", str4);
            jSONObject.put("user_type", str5);
            jSONObject.put("enter_from_merge", str6);
            jSONObject.put("function_type", str7);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplmorseticcle", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJIIZI("livesdk_co_play_more_setting_icon_click", jSONObject);
    }

    public static void LJJII(String str, String str2, String roomId, String str3, String str4, String str5, Integer num, Integer num2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (str != null) {
            try {
                jSONObject.put("is_answer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalonl1stae", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            jSONObject.put("conversation_id", str2);
        }
        jSONObject.put("room_id", roomId);
        if (str3 != null) {
            jSONObject.put("chat_type", str3);
        }
        if (str4 != null) {
            jSONObject.put("media_type", str4);
        }
        if (str5 != null) {
            jSONObject.put("to_user_id", str5);
        }
        if (num != null) {
            jSONObject.put("start_status", num.intValue());
        }
        if (num2 != null) {
            jSONObject.put("end_status", num2.intValue());
        }
        XrApiUtilsKt.LIZ().onEventV3("video_call_online_status", jSONObject);
    }

    public static void LJIILL(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) throws JSONException {
        JSONObject params = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            str4 = XrRtcMonitorHelper.LIZJ();
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            str7 = null;
        }
        if ((i & 128) != 0) {
            params = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            try {
                params.put("action_type", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "linnpuse", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            params.put("enter_from", str2);
        }
        if (str3 != null) {
            params.put("im_push_type", str3);
            params.put("type_tag", str3);
        }
        params.put("chat_type", str7);
        params.put("conversation_id", str5);
        params.put("to_user_id", str6);
        if (str4 != null) {
            params.put("event_page", str4);
        }
        params.put("group_tag", "immessage");
        LJJIIZI("inner_push", params);
    }

    public static void LJIJJLI(String effectId, String effectTab, String str, String str2, String str3, String str4, String str5, String str6, int i) throws JSONException {
        String str7;
        JSONObject params = null;
        if ((i & 1) != 0) {
            str7 = null;
        } else {
            str7 = "calling_page";
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & 128) != 0) {
            str5 = null;
        }
        if ((i & 256) != 0) {
            str6 = null;
        }
        if ((i & 512) != 0) {
            params = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectTab, "effectTab");
        Intrinsics.checkNotNullParameter(params, "params");
        if (str7 != null) {
            try {
                params.put("enter_from", str7);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lvicalclefe", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (Intrinsics.areEqual(effectTab, "Search")) {
            effectTab = "搜索";
        }
        params.put("tab_name", effectTab);
        params.put("effect_id", effectId);
        params.put("is_answer", str2);
        params.put("is_host", str3);
        params.put("screen_layout", str4);
        if (str != null) {
            params.put("room_id", str);
        }
        if (str5 != null) {
            params.put("chat_type", str5);
        }
        if (str6 != null) {
            params.put("to_who", str6);
        }
        LJJIIZI("video_call_click_effect", params);
    }

    public static void LJII(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) throws JSONException {
        String str10;
        String str11;
        String str12;
        String str13;
        JSONObject params = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str10 = null;
        } else {
            str10 = "call";
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        if ((i & 64) != 0) {
            str11 = null;
        } else {
            str11 = "co_play_watch";
        }
        if ((i & 128) != 0) {
            str6 = null;
        }
        if ((i & 256) != 0) {
            str12 = null;
        } else {
            str12 = "chat_merge";
        }
        if ((i & 512) != 0) {
            str13 = null;
        } else {
            str13 = "message";
        }
        if ((i & 2048) != 0) {
            str7 = null;
        }
        if ((i & 4096) != 0) {
            str8 = null;
        }
        if ((i & 8192) != 0) {
            str9 = null;
        }
        if ((i & 16384) != 0) {
            params = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            try {
                params.put("enter_from", str);
                params.put("enter_method", str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplinv3", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str7 != null) {
            params.put("from_event_page", str7);
        }
        if (str3 != null) {
            params.put("anchor_id", str3);
        }
        if (str4 != null) {
            params.put("room_id", str4);
        }
        if (str10 != null) {
            params.put("privacy_status", str10);
        }
        if (str5 != null) {
            params.put("event_page", str5);
        }
        if (str11 != null) {
            params.put("function_type", str11);
        }
        if (str6 != null) {
            params.put("user_type", str6);
        }
        if (str12 != null) {
            params.put("platform", str12);
        }
        if (str13 != null) {
            params.put("invite_type", str13);
        }
        if (str8 != null) {
            params.put("is_host", str8);
        }
        if (str9 != null) {
            params.put("chat_type", str9);
        }
        LJJIIZI("livesdk_co_play_invite", params);
    }

    public static void LJIIJJI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
        JSONObject params = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            str7 = null;
        }
        if ((i & 128) != 0) {
            str8 = null;
        }
        if ((i & 256) != 0) {
            str9 = null;
        }
        if ((i & 512) != 0) {
            params = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            try {
                params.put("anchor_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplshviicclice", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            params.put("room_id", str2);
        }
        if (str3 != null) {
            params.put("user_type", str3);
        }
        if (str4 != null) {
            params.put("privacy_status", str4);
        }
        if (str5 != null) {
            params.put("enter_from_merge", str5);
        }
        if (str6 != null) {
            params.put("enter_method", str6);
        }
        if (str7 != null) {
            params.put("action_type", str7);
        }
        if (str8 != null) {
            params.put("function_type", str8);
        }
        if (str9 != null) {
            params.put("is_hot_activity", str9);
        }
        LJJIIZI("livesdk_co_play_share_video_icon_click", params);
    }

    public static void LJJIIJ(XrRoomInfo xrRoomInfo, final String bizType, String str, final String str2, final String clickFrom, final String roomId, final List list, String str3, String str4, String str5, Integer num, int i) {
        final JSONObject params;
        XrEvnModel xrEvnModel;
        final Integer num2 = num;
        final String str6 = str5;
        final String str7 = str3;
        final String str8 = str4;
        final String enterFrom = str;
        if ((i & 4) != 0) {
            enterFrom = "chat";
        }
        final XrMobParams mobParams = null;
        if ((i & 128) != 0) {
            str7 = null;
        }
        final String str9 = null;
        if ((i & 512) != 0) {
            str8 = null;
        }
        if ((i & 2048) != 0) {
            str6 = null;
        }
        if ((i & 4096) != 0) {
            num2 = null;
        }
        if ((i & 8192) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (((Boolean) XrFixEnterFromAndMethodExp.LIZ.getValue()).booleanValue() && xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            mobParams = xrEvnModel.getMobParams();
        }
        ThreadExtensionKt.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.xr.business.event.XrRtcEventHelper$logVideoCallStartEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                IExternalContactService contactService;
                IMUser user;
                String string;
                IExternalContactService contactService2;
                IMUser user2;
                try {
                    params.put("biz_type", bizType);
                    params.put("enter_from", enterFrom);
                    params.put("conversation_id", str2);
                    params.put("click_from", clickFrom);
                    params.put("room_id", roomId);
                    String str10 = str7;
                    if (str10 != null) {
                        params.put("event_page", str10);
                    }
                    String str11 = str9;
                    if (str11 != null) {
                        params.put("text", str11);
                    }
                    String str12 = str8;
                    if (str12 != null) {
                        params.put("chat_type", str12);
                    }
                    String str13 = str9;
                    if (str13 != null) {
                        params.put("friend_online_type", str13);
                    }
                    String str14 = str6;
                    if (str14 != null) {
                        params.put("media_type", str14);
                    }
                    Integer num3 = num2;
                    if (num3 != null) {
                        params.put("invite_user_num", num3.intValue());
                    }
                    if (list != null) {
                        String string2 = null;
                        if (!Intrinsics.areEqual(str8, "personal")) {
                            JSONObject jSONObject = params;
                            List<Long> list2 = list;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
                            }
                            jSONObject.put("to_user_id", arrayList);
                            JSONObject jSONObject2 = params;
                            List<Long> list3 = list;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                            Iterator<T> it2 = list3.iterator();
                            while (it2.hasNext()) {
                                long jLongValue = ((Number) it2.next()).longValue();
                                IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                                if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactService2 = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null && (user2 = contactService2.getUser(String.valueOf(jLongValue), "", "XrRtcEventHelper", true)) != null) {
                                    string = Integer.valueOf(user2.getFollowStatus()).toString();
                                } else {
                                    string = null;
                                }
                                arrayList2.add(string);
                            }
                            jSONObject2.put("relation_tag", arrayList2);
                        } else {
                            Long l = (Long) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                            if (l != null) {
                                JSONObject jSONObject3 = params;
                                long jLongValue2 = l.longValue();
                                jSONObject3.put("to_user_id", String.valueOf(jLongValue2));
                                IIMService iIMServiceCreateIIMServicebyMonsterPlugin2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                                if (iIMServiceCreateIIMServicebyMonsterPlugin2 != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin2.getContactService()) != null && (user = contactService.getUser(String.valueOf(jLongValue2), "", "XrRtcEventHelper", true)) != null) {
                                    string2 = Integer.valueOf(user.getFollowStatus()).toString();
                                }
                                jSONObject3.put("relation_tag", string2);
                            }
                        }
                    }
                    XrMobParams xrMobParams = mobParams;
                    if (xrMobParams != null) {
                        JSONObject jSONObject4 = params;
                        jSONObject4.put("enter_from", xrMobParams.getEnterFrom());
                        jSONObject4.put("enter_method", xrMobParams.getEnterMethod());
                        String hangupCode = xrMobParams.getHangupCode();
                        if (hangupCode != null) {
                            jSONObject4.put("hangup_code", hangupCode);
                        }
                        String previousPageEnterMethod = xrMobParams.getPreviousPageEnterMethod();
                        if (previousPageEnterMethod != null) {
                            jSONObject4.put("previous_page_enter_method", previousPageEnterMethod);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.XrRtcEventHelper$logVideoCallStartEvent$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                }
                String str15 = C1817500xHt.LIZ;
                C1817500xHt.LJJIIZI("video_call_start", params);
                return Unit.INSTANCE;
            }
        });
    }
}
