package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0HBS, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HBS {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;

    public C0HBS() {
    }

    public final JSONObject LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("launch", this.LIZ);
            jSONObject.put("leave", this.LIZIZ);
            jSONObject.put("badge", this.LIZJ);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient$TimeParas", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public C0HBS(int i) {
    }

    public static C0HBS LIZ(String str) {
        C0HBS c0hbs = new C0HBS();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c0hbs.LIZ = jSONObject.optLong("launch", 0L);
            c0hbs.LIZIZ = jSONObject.optLong("leave", 0L);
            c0hbs.LIZJ = jSONObject.optLong("badge", 0L);
            return c0hbs;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient$TimeParas", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return c0hbs;
        }
    }
}
