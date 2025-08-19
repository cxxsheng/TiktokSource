package com.bytedance.android.live.broadcast.monitor;

import X.C299220BhN;
import X.C936910aNa;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.livesdk.log.MonitorLogger;
import com.bytedance.android.livesdk.log.alog.TTLiveALogTag;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class BroadcastCreateRoomApiMonitor extends BaseMonitor {
    public static long LIZ;

    public static void LJIIZILJ(boolean z, Exception exc) {
        if (LIZ > 0) {
            System.currentTimeMillis();
        }
        LIZ = 0L;
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            LJIJI(apiServerException.getErrorCode(), Domain.API.value, apiServerException.getErrorMsg(), z);
            return;
        }
        LJIJI(-1, Domain.API.value, exc.toString(), z);
    }

    public enum Domain {
        API("api"),
        LIVE_SDK("livesdk"),
        AGORA("agora");

        public final String value;

        Domain(String str) {
            this.value = str;
        }
    }

    public static void LJIJ(int i, String str, boolean z) throws JSONException {
        String str2;
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIIL(jSONObject, "error_code", i);
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", str);
        if (z) {
            str2 = "audio";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "media_type", str2);
        C936910aNa.LJIIJJI("ttlive_create_room_all", 1, null, jSONObject);
        C936910aNa.LJIIIIZZ("ttlive_create_room_error", 1, jSONObject);
        C299220BhN c299220BhNLIZIZ = C299220BhN.LIZIZ();
        String str3 = TTLiveALogTag.Room.info;
        c299220BhNLIZIZ.getClass();
        C299220BhN.LIZLLL(1, str3, "ttlive_create_room", jSONObject);
    }

    public static void LJIJI(int i, String str, String str2, boolean z) throws JSONException {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorDomain", str);
            jSONObject.put("errorCode", i);
            jSONObject.put("errorDesc", str2);
            if (z) {
                str3 = "audio";
            } else {
                str3 = UGCMonitor.TYPE_VIDEO;
            }
            jSONObject.put("mediaType", str3);
            MonitorLogger monitorLogger = new MonitorLogger();
            monitorLogger.add(jSONObject);
            monitorLogger.send("hotsoon_live_start_live_failure_rate", 1);
            LJIJ(i, str2, z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mon.bro18", "fa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
