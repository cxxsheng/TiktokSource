package X;

import Y.ARunnableS10S0100100_27;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.libcore.perfcollector.ScalpelBinderPerfCollector;
import com.bytedance.libcore.perfcollector.ScalpelBlockGcCollector;
import com.bytedance.libcore.perfcollector.ScalpelIoPerfCollector;
import com.bytedance.libcore.perfcollector.ScalpelLockPerfCollector;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.protos.BinderInfo;
import com.bytedance.scalpel.protos.GCRecord;
import com.bytedance.scalpel.protos.IoInfo;
import com.bytedance.scalpel.protos.LockInfo;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;

/* renamed from: X.0jAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274810jAa extends C1275150jB8 {
    public final long LIZIZ;
    public final RunnableC1274820jAb LIZLLL;
    public final int LJ;
    public final C1273180j7x LJFF;
    public long LJI;
    public final Handler LIZ = C0ITO.LIZ.LIZ();
    public final Thread LIZJ = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());

    public C1274810jAa(C1273180j7x c1273180j7x) {
        this.LJFF = c1273180j7x;
        long j = c1273180j7x.LIZIZ;
        this.LIZIZ = j;
        this.LJ = (int) ((c1273180j7x.LIZ / j) - 1);
        this.LIZLLL = new RunnableC1274820jAb(this);
    }

    @Override // X.C1275150jB8
    public final void LIZ(String str) {
        C1273370j8G.LIZ.getClass();
        C1273380j8H c1273380j8H = C1273370j8G.LJ;
        if ((c1273380j8H == null || c1273380j8H.a != 0) && SystemClock.uptimeMillis() - this.LJI >= this.LJFF.LIZJ) {
            RunnableC1274820jAb runnableC1274820jAb = this.LIZLLL;
            runnableC1274820jAb.a = true;
            runnableC1274820jAb.g = true;
            runnableC1274820jAb.e = Long.valueOf(SystemClock.uptimeMillis());
            runnableC1274820jAb.f = Long.valueOf(System.currentTimeMillis());
            QmiHandler.removeCallbacks2(this.LIZ, this.LIZLLL);
            this.LIZ.postDelayed(this.LIZLLL, this.LIZIZ);
        }
    }

    @Override // X.C1275150jB8
    public final void LIZIZ(long j, long j2, long j3, long j4, boolean z) {
        RunnableC1274820jAb runnableC1274820jAb = this.LIZLLL;
        if (runnableC1274820jAb.g && runnableC1274820jAb.d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            runnableC1274820jAb.h.LIZ.post(new ARunnableS10S0100100_27(runnableC1274820jAb.d, jCurrentTimeMillis, 0));
            C1274830jAc c1274830jAc = runnableC1274820jAb.d;
            c1274830jAc.LJI = jCurrentTimeMillis;
            if (c1274830jAc.LIZ.size() >= runnableC1274820jAb.h.LJ) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList<IoInfo> arrayList = runnableC1274820jAb.d.LJ;
                ScalpelIoPerfCollector scalpelIoPerfCollector = ScalpelIoPerfCollector.LIZIZ;
                long jLongValue = runnableC1274820jAb.e.longValue();
                scalpelIoPerfCollector.getClass();
                arrayList.addAll(ScalpelIoPerfCollector.LJFF(jLongValue, jUptimeMillis));
                ArrayList<BinderInfo> arrayList2 = runnableC1274820jAb.d.LIZIZ;
                ScalpelBinderPerfCollector scalpelBinderPerfCollector = ScalpelBinderPerfCollector.LIZIZ;
                long jLongValue2 = runnableC1274820jAb.e.longValue();
                scalpelBinderPerfCollector.getClass();
                arrayList2.addAll(ScalpelBinderPerfCollector.LJI(jLongValue2, jUptimeMillis));
                ArrayList<LockInfo> arrayList3 = runnableC1274820jAb.d.LIZLLL;
                ScalpelLockPerfCollector scalpelLockPerfCollector = ScalpelLockPerfCollector.LIZIZ;
                long jLongValue3 = runnableC1274820jAb.e.longValue();
                scalpelLockPerfCollector.getClass();
                arrayList3.addAll(ScalpelLockPerfCollector.LJFF(jLongValue3, jUptimeMillis));
                ArrayList<GCRecord> arrayList4 = runnableC1274820jAb.d.LIZJ;
                ScalpelBlockGcCollector scalpelBlockGcCollector = ScalpelBlockGcCollector.LIZIZ;
                long jLongValue4 = runnableC1274820jAb.e.longValue();
                scalpelBlockGcCollector.getClass();
                arrayList4.addAll(ScalpelBlockGcCollector.LJFF(jLongValue4, jUptimeMillis));
            }
        }
        runnableC1274820jAb.g = false;
        QmiHandler.removeCallbacks2(this.LIZ, this.LIZLLL);
    }
}
