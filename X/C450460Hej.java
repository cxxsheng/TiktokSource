package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450460Hej {
    public int LIZ;
    public long LIZIZ;
    public long LIZJ;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("badge_show_times", this.LIZ);
            jSONObject.put("last_badge_show_time", this.LIZIZ);
            jSONObject.put("last_last_badge_show_time", this.LIZJ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pul.mo.RedBadgeTimeParam", "tstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C450460Hej(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.LIZ = jSONObject.optInt("badge_show_times", 0);
            this.LIZIZ = jSONObject.optLong("last_badge_show_time", 0L);
            this.LIZJ = jSONObject.optLong("last_last_badge_show_time", 0L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pul.mo.RedBadgeTimeParam", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
