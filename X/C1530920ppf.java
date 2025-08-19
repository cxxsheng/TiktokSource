package X;

import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0ppf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530920ppf {
    public SDKMonitor LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final void LIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (this.LIZIZ.get()) {
            SDKMonitor sDKMonitor = this.LIZ;
            if (sDKMonitor == null) {
                return;
            }
            sDKMonitor.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
            return;
        }
        throw new IllegalStateException("Please init MonitorManager first");
    }
}
