package X;

import Y.ARunnableS363S0100000_27;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0i5O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233150i5O {
    public final TransmitHandler LIZ;
    public final PriorityQueue<RunnableC1233160i5P> LIZIZ;
    public final AtomicBoolean LIZJ;
    public volatile boolean LIZLLL;
    public final int[] LJ;
    public final InterfaceC1233180i5R LJFF;

    public C1233150i5O(C1233170i5Q c1233170i5Q) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DelayUiSpreadExecutor_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new PriorityQueue<>();
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = false;
        this.LJ = new int[0];
        this.LJFF = c1233170i5Q;
    }

    public final void LIZ(long j, Runnable runnable) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (j > 0) {
            jUptimeMillis += j;
        }
        this.LIZIZ.add(new RunnableC1233160i5P(jUptimeMillis, runnable));
        if (this.LIZJ.get() && !this.LIZLLL) {
            synchronized (this.LJ) {
                if (!this.LIZLLL && this.LIZIZ.size() > 0) {
                    this.LIZ.postDelayed(new ARunnableS363S0100000_27(this, 92), 0L);
                    this.LIZLLL = true;
                }
            }
        }
    }
}
