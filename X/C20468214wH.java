package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.14wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20468214wH {
    public final List<C20468314wI> LIZ = new CopyOnWriteArrayList();
    public int LIZIZ = 10000;

    public final Pair<Map<String, JSONObject>, Long> LIZ(long j) {
        int length;
        if (this.LIZIZ <= 0) {
            return new Pair<>(null, Long.valueOf(j));
        }
        HashMap map = new HashMap();
        Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
        int i = 0;
        while (it.hasNext()) {
            C20468314wI c20468314wI = (C20468314wI) it.next();
            int i2 = i + 1;
            String strValueOf = String.valueOf(i);
            c20468314wI.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("event", "sdk_fatal");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", c20468314wI.LIZ);
                if (!TextUtils.isEmpty(c20468314wI.LIZIZ)) {
                    jSONObject2.put("class", c20468314wI.LIZIZ);
                    jSONObject2.put("stack", c20468314wI.LIZJ);
                }
                jSONObject.put("params", jSONObject2);
                jSONObject.put("local_time_ms", System.currentTimeMillis());
                jSONObject.put("event_id", C20468414wJ.LIZIZ.incrementAndGet());
                jSONObject.put("datetime", C20468414wJ.LIZJ.format(new Date()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.im.ErrorMonitor$ErrorInfo", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            map.put(strValueOf, jSONObject);
            ((CopyOnWriteArrayList) this.LIZ).remove(c20468314wI);
            if (TextUtils.isEmpty(c20468314wI.LIZIZ)) {
                length = c20468314wI.LIZ.length() + 43;
            } else {
                length = c20468314wI.LIZ.length() + 65 + c20468314wI.LIZIZ.length() + c20468314wI.LIZJ.length();
            }
            j -= length;
            if (j <= 0) {
                break;
            }
            i = i2;
        }
        return new Pair<>(map, Long.valueOf(j));
    }
}
