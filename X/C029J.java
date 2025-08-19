package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.029J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029J {
    public final String LIZ;
    public final String LIZIZ;
    public final C029K LIZJ;
    public final C546701xu LIZLLL = new C546701xu();
    public boolean LJ;

    public final void LIZIZ() {
        C546701xu c546701xu = this.LIZLLL;
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        JSONObject jSONObject = this.LIZJ.LIZ;
        c546701xu.getClass();
        C546701xu.LIZ(str, str2, jSONObject);
        C029K c029k = this.LIZJ;
        c029k.getClass();
        c029k.LIZ = new JSONObject();
        ((HashMap) c029k.LIZLLL).clear();
        ((HashMap) c029k.LIZJ).clear();
    }

    public final void LIZJ(String str) {
        long jCurrentTimeMillis;
        C029K c029k = this.LIZJ;
        Map<String, Long> map = c029k.LIZJ;
        if (c029k.LIZIZ) {
            jCurrentTimeMillis = System.nanoTime();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        ((HashMap) map).put(str, Long.valueOf(jCurrentTimeMillis));
    }

    public final void LIZ(String str) {
        long jCurrentTimeMillis;
        C029K c029k = this.LIZJ;
        if (((HashMap) c029k.LIZJ).containsKey(str)) {
            try {
                if (c029k.LIZIZ) {
                    jCurrentTimeMillis = System.nanoTime();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                long jLongValue = jCurrentTimeMillis - ((Long) ((HashMap) c029k.LIZJ).get(str)).longValue();
                if (c029k.LIZ.has(str)) {
                    Integer num = 0;
                    Map<String, Integer> map = c029k.LIZLLL;
                    if (map != null && ((HashMap) map).containsKey(str)) {
                        num = (Integer) ((HashMap) c029k.LIZLLL).get(str);
                    }
                    if (num == null) {
                        num = 0;
                    }
                    JSONObject jSONObject = c029k.LIZ;
                    jSONObject.put(str, ((((Long) jSONObject.get(str)).longValue() * num.intValue()) + jLongValue) / (num.intValue() + 1));
                    ((HashMap) c029k.LIZLLL).put(str, Integer.valueOf(num.intValue() + 1));
                } else {
                    c029k.LIZ.put(str, jLongValue);
                    ((HashMap) c029k.LIZLLL).put(str, 1);
                }
                JSONObject jSONObject2 = c029k.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_count");
                jSONObject2.put(StringBuilderCache.release(sb), ((HashMap) c029k.LIZLLL).get(str));
                ((HashMap) c029k.LIZJ).remove(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.mon.pan5", "orecend", "org/json/JSONException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    public C029J(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = new C029K(z);
    }
}
