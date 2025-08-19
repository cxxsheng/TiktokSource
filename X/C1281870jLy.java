package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;

/* renamed from: X.0jLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281870jLy {
    public final InterfaceC1276120jCh LIZ;
    public boolean LIZIZ;
    public long LIZJ;

    public final boolean LIZ() {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.LIZJ;
        if (j == 0 || jElapsedRealtime - j >= 5000) {
            this.LIZJ = jElapsedRealtime;
            float fLIZIZ = this.LIZ.LIZIZ();
            int batteryLevel = this.LIZ.getBatteryLevel();
            int iLIZJ = this.LIZ.LIZJ();
            boolean z2 = false;
            if (fLIZIZ > this.LIZ.getConfig().LJIIJ) {
                z = false;
            } else {
                z = true;
            }
            if (batteryLevel < this.LIZ.getConfig().LJIIJJI) {
                z = false;
            }
            if (iLIZJ != 1) {
                z2 = z;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCpuSampleEnvironment:");
            sb.append(z2);
            sb.append(", temp:");
            sb.append(fLIZIZ);
            sb.append(", level:");
            sb.append(batteryLevel);
            sb.append(", powerSave:");
            sb.append(iLIZJ);
            DebugLog.LIZJ(StringBuilderCache.release(sb));
            this.LIZIZ = z2;
        }
        return this.LIZIZ;
    }

    public C1281870jLy(InterfaceC1276120jCh interfaceC1276120jCh) {
        this.LIZ = interfaceC1276120jCh;
    }
}
