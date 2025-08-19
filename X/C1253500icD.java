package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0icD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253500icD {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_name", this.LIZ);
        jSONObject.put("event_data", this.LIZIZ);
        jSONObject.put("report_timestamp", this.LIZJ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "makeReportData().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C1253500icD(String str, JSONObject jSONObject, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZJ = j;
        this.LIZLLL = jUptimeMillis;
    }
}
