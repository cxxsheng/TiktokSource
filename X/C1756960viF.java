package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0viF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1756960viF {
    public static void LIZ(int i, String str, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(str, i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.uti.jso11", "safePutParam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZIZ(long j, String str, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(str, j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.uti.jso11", "safePutParam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.uti.jso11", "safePutParam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZLLL(String str, JSONObject jSONObject, boolean z) throws JSONException {
        try {
            jSONObject.put(str, z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.uti.jso11", "safePutParam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
