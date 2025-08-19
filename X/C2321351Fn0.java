package X;

import Y.ARunnableS386S0100000_50;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.GetHeldByThreadOpt;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyLockTPriAB;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;

/* renamed from: X.1Fn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321351Fn0 extends AbstractC1262030ipy {
    public final long LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final long LJ;
    public long LJFF;
    public int LJI = -1;
    public int LJII = -1;

    public C2321351Fn0() {
        Lazy lazy = StrategyLockTPriAB.LIZIZ;
        this.LIZIZ = ((C2321361Fn1) lazy.getValue()).LIZJ() * 1000;
        this.LIZJ = ((C2321361Fn1) lazy.getValue()).LJ();
        this.LIZLLL = ((C2321361Fn1) lazy.getValue()).LIZ();
        this.LJ = ((C2321361Fn1) lazy.getValue()).LIZLLL() * 1000;
    }

    @Override // X.AbstractC1262030ipy
    public final void LIZ(C1263970it6 c1263970it6) throws SecurityException, IllegalArgumentException {
        int threadPriority;
        int i;
        int i2;
        if (c1263970it6.LJI < this.LIZLLL) {
            return;
        }
        long j = c1263970it6.LIZJ;
        if (j - this.LJFF < this.LIZIZ) {
            return;
        }
        this.LJFF = j;
        try {
            GetHeldByThreadOpt.ThreadData threadDataForLockMonitor = GetHeldByThreadOpt.getThreadDataForLockMonitor(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
            if (threadDataForLockMonitor.thread != null && !threadDataForLockMonitor.deadLock && (threadPriority = Process.getThreadPriority(threadDataForLockMonitor.tid)) > (i = this.LIZJ)) {
                int i3 = this.LJI;
                if (i3 == -1 && i3 != (i2 = threadDataForLockMonitor.tid)) {
                    this.LJII = threadPriority;
                    this.LJI = i2;
                }
                Process.setThreadPriority(this.LJI, i);
                LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new ARunnableS386S0100000_50(this, threadDataForLockMonitor, 14), this.LJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.blo.che1.str.LockTPriStrategy", "updateLockTPri", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
