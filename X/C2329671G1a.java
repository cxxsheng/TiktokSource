package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329671G1a {
    public static JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("carrier", C444850HPs.LIZLLL(C1G1S.LIZIZ()));
            jSONObject.put("sdk_version", "2.9.0-rc.26");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.log.mon12", "createCommonParams", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static void LIZJ(int i, String str) {
        JSONObject jSONObjectLIZ = LIZ();
        try {
            jSONObjectLIZ.put("flow_reason", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.log.mon12", "monitorRequest", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZIZ(str, jSONObjectLIZ);
    }

    public static void LIZIZ(String str, JSONObject jSONObject) {
        if (C1G1S.LIZ()) {
            C1G1S.LIZ.getClass();
        }
        if (C1G1S.LJIIIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event:");
            sb.append(str);
            sb.append("; content:");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C444500HOj.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public static void LIZLLL(int i, int i2, String str, String str2, boolean z) throws JSONException {
        int i3;
        JSONObject jSONObjectLIZ = LIZ();
        try {
            jSONObjectLIZ.put("flow_reason", i);
            if (z) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObjectLIZ.put("success", i3);
            jSONObjectLIZ.put("error_code", i2);
            jSONObjectLIZ.put("error_msg", str2);
            jSONObjectLIZ.put("status", i2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.log.mon12", "monitorResponse", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZIZ(str, jSONObjectLIZ);
    }
}
