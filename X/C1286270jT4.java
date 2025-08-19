package X;

import android.os.Debug;
import android.os.Process;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.common.jato.gc.GCMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286270jT4 implements InterfaceC935390aL8 {
    public static final boolean LJIIJ = C935010aKW.LIZ.getValue().LJFF();
    public boolean LIZ;
    public C1286290jT6 LIZIZ;
    public C1286290jT6 LIZJ;
    public int LIZLLL;
    public long LJ;
    public boolean LJII;
    public final HashMap<String, Long> LJFF = new HashMap<>();
    public long LJI = -1;
    public final C935150aKk LJIIIIZZ = C935010aKW.LIZ.getValue();
    public final C1286300jT7 LJIIIZ = new C1286300jT7(this);

    @Override // X.InterfaceC935390aL8
    public final void LIZ() {
        if ((this.LJIIIIZZ.LIZIZ() & 1) == 0) {
            GCMonitor.getInstance().removeListener(this.LJIIIZ, this.LJIIIIZZ.LJIIJ());
        }
        if (LJIIJ) {
            ALogger.d("LiveGcMonitorImpl", "stopMonitor");
        }
        synchronized (this) {
            LJ();
            this.LIZ = false;
            this.LIZLLL = 0;
            this.LJI = -1L;
            this.LJII = false;
            this.LJFF.clear();
        }
    }

    @Override // X.InterfaceC935390aL8
    public final Map<String, Long> LIZJ() {
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        long j = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        this.LJFF.put("mem_java_used", Long.valueOf(j - jFreeMemory));
        this.LJFF.put("mem_java_total", Long.valueOf(j));
        this.LJFF.put("mem_java_free", Long.valueOf(jFreeMemory));
        this.LJFF.put("mem_java_max", Long.valueOf(jMaxMemory));
        if (this.LJI > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.LJII) {
                if (jCurrentTimeMillis - this.LJI >= this.LJIIIIZZ.LIZ()) {
                    LJFF();
                }
            } else if (jCurrentTimeMillis - this.LJI >= this.LJIIIIZZ.LJIIIZ()) {
                this.LJII = true;
                LJFF();
            }
        }
        return this.LJFF;
    }

    @Override // X.InterfaceC935390aL8
    public final void LIZLLL() {
        synchronized (this) {
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            LJ();
            this.LJI = System.currentTimeMillis();
            if ((this.LJIIIIZZ.LIZIZ() & 1) == 0) {
                GCMonitor.getInstance().addListener(this.LJIIIZ, this.LJIIIIZZ.LJIIJ());
            }
            if (LJIIJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startMonitor, cur gcInfo = ");
                sb.append(this.LIZIZ);
                ALogger.d("LiveGcMonitorImpl", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC935390aL8
    public final synchronized C935090aKe LIZIZ() {
        C1286290jT6 c1286290jT6;
        C1286290jT6 c1286290jT62;
        long minorFaults;
        long majorFaults;
        C935090aKe c935090aKe = null;
        if (!this.LIZ || (c1286290jT6 = this.LIZIZ) == null || c1286290jT6.LJIIJ <= 0 || (c1286290jT62 = this.LIZJ) == null || c1286290jT62.LJIIJ <= 0) {
            return null;
        }
        Intrinsics.checkNotNull(c1286290jT62);
        int i = this.LIZLLL + 1;
        this.LIZLLL = i;
        c1286290jT62.LIZ = i;
        c1286290jT62.LJIIJ = System.currentTimeMillis();
        if ((this.LJIIIIZZ.LIZIZ() & 2) != 0) {
            minorFaults = 0;
        } else {
            minorFaults = MonitorJni.getMinorFaults();
        }
        if ((this.LJIIIIZZ.LIZIZ() & 2) == 0) {
            majorFaults = MonitorJni.getMajorFaults();
        } else {
            majorFaults = 0;
        }
        if (minorFaults > 0) {
            c1286290jT62.LJI = minorFaults;
        }
        if (majorFaults > 0) {
            c1286290jT62.LJII = majorFaults;
        }
        if ((this.LJIIIIZZ.LIZIZ() & 2) == 0) {
            long bytesAllocatedEver = MonitorJni.getBytesAllocatedEver() / 1204;
            if (bytesAllocatedEver > 0) {
                c1286290jT62.LJIIIIZZ = bytesAllocatedEver;
            }
        }
        C1286290jT6 c1286290jT63 = this.LIZIZ;
        Intrinsics.checkNotNull(c1286290jT63);
        C935090aKe c935090aKeLIZ = c1286290jT62.LIZ(c1286290jT63);
        if (c935090aKeLIZ.LIZIZ >= 0.0f && c935090aKeLIZ.LIZJ > 0.0f) {
            c935090aKe = c935090aKeLIZ;
        }
        if (LJIIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("computeGcInfo, diff gcInfo = ");
            sb.append(c935090aKe);
            ALogger.d("LiveGcMonitorImpl", StringBuilderCache.release(sb));
        }
        LJ();
        return c935090aKe;
    }

    public final synchronized void LJ() throws Throwable {
        C1286290jT6 c1286290jT6;
        long minorFaults;
        long majorFaults;
        long bytesAllocatedEver;
        try {
            if ((this.LJIIIIZZ.LIZIZ() & 2) != 0) {
                minorFaults = 0;
            } else {
                minorFaults = MonitorJni.getMinorFaults();
            }
            if ((this.LJIIIIZZ.LIZIZ() & 2) != 0) {
                majorFaults = 0;
            } else {
                majorFaults = MonitorJni.getMajorFaults();
            }
            if ((this.LJIIIIZZ.LIZIZ() & 2) != 0) {
                bytesAllocatedEver = 0;
            } else {
                bytesAllocatedEver = MonitorJni.getBytesAllocatedEver() / 1204;
            }
            c1286290jT6 = new C1286290jT6(0, 0L, 0L, 0L, 0L, 0L, minorFaults, majorFaults, bytesAllocatedEver, 0L, System.currentTimeMillis());
            this.LIZIZ = c1286290jT6;
            Intrinsics.checkNotNull(c1286290jT6);
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.LIZJ = new C1286290jT6(c1286290jT6.LIZ, c1286290jT6.LIZIZ, c1286290jT6.LIZJ, c1286290jT6.LIZLLL, c1286290jT6.LJ, c1286290jT6.LJFF, c1286290jT6.LJI, c1286290jT6.LJII, c1286290jT6.LJIIIIZZ, c1286290jT6.LJIIIZ, c1286290jT6.LJIIJ);
            this.LJ = 0L;
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void LJFF() {
        ALogger.i("LiveGcMonitorImpl", "updateDetailMemInfo");
        this.LJI = System.currentTimeMillis();
        Debug.MemoryInfo pidMemoryInfo = CommonMonitorUtil.getPidMemoryInfo(Process.myPid(), C1621630sBy.LJI());
        if (pidMemoryInfo != null) {
            MemoryInfo memoryInfo = new MemoryInfo();
            memoryInfo.pssDalvik = pidMemoryInfo.dalvikPss * 1024;
            memoryInfo.pssNative = pidMemoryInfo.nativePss * 1024;
            memoryInfo.pssTotal = pidMemoryInfo.getTotalPss() * 1024;
            try {
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.graphics"), "getMemoryStat(...)");
                memoryInfo.graphics = Integer.parseInt(r0) * 1024;
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.java-heap"), "getMemoryStat(...)");
                memoryInfo.javaHeap = Integer.parseInt(r0) * 1024;
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.native-heap"), "getMemoryStat(...)");
                memoryInfo.nativeHeap = Integer.parseInt(r0) * 1024;
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.code"), "getMemoryStat(...)");
                memoryInfo.code = Integer.parseInt(r0) * 1024;
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.stack"), "getMemoryStat(...)");
                memoryInfo.stack = Integer.parseInt(r0) * 1024;
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.private-other"), "getMemoryStat(...)");
                memoryInfo.privateOther = Integer.parseInt(r0) * 1024;
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.system"), "getMemoryStat(...)");
                memoryInfo.system = Integer.parseInt(r0) * 1024;
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.total-pss"), "getMemoryStat(...)");
                memoryInfo.totalPss = Integer.parseInt(r0) * 1024;
                Intrinsics.checkNotNullExpressionValue(pidMemoryInfo.getMemoryStat("summary.total-swap"), "getMemoryStat(...)");
                memoryInfo.totalSwap = Integer.parseInt(r0) * 1024;
                memoryInfo.vmSize = CommonMonitorUtil.getVmSize() * 1024;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.gc.op.DefaultGcMonitorImpl", "updateDetailMemInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LJFF.put("mem_pss_dalvik", Long.valueOf(memoryInfo.pssDalvik));
            this.LJFF.put("mem_pss_native", Long.valueOf(memoryInfo.pssNative));
            this.LJFF.put("mem_pss_total", Long.valueOf(memoryInfo.pssTotal));
            this.LJFF.put("mem_graphics", Long.valueOf(memoryInfo.graphics));
            this.LJFF.put("mem_vmsize", Long.valueOf(memoryInfo.vmSize));
            this.LJFF.put("mem_summary_java_heap", Long.valueOf(memoryInfo.javaHeap));
            this.LJFF.put("mem_summary_native_heap", Long.valueOf(memoryInfo.nativeHeap));
            this.LJFF.put("mem_summary_code", Long.valueOf(memoryInfo.code));
            this.LJFF.put("mem_summary_stack", Long.valueOf(memoryInfo.stack));
            this.LJFF.put("mem_summary_private_other", Long.valueOf(memoryInfo.privateOther));
            this.LJFF.put("mem_summary_system", Long.valueOf(memoryInfo.system));
        }
    }
}
