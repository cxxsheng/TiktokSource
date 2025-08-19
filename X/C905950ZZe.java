package X;

import android.os.Build;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905950ZZe {
    public static void LIZ(JSONObject jSONObject, String str, Object obj) throws JSONException {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv482", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject) {
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService == null) {
            return;
        }
        String str6 = Build.MODEL;
        LIZ(jSONObject, "device_name", str6);
        LIZ(jSONObject, "device_name", str6);
        LIZ(jSONObject, "last_cdn_play_url", str);
        LIZ(jSONObject, "url", str2);
        LIZ(jSONObject, "pull_stream_data", str3);
        LIZ(jSONObject, "default_resolution", str4);
        LIZ(jSONObject, "sdk_params", str5);
        LIZ(jSONObject, "uid", iLivePlayerHostServiceHostService.currentUserId());
        iLivePlayerHostServiceHostService.slardarLog("ttlive_audience_enter_room_stream_switch", jSONObject);
    }
}
