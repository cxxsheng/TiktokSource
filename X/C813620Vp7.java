package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.network.dispatcher.IRequest;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.Thread;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Vp7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813620Vp7 {
    public static volatile C813620Vp7 LJIILJJIL;
    public volatile boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final PriorityBlockingQueue<IRequest> LIZLLL;
    public final PriorityBlockingQueue<IRequest> LJ;
    public final PriorityBlockingQueue<IRequest> LJFF;
    public final C813610Vp6[] LJI;
    public final C813630Vp8[] LJII;
    public C813600Vp5 LJIIIIZZ;
    public volatile long LJIIIZ;
    public volatile long LJIIJ;
    public volatile long LJIIJJI;
    public volatile long LJIIL;
    public static final AtomicInteger LJIILIIL = new AtomicInteger();
    public static volatile boolean LJIILL = true;

    public C813620Vp7() {
        this(4, true);
    }

    public static C813620Vp7 LIZ() {
        if (LJIILJJIL == null) {
            synchronized (C813620Vp7.class) {
                if (LJIILJJIL == null) {
                    LJIILJJIL = new C813620Vp7(0, false);
                }
            }
        }
        return LJIILJJIL;
    }

    public final synchronized void LJFF() {
        LJI();
        C813600Vp5 c813600Vp5 = new C813600Vp5(this.LIZLLL, this.LJ);
        this.LJIIIIZZ = c813600Vp5;
        ThreadMethodProxy.start(c813600Vp5);
        for (int i = 0; i < this.LIZIZ; i++) {
            C813610Vp6 c813610Vp6 = new C813610Vp6(this.LJ, "Account-ApiDispatcher-Thread", "ApiDispatcher");
            this.LJI[i] = c813610Vp6;
            ThreadMethodProxy.start(c813610Vp6);
        }
        if (this.LJII != null) {
            for (int i2 = 0; i2 < this.LIZJ; i2++) {
                C813630Vp8 c813630Vp8 = new C813630Vp8(this.LJFF);
                this.LJII[i2] = c813630Vp8;
                ThreadMethodProxy.start(c813630Vp8);
            }
        }
        this.LIZ = true;
    }

    public final synchronized void LJI() {
        int i = 0;
        this.LIZ = false;
        C813600Vp5 c813600Vp5 = this.LJIIIIZZ;
        if (c813600Vp5 != null) {
            c813600Vp5.w = true;
            c813600Vp5.interrupt();
        }
        int i2 = 0;
        while (true) {
            C813610Vp6[] c813610Vp6Arr = this.LJI;
            if (i2 >= c813610Vp6Arr.length) {
                break;
            }
            C813610Vp6 c813610Vp6 = c813610Vp6Arr[i2];
            if (c813610Vp6 != null) {
                c813610Vp6.w = true;
                c813610Vp6.interrupt();
                this.LJI[i2] = null;
            }
            i2++;
        }
        if (this.LJII != null) {
            while (true) {
                C813630Vp8[] c813630Vp8Arr = this.LJII;
                if (i >= c813630Vp8Arr.length) {
                    break;
                }
                C813630Vp8 c813630Vp8 = c813630Vp8Arr[i];
                if (c813630Vp8 != null) {
                    c813630Vp8.w = true;
                    c813630Vp8.interrupt();
                    this.LJII[i] = null;
                }
                i++;
            }
        }
    }

    public final synchronized void LIZIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.RequestQueue", "handleExpandDownloadRequestQueueSize", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!LJIILL) {
            return;
        }
        C0VYC.LIZ("RequestQueue", "handleExpandDownloadRequestQueueSize");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJIIJ > jCurrentTimeMillis) {
            this.LJIIJ = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - this.LJIIJ <= 1000) {
            C0VYC.LIZ("RequestQueue", "handleExpandDownloadRequestQueueSize (now - mLastExpandDownloadRequestQueueTime) <= ApiThread.ENQUEUE_EXPIRE");
            return;
        }
        this.LJIIJ = jCurrentTimeMillis;
        if (this.LJII == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            C813630Vp8[] c813630Vp8Arr = this.LJII;
            if (i >= c813630Vp8Arr.length) {
                break;
            }
            if (c813630Vp8Arr[i] == null) {
                i2++;
                if (i2 > this.LIZJ) {
                    break;
                }
                C813630Vp8 c813630Vp8 = new C813630Vp8(this.LJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadDispatcher : ");
                sb.append(c813630Vp8.toString());
                sb.append(" create");
                C0VYC.LIZ("RequestQueue", StringBuilderCache.release(sb));
                this.LJII[i] = c813630Vp8;
                ThreadMethodProxy.start(c813630Vp8);
            }
            i++;
        }
    }

    public final synchronized void LIZJ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.RequestQueue", "handleExpandRequestQueueSize", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!LJIILL) {
            return;
        }
        C0VYC.LIZ("RequestQueue", "handleExpandRequestQueueSize");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJIIIZ > jCurrentTimeMillis) {
            this.LJIIIZ = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - this.LJIIIZ <= 1000) {
            C0VYC.LIZ("RequestQueue", "handleExpandRequestQueueSize (now - mLastExpandRequestQueueTime) <= ApiThread.ENQUEUE_EXPIRE");
            return;
        }
        this.LJIIIZ = jCurrentTimeMillis;
        int i = 0;
        int i2 = 0;
        while (true) {
            C813610Vp6[] c813610Vp6Arr = this.LJI;
            if (i >= c813610Vp6Arr.length) {
                break;
            }
            if (c813610Vp6Arr[i] == null) {
                i2++;
                if (i2 > this.LIZIZ) {
                    break;
                }
                C813610Vp6 c813610Vp6 = new C813610Vp6(this.LJ, "Account-ApiDispatcher-Thread", "ApiDispatcher");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("apiDispatcher : ");
                sb.append(c813610Vp6.toString());
                sb.append(" create");
                C0VYC.LIZ("RequestQueue", StringBuilderCache.release(sb));
                this.LJI[i] = c813610Vp6;
                ThreadMethodProxy.start(c813610Vp6);
            }
            i++;
        }
    }

    public final synchronized void LIZLLL() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.RequestQueue", "handleShrinkDownloadRequestQueueSize", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!LJIILL) {
            return;
        }
        C0VYC.LIZ("RequestQueue", "handleShrinkDownloadRequestQueueSize");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJIIL > jCurrentTimeMillis) {
            this.LJIIL = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - this.LJIIL <= 2000) {
            C0VYC.LIZ("RequestQueue", "handleShrinkDownloadRequestQueueSize (now - mLastShrinkDownloadRequestQueueTime) <= ApiDispatcher.SHRINK_EXPIRE");
            return;
        }
        C813630Vp8[] c813630Vp8Arr = this.LJII;
        if (c813630Vp8Arr == null) {
            return;
        }
        boolean z = true;
        boolean z2 = true;
        for (int length = c813630Vp8Arr.length - 1; length >= this.LIZJ; length--) {
            C813630Vp8 c813630Vp8 = this.LJII[length];
            if (c813630Vp8 != null) {
                if (c813630Vp8.x) {
                    z = false;
                }
                z2 = false;
            }
        }
        this.LJIIL = jCurrentTimeMillis;
        if (z && !z2) {
            for (int length2 = this.LJII.length - 1; length2 >= this.LIZJ; length2--) {
                try {
                    C813630Vp8 c813630Vp82 = this.LJII[length2];
                    if (c813630Vp82 != null && c813630Vp82.getState() != Thread.State.RUNNABLE && !c813630Vp82.x) {
                        C0VYC.LIZ("RequestQueue", "apiDispatcher : " + c813630Vp82.toString() + " quit");
                        c813630Vp82.w = true;
                        c813630Vp82.interrupt();
                        this.LJII[length2] = null;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sd.ac.n.dis7.RequestQueue", "handleShrinkDownloadRequestQueueSize", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
            return;
        }
        C0VYC.LIZ("RequestQueue", "handleShrinkDownloadRequestQueueSize shouldShrink " + z + " allNull = " + z2);
    }

    public final synchronized void LJ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.RequestQueue", "handleShrinkRequestQueueSize", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!LJIILL) {
            return;
        }
        C0VYC.LIZ("RequestQueue", "handleShrinkRequestQueueSize");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJIIJJI > jCurrentTimeMillis) {
            this.LJIIJJI = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - this.LJIIJJI <= 2000) {
            C0VYC.LIZ("RequestQueue", "handleShrinkRequestQueueSize (now - mLastShrinkRequestQueueTime) <= ApiDispatcher.SHRINK_EXPIRE");
            return;
        }
        boolean z = true;
        boolean z2 = true;
        for (int length = this.LJI.length - 1; length >= this.LIZIZ; length--) {
            C813610Vp6 c813610Vp6 = this.LJI[length];
            if (c813610Vp6 != null) {
                if (c813610Vp6.x) {
                    z = false;
                }
                z2 = false;
            }
        }
        this.LJIIJJI = jCurrentTimeMillis;
        if (z && !z2) {
            for (int length2 = this.LJI.length - 1; length2 >= this.LIZIZ; length2--) {
                try {
                    C813610Vp6 c813610Vp62 = this.LJI[length2];
                    if (c813610Vp62 != null && c813610Vp62.getState() != Thread.State.RUNNABLE && !c813610Vp62.x) {
                        C0VYC.LIZ("RequestQueue", "apiDispatcher : " + c813610Vp62.toString() + " quit");
                        c813610Vp62.w = true;
                        c813610Vp62.interrupt();
                        this.LJI[length2] = null;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sd.ac.n.dis7.RequestQueue", "handleShrinkRequestQueueSize", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
            return;
        }
        C0VYC.LIZ("RequestQueue", "handleShrinkRequestQueueSize shouldShrink = " + z + " allNull = " + z2);
    }

    public C813620Vp7(int i, boolean z) {
        this.LIZLLL = new PriorityBlockingQueue<>();
        this.LJ = new PriorityBlockingQueue<>();
        this.LJFF = new PriorityBlockingQueue<>();
        this.LJIIIZ = 0L;
        this.LJIIJ = 0L;
        this.LJIIJJI = 0L;
        this.LJIIL = 0L;
        this.LIZIZ = 4;
        this.LJI = new C813610Vp6[16];
        if (z) {
            this.LIZJ = i;
            this.LJII = new C813630Vp8[i * 4];
        }
    }
}
