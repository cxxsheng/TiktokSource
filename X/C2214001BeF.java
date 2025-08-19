package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214001BeF {
    public static long LIZ;

    public static void LIZIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        SDKMonitorUtils.getInstance("1114").monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LIZ(IReaderMonitor iReaderMonitor, String str, long j, int i, int i2) throws JSONException {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            if (jElapsedRealtime < 100000) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", jElapsedRealtime);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("spannable_optimize", i);
                jSONObject2.put("ab_chinese_english_layout_line", i2);
                iReaderMonitor.LIZ(str, jSONObject2, jSONObject, null);
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
