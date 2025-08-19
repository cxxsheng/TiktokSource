package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0rvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611560rvj {
    public final String LIZ;
    public final long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;

    public C1611560rvj(String syncKey, long j) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        this.LIZ = syncKey;
        this.LIZIZ = j;
        this.LIZLLL = -1L;
    }

    public final void LIZ(boolean z, boolean z2, Long l, String str, Throwable th) {
        this.LJ = true;
        if (this.LIZJ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", this.LIZ);
        jSONObject.put("success", z);
        jSONObject.put("timeout", z2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("realWaitTime", jCurrentTimeMillis);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("room_id", this.LIZIZ);
        jSONObject3.put("wait_version", this.LIZLLL);
        if (l != null) {
            jSONObject3.put("receive_version", l.longValue());
        }
        if (str != null) {
            jSONObject3.put("bizLogId", str);
        }
        if (th != null) {
            jSONObject3.put("error", th.getMessage());
        }
        LiveTracingMonitor.LJ("ttlive_wrds_wait_time", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, jSONObject2, jSONObject3);
    }
}
