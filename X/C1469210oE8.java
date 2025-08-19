package X;

import android.os.SystemClock;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oE8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469210oE8 {
    public final PerformanceScene LIZ;
    public boolean LIZIZ;
    public long LIZJ;

    public final void LIZ() {
        if (!this.LIZIZ && new SSettingKey<Boolean>() { // from class: X.0OpN
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            this.LIZIZ = true;
            this.LIZJ = SystemClock.uptimeMillis();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.startMonitorFps(this.LIZ.getValue());
            }
        }
    }

    public C1469210oE8(PerformanceScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
    }

    public final void LIZIZ(final InterfaceC1469240oEB interfaceC1469240oEB) {
        if (!this.LIZIZ) {
            return;
        }
        this.LIZIZ = false;
        final long jUptimeMillis = SystemClock.uptimeMillis() - this.LIZJ;
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.stopMonitorFps(this.LIZ.getValue(), new InterfaceC935650aLY() { // from class: X.0oEA
                @Override // X.InterfaceC935650aLY
                public final void LIZIZ(double d, JSONObject jSONObject) {
                    InterfaceC1469240oEB interfaceC1469240oEB2 = interfaceC1469240oEB;
                    if (interfaceC1469240oEB2 != null) {
                        interfaceC1469240oEB2.LJFF(this.LIZ.LIZ, jUptimeMillis, d, jSONObject);
                    }
                }

                @Override // X.InterfaceC935650aLY
                public final void LIZ(int i, long j, long j2) {
                    InterfaceC1469240oEB interfaceC1469240oEB2 = interfaceC1469240oEB;
                    if (interfaceC1469240oEB2 != null) {
                        interfaceC1469240oEB2.LJ(this.LIZ.LIZ);
                    }
                }
            });
            iPerformanceManager.releaseFpsMonitor(this.LIZ.getValue());
        }
    }
}
