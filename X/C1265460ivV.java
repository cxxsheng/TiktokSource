package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.DateUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: X.0ivV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265460ivV {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public long LJII;
    public final String LJIIIIZZ;
    public final JSONObject LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.LIZ);
        sb.append(" ");
        sb.append(this.LJ);
        sb.append(" ");
        sb.append(this.LJFF);
        sb.append(" ");
        sb.append(this.LJI);
        sb.append(" ");
        sb.append(this.LJII);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            this.LJIIIZ.put("aid", this.LIZIZ);
            this.LJIIIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LIZJ);
            this.LJIIIZ.put("update_time", this.LIZLLL);
            try {
                JSONObject jSONObject2 = this.LJIIIZ;
                if (DateUtils.LIZLLL == null) {
                    DateUtils.LIZLLL = new SimpleDateFormat("yyyy-MM-dd@HH-mm-ss.SSS", Locale.getDefault());
                }
                jSONObject2.put("update_time_format", DateUtils.LIZLLL.format(new Date(this.LIZLLL)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.NetState", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                this.LJIIIZ.put("update_time_format", "");
            }
            this.LJIIIZ.put("strategy", this.LJ);
            this.LJIIIZ.put("alog_strategy", this.LJFF);
            this.LJIIIZ.put("retreatCount", this.LJI);
            this.LJIIIZ.put("redirect", this.LJIIIIZZ);
            jSONObject.put(this.LIZ, this.LJIIIZ);
            return jSONObject;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.up.NetState", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public final void LIZ(long j) {
        this.LIZLLL = j;
        try {
            if (DateUtils.LIZLLL == null) {
                DateUtils.LIZLLL = new SimpleDateFormat("yyyy-MM-dd@HH-mm-ss.SSS", Locale.getDefault());
            }
            DateUtils.LIZLLL.format(new Date(this.LIZLLL));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.NetState", "setUpdateTime", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C1265460ivV(JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("aid");
            this.LIZIZ = strOptString;
            String strOptString2 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            this.LIZJ = strOptString2;
            this.LJ = jSONObject.optInt("strategy");
            this.LJFF = jSONObject.optInt("alog_strategy");
            this.LIZLLL = jSONObject.optLong("update_time");
            jSONObject.optString("update_time_format");
            this.LJI = jSONObject.optInt("retreatCount");
            this.LJIIIIZZ = jSONObject.optString("redirect");
            this.LJIIIZ = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            this.LIZ = C1265320ivH.LJFF(strOptString, strOptString2);
            return;
        }
        throw new IllegalArgumentException("json can't be null");
    }

    public C1265460ivV(String str, String str2) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LJIIIIZZ = "";
        JSONObject jSONObject = new JSONObject();
        this.LJIIIZ = jSONObject;
        this.LIZ = C1265320ivH.LJFF(str, str2);
        try {
            jSONObject.put("aid", str);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.NetState", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
