package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ikj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258780ikj {
    public static String LIZ(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONObject.optString("data"));
            jSONObject2.put("all_thread_stacks", jSONObject.optJSONObject("all_thread_stacks"));
            jSONObject2.put("anr_info", jSONObject.optString("anr_info"));
            jSONObject2.put("is_background", jSONObject.optBoolean("is_background"));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ja.anr4", "busimbo", "org/json/JSONException", ProfileManager.VERSION);
            return "";
        }
    }

    public static JSONObject LIZJ(long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_time_ms", C787890Uoi.LIZ());
            jSONObject.put("cpu_core_num", C1281850jLw.LIZLLL());
            jSONObject.put("crash_time_ms", j);
            jSONObject.put("build_time", LIZIZ(j));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.anr4", "gupp", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static long LIZIZ(long j) {
        try {
            String string = Keva.getRepo("jarvis.anr").getString("jarvis.anr.crash.build", null);
            if (string != null) {
                String[] strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit.length == 2 && strArrSplit[0].equals(String.valueOf(j))) {
                    long j2 = Long.parseLong(strArrSplit[1]);
                    if (j2 > 0) {
                        return j2;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.anr3", "gbutiofcra", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Long.parseLong(C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0"));
    }
}
