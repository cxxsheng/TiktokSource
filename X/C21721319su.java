package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.UriType;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21721319su {
    public static long LIZ;

    public static JSONObject LIZIZ(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter("zlink_data");
            if (TextUtils.isEmpty(queryParameter)) {
                String queryParameter2 = uri.getQueryParameter("scheme");
                if (TextUtils.isEmpty(queryParameter2)) {
                    return null;
                }
                queryParameter = Uri.parse(queryParameter2).getQueryParameter("zlink_data");
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            return new JSONObject(queryParameter);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.EventUtil", "parseExtraParam", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static boolean LIZ(String str, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent event=");
        sb.append(str);
        sb.append(",jsonObject=");
        sb.append(jSONObject);
        C462740HyX.LIZ("EventUtil", StringBuilderCache.release(sb));
        if (C21721219st.LIZ() != null) {
            C21721219st.LIZ().onEvent(str, jSONObject);
            return true;
        }
        return false;
    }

    public static void LIZJ(UriType uriType, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("act_uri", str);
            jSONObject.put("act_uri_type", uriType.toString());
            jSONObject.put("act_time", String.valueOf(System.currentTimeMillis() / 1000));
            jSONObject.put("growth_deepevent", ProfileManager.VERSION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.EventUtil", "getSchemeParams", "java/lang/Throwable", ProfileManager.VERSION);
            C462740HyX.LIZLLL(6, "EventUtil", "EventData getSchemeParams error", th);
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObjectLIZIZ = LIZIZ(Uri.parse(str));
                if (jSONObjectLIZIZ != null) {
                    Iterator<String> itKeys = jSONObjectLIZIZ.keys();
                    while (itKeys.hasNext()) {
                        try {
                            String next = itKeys.next();
                            jSONObject.put(next, jSONObjectLIZIZ.opt(next));
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.dee.ut.EventUtil", "sendActivationEvent", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.EventUtil", "parseExtraParam", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LIZ("zlink_activation_events", jSONObject);
    }

    public static void LJ(int i, long j, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time_consume", System.currentTimeMillis() - j).put("result", i).put("message", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.EventUtil", "sendFingerPrintEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZ("zlink_fingerprint", jSONObject);
    }

    public static void LJI(int i, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i).put("request_url", str).put("request_method", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.EventUtil", "sendParseAppLinkEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZ("zlink_parse_applink", jSONObject);
    }

    public static void LIZLLL(int i, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i);
            jSONObject.put("message", str);
            jSONObject.put("zlink", str2);
            jSONObject.put("scheme", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.EventUtil", "sendCBTokenGenerateEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZ("zlink_token_generate", jSONObject);
    }

    public static void LJFF(int i, int i2, long j, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_url", str).put("response_code", i).put("time_consume", j).put("timeout", i2).put("request_method", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.EventUtil", "sendNetworkTimeConsumingEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZ("zlink_network_time_consuming", jSONObject);
    }
}
