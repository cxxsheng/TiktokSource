package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.video.preload.VideoCachePreloader;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.toutiao.proxyserver.Preloader;
import com.toutiao.proxyserver.Proxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.13Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20061513Us extends TransmitThread {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VideoCachePreloader z;
    public final Queue<C20061813Uv> w = new ArrayBlockingQueue(10);
    public final Queue<C20061813Uv> u = new LinkedBlockingQueue();
    public boolean v = true;
    public final Queue<C20061813Uv> x = new LinkedBlockingQueue();
    public final C20061613Ut y = new C20061613Ut(this);

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LJFF();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public static void LIZLLL() {
        if (C20059413Tx.LIZIZ().isDebug() && ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            throw new IllegalStateException("cannot run on the main thread!");
        }
    }

    public final void LJI() {
        LIZLLL();
        while (true) {
            C20061813Uv c20061813Uv = (C20061813Uv) ((LinkedBlockingQueue) this.x).poll();
            if (c20061813Uv != null) {
                VideoCachePreloader videoCachePreloader = this.z;
                if (videoCachePreloader.LIZIZ) {
                    SimVideoUrlModel simVideoUrlModel = c20061813Uv.LJII;
                    long j = c20061813Uv.LIZLLL;
                    File file = VideoCachePreloader.LJIILLIIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("flushUnresolvedTasks: model:");
                    sb.append(simVideoUrlModel);
                    sb.append(", preloadSize:");
                    sb.append(j);
                    String strRelease = StringBuilderCache.release(sb);
                    C13UA c13ua = C13U7.LIZ;
                    if (c13ua != null) {
                        c13ua.d(strRelease);
                    }
                    c20061813Uv.LJI = new C13TR(this, simVideoUrlModel, j);
                    LIZLLL();
                    ((LinkedBlockingQueue) this.u).offer(c20061813Uv);
                    notify();
                } else {
                    C20042513Nk c20042513NkLIZLLL = videoCachePreloader.LJ.createVideoUrlProcessor().LIZLLL(c20061813Uv.LJII, Config.getInstance().getPlayerType());
                    if (c20042513NkLIZLLL != null) {
                        c20061813Uv.LIZJ = c20042513NkLIZLLL.LIZ;
                        c20061813Uv.LIZIZ = c20042513NkLIZLLL.LIZJ;
                        c20061813Uv.LJII = null;
                        LIZLLL();
                        ((LinkedBlockingQueue) this.u).offer(c20061813Uv);
                        notify();
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void LJFF() {
        while (this.v) {
            synchronized (this) {
                if (!this.x.isEmpty() && this.z.LJ.canPreload()) {
                    LJI();
                }
                while (!this.u.isEmpty()) {
                    C20061813Uv c20061813Uv = (C20061813Uv) ((LinkedBlockingQueue) this.u).poll();
                    if (c20061813Uv != null) {
                        int i = c20061813Uv.LIZ;
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            Preloader preloaderLIZIZ = Preloader.LIZIZ();
                                            preloaderLIZIZ.getClass();
                                            C20146313lS.LJII(new RunnableC20142913ku(preloaderLIZIZ));
                                            this.v = false;
                                        }
                                    } else {
                                        Preloader preloaderLIZIZ2 = Preloader.LIZIZ();
                                        preloaderLIZIZ2.getClass();
                                        C20146313lS.LJII(new RunnableC20142913ku(preloaderLIZIZ2));
                                        if (Proxy.LIZ != null) {
                                            Proxy.LIZ.LJI();
                                        }
                                    }
                                } else {
                                    Preloader preloaderLIZIZ3 = Preloader.LIZIZ();
                                    preloaderLIZIZ3.getClass();
                                    C20146313lS.LJII(new RunnableC20142913ku(preloaderLIZIZ3));
                                }
                            } else {
                                Preloader preloaderLIZIZ4 = Preloader.LIZIZ();
                                String str = c20061813Uv.LIZIZ;
                                preloaderLIZIZ4.getClass();
                                if (!TextUtils.isEmpty(str)) {
                                    C20146313lS.LJII(new RunnableC20062013Ux(preloaderLIZIZ4, str));
                                }
                            }
                        } else {
                            C13TR c13tr = c20061813Uv.LJI;
                            int i2 = UserPublishActiveness.INVALID_VALUE;
                            if (c13tr == null) {
                                String[] strArr = c20061813Uv.LIZJ;
                                if (strArr != null && strArr.length > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    for (String str2 : c20061813Uv.LIZJ) {
                                        if (C20146313lS.LJIIIZ(str2)) {
                                            arrayList.add(str2);
                                        }
                                    }
                                    String[] strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
                                    if (c20061813Uv.LIZLLL <= 0) {
                                        Preloader.LIZIZ().LJ(10485759, c20061813Uv.LIZIZ, strArr2);
                                    } else {
                                        int iPlayerAbPreloadSizeOffsetThresholdExp = this.z.LJ.getExperiment().PlayerAbPreloadSizeOffsetThresholdExp();
                                        long j = c20061813Uv.LJ;
                                        long j2 = c20061813Uv.LIZLLL;
                                        if (j > j2 && j - j2 <= iPlayerAbPreloadSizeOffsetThresholdExp) {
                                            c20061813Uv.LIZLLL = j;
                                        }
                                        Preloader preloaderLIZIZ5 = Preloader.LIZIZ();
                                        preloaderLIZIZ5.getClass();
                                        C20061913Uw c20061913Uw = new C20061913Uw(preloaderLIZIZ5);
                                        c20061913Uw.LIZIZ = c20061813Uv.LIZIZ;
                                        long j3 = c20061813Uv.LIZLLL;
                                        if (j3 <= 2147483647L) {
                                            i2 = (int) j3;
                                        }
                                        c20061913Uw.LIZ = i2;
                                        c20061913Uw.LIZJ = strArr2;
                                        c20061913Uw.LIZ();
                                    }
                                }
                            } else if (c20061813Uv.LIZLLL <= 0) {
                                Preloader.LIZIZ().LIZLLL(10485759, c20061813Uv.LIZIZ, null, c20061813Uv.LJI, null, false);
                            } else {
                                Preloader preloaderLIZIZ6 = Preloader.LIZIZ();
                                preloaderLIZIZ6.getClass();
                                C20061913Uw c20061913Uw2 = new C20061913Uw(preloaderLIZIZ6);
                                long j4 = c20061813Uv.LIZLLL;
                                if (j4 <= 2147483647L) {
                                    i2 = (int) j4;
                                }
                                c20061913Uw2.LIZ = i2;
                                c20061913Uw2.LIZLLL = c20061813Uv.LJI;
                                c20061913Uw2.LIZ();
                            }
                        }
                        LIZLLL();
                        c20061813Uv.LIZJ = null;
                        c20061813Uv.LIZIZ = null;
                        c20061813Uv.LIZ = -1;
                        c20061813Uv.LJII = null;
                        c20061813Uv.LIZLLL = -1L;
                        c20061813Uv.LJFF = false;
                        ((ArrayBlockingQueue) this.w).offer(c20061813Uv);
                    }
                }
                try {
                    wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.vid184", "com_ss_android_ugc_aweme_video_preload_VideoCachePreloader$PreLoadThread_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public C20061513Us(VideoCachePreloader videoCachePreloader) {
        this.z = videoCachePreloader;
    }

    public final void LJ(int i) {
        C20061813Uv c20061813Uv = (C20061813Uv) ((ArrayBlockingQueue) this.w).poll();
        if (c20061813Uv == null) {
            c20061813Uv = new C20061813Uv();
        }
        c20061813Uv.LIZIZ = null;
        c20061813Uv.LIZ = i;
        c20061813Uv.LIZJ = null;
        c20061813Uv.LJFF = true;
        C20061613Ut c20061613Ut = this.y;
        c20061613Ut.LIZ.post(new RunnableC20061713Uu(c20061613Ut.LIZIZ, c20061813Uv));
    }

    public final C20061813Uv LJII(int i, SimVideoUrlModel simVideoUrlModel, long j) {
        C20061813Uv c20061813Uv = (C20061813Uv) ((ArrayBlockingQueue) this.w).poll();
        if (c20061813Uv == null) {
            c20061813Uv = new C20061813Uv();
        }
        c20061813Uv.LIZ = i;
        c20061813Uv.LJII = simVideoUrlModel;
        c20061813Uv.LIZLLL = j;
        if (simVideoUrlModel != null) {
            c20061813Uv.LJ = (int) simVideoUrlModel.getSize();
        }
        return c20061813Uv;
    }
}
