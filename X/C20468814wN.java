package X;

import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.impl.LatencyMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Date;
import org.json.JSONObject;

/* renamed from: X.14wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20468814wN {
    public int LIZ;
    public int LIZIZ = -1;
    public StageEventType LIZJ = StageEventType.V3_EVENT;
    public LatencyMonitor.EventLatencyScope LIZLLL = LatencyMonitor.EventLatencyScope.l_0_60;

    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event", "sdk_event_latency");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("stage", 2);
            jSONObject2.put("event_priority", this.LIZIZ);
            jSONObject2.put("event_type", this.LIZJ.getLabel());
            jSONObject2.put("interval_scope", this.LIZLLL.toString());
            jSONObject2.put("event_count", this.LIZ);
            jSONObject.put("params", jSONObject2);
            jSONObject.put("local_time_ms", System.currentTimeMillis());
            jSONObject.put("event_id", C20468414wJ.LIZIZ.incrementAndGet());
            jSONObject.put("datetime", C20468414wJ.LIZJ.format(new Date()));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.im.LatencyMonitor$EventLatency", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
