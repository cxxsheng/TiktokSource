package X;

import android.text.TextUtils;
import com.bytedance.monitor.collector.PerfMonitorManager;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jVB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1287580jVB implements InterfaceC1287640jVH {
    public final /* synthetic */ C1287570jVA LIZ;

    public C1287580jVB(C1287570jVA c1287570jVA) {
        this.LIZ = c1287570jVA;
    }

    public final void LIZ(float f, long j) {
        synchronized (this.LIZ.f3128m) {
            if (TextUtils.isEmpty(this.LIZ.k)) {
                return;
            }
            C1287570jVA c1287570jVA = this.LIZ;
            if (!c1287570jVA.b && !c1287570jVA.r) {
                if (c1287570jVA.n == 0) {
                    c1287570jVA.p = PerfMonitorManager.getInstance().dumpAppCPUTime();
                    C1287570jVA c1287570jVA2 = this.LIZ;
                    c1287570jVA2.q = c1287570jVA2.s.LIZ();
                    this.LIZ.f3129t.clear();
                }
                C1287570jVA c1287570jVA3 = this.LIZ;
                long j2 = c1287570jVA3.n + 1;
                c1287570jVA3.n = j2;
                float f2 = c1287570jVA3.o + f;
                c1287570jVA3.o = f2;
                if (j2 > 20) {
                    if (f2 > 200.0f) {
                        C1287630jVG c1287630jVG = new C1287630jVG();
                        c1287630jVG.LIZ = f2 / j2;
                        c1287630jVG.LIZLLL = j;
                        long jDumpAppCPUTime = PerfMonitorManager.getInstance().dumpAppCPUTime();
                        C1287570jVA c1287570jVA4 = this.LIZ;
                        c1287630jVG.LIZIZ = jDumpAppCPUTime - c1287570jVA4.p;
                        long jLIZ = c1287570jVA4.s.LIZ();
                        C1287570jVA c1287570jVA5 = this.LIZ;
                        c1287630jVG.LIZJ = jLIZ - c1287570jVA5.q;
                        CopyOnWriteArrayList<Long> copyOnWriteArrayList = c1287570jVA5.f3129t;
                        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() != 0) {
                            for (int i = 0; i < copyOnWriteArrayList.size() - 1; i++) {
                                StringBuilder sb = c1287630jVG.LJ;
                                sb.append(copyOnWriteArrayList.get(i));
                                sb.append(',');
                            }
                            c1287630jVG.LJ.append(copyOnWriteArrayList.get(copyOnWriteArrayList.size() - 1));
                        }
                        C1287570jVA c1287570jVA6 = this.LIZ;
                        c1287570jVA6.l.put(c1287570jVA6.k, c1287630jVG);
                    }
                    this.LIZ.LJIIJ();
                }
                return;
            }
            c1287570jVA.LJIIIZ();
        }
    }
}
