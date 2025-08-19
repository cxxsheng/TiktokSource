package X;

import android.os.Process;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1GRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336501GRh {
    public static final int[] LJII = {32, 544, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 8224, 32, 8224, 8224};
    public static final int[] LJIIIIZZ = {32, 4640, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 8224, 32, 8224, 8224, 32, 32, 32, 32, 32, 32, 32, 8224};
    public C2336511GRi LJ;
    public int LJI;
    public final long[] LIZ = new long[4];
    public final String[] LIZIZ = new String[6];
    public final long[] LIZJ = new long[6];
    public boolean LJFF = true;
    public final long LIZLLL = 1000 / Os.sysconf(OsConstants._SC_CLK_TCK);

    public final float LIZIZ() {
        C2336511GRi c2336511GRi = this.LJ;
        return ((float) ((((c2336511GRi.LJII + c2336511GRi.LJIIIIZZ) * 1000) / ((int) c2336511GRi.LJ)) / 10.0d)) / this.LJI;
    }

    public final void LIZJ() {
        this.LJFF = true;
        this.LJI = Runtime.getRuntime().availableProcessors();
        LIZLLL();
    }

    public final void LIZLLL() {
        if (!PerfMonitorManager.isSoLoaded()) {
            return;
        }
        try {
            LIZ(this.LJFF);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.cpu5.col.ProcessCpuTracer", "u", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LJFF = false;
    }

    public final void LIZ(boolean z) {
        int iMyPid = Process.myPid();
        C2336511GRi c2336511GRi = this.LJ;
        if (c2336511GRi != null) {
            if (c2336511GRi.LIZ == iMyPid) {
                c2336511GRi.getClass();
                this.LJ.getClass();
                if (this.LJ.LIZJ) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    long[] jArr = this.LIZ;
                    PerfMonitorManager perfMonitorManager = PerfMonitorManager.getInstance();
                    String str = this.LJ.LIZIZ;
                    str.toString();
                    if (!perfMonitorManager.readProcFile(str, LJII, null, jArr, null)) {
                        return;
                    }
                    long j = jArr[0];
                    long j2 = jArr[1];
                    long j3 = jArr[2];
                    long j4 = this.LIZLLL;
                    long j5 = j3 * j4;
                    long j6 = jArr[3] * j4;
                    C2336511GRi c2336511GRi2 = this.LJ;
                    long j7 = c2336511GRi2.LJFF;
                    if (j5 == j7 && j6 == c2336511GRi2.LJI) {
                        c2336511GRi2.LJII = 0;
                        c2336511GRi2.LJIIIIZZ = 0;
                        c2336511GRi2.LJIIJJI = 0;
                        c2336511GRi2.LJIIL = 0;
                        if (c2336511GRi2.LJIILIIL) {
                            c2336511GRi2.LJIILIIL = false;
                            return;
                        }
                        return;
                    }
                    if (!c2336511GRi2.LJIILIIL) {
                        c2336511GRi2.LJIILIIL = true;
                    }
                    c2336511GRi2.LJ = jUptimeMillis - c2336511GRi2.LIZLLL;
                    c2336511GRi2.LIZLLL = jUptimeMillis;
                    c2336511GRi2.LJII = (int) (j5 - j7);
                    c2336511GRi2.LJIIIIZZ = (int) (j6 - c2336511GRi2.LJI);
                    c2336511GRi2.LJFF = j5;
                    c2336511GRi2.LJI = j6;
                    c2336511GRi2.LJIIJJI = (int) (j - c2336511GRi2.LJIIIZ);
                    c2336511GRi2.LJIIL = (int) (j2 - c2336511GRi2.LJIIJ);
                    c2336511GRi2.LJIIIZ = j;
                    c2336511GRi2.LJIIJ = j2;
                    c2336511GRi2.getClass();
                    return;
                }
                return;
            }
            if (c2336511GRi.LIZ <= iMyPid) {
                c2336511GRi.LJII = 0;
                c2336511GRi.LJIIIIZZ = 0;
                c2336511GRi.LJIIJJI = 0;
                c2336511GRi.LJIIL = 0;
                c2336511GRi.getClass();
                this.LJ.getClass();
                C2336511GRi c2336511GRi3 = this.LJ;
                c2336511GRi3.LJII = 0;
                c2336511GRi3.LJIIIIZZ = 0;
                c2336511GRi3.LJIIJJI = 0;
                c2336511GRi3.LJIIL = 0;
                c2336511GRi3.getClass();
                this.LJ.getClass();
                return;
            }
        }
        C2336511GRi c2336511GRi4 = new C2336511GRi(iMyPid);
        this.LJ = c2336511GRi4;
        String[] strArr = this.LIZIZ;
        long[] jArr2 = this.LIZJ;
        c2336511GRi4.LIZLLL = SystemClock.uptimeMillis();
        String str2 = this.LJ.LIZIZ;
        str2.toString();
        if (PerfMonitorManager.getInstance().readProcFile(str2, LJIIIIZZ, strArr, jArr2, null)) {
            this.LJ.getClass();
            C2336511GRi c2336511GRi5 = this.LJ;
            c2336511GRi5.LIZJ = true;
            c2336511GRi5.getClass();
            C2336511GRi c2336511GRi6 = this.LJ;
            c2336511GRi6.LJIIIZ = jArr2[1];
            c2336511GRi6.LJIIJ = jArr2[2];
            long j8 = jArr2[3];
            long j9 = this.LIZLLL;
            c2336511GRi6.LJFF = j8 * j9;
            c2336511GRi6.LJI = jArr2[4] * j9;
        } else {
            this.LJ.getClass();
            C2336511GRi c2336511GRi7 = this.LJ;
            c2336511GRi7.LJI = 0L;
            c2336511GRi7.LJFF = 0L;
            c2336511GRi7.LJIIJ = 0L;
            c2336511GRi7.LJIIIZ = 0L;
        }
        C2336511GRi c2336511GRi8 = this.LJ;
        c2336511GRi8.LJII = 0;
        c2336511GRi8.LJIIIIZZ = 0;
        c2336511GRi8.LJIIJJI = 0;
        c2336511GRi8.LJIIL = 0;
        c2336511GRi8.getClass();
        if (!z) {
            C2336511GRi c2336511GRi9 = this.LJ;
            if (c2336511GRi9.LIZJ) {
                c2336511GRi9.getClass();
            }
        }
    }
}
