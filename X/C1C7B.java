package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.playerkit.api.IEngineThreadPoolExecutor;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.1C7B, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C7B {
    public static volatile ThreadPoolExecutor LIZ;
    public static final Deque<C1C7A> LIZIZ = new ArrayDeque();
    public static final Deque<C1C7A> LIZJ = new ArrayDeque();
    public static volatile boolean LIZLLL = true;
    public static volatile boolean LJ;

    static {
        ((IEngineThreadPoolExecutor) InjectedConfigManager.getConfig(IEngineThreadPoolExecutor.class, IEngineThreadPoolExecutor.DEF)).init();
    }

    public static void LJFF() {
        if (LIZ == null) {
            synchronized (C1C7B.class) {
                if (LIZ == null) {
                    if (LIZLLL) {
                        C469380IMb.LIZLLL("EngineThreadPool", "mEnableThreadPoolOptimize true");
                        LIZ = new TransmitThreadPoolExecutor(5, 5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(LIZ, true);
                    } else {
                        LIZ = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue());
                    }
                }
            }
        }
    }

    public static void LIZIZ(Runnable runnable) {
        LIZ(runnable, false);
    }

    public static void LJI(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (C1C7B.class) {
            LIZ = threadPoolExecutor;
        }
    }

    public static Future LIZJ(final Runnable runnable) {
        if (LIZ == null) {
            LJFF();
        }
        try {
            StringBuilder sb = new StringBuilder("addExecuteTask,pool size:");
            if (LIZ == null) {
                LJFF();
            }
            sb.append(LIZ.getPoolSize());
            sb.append(", active:");
            sb.append(LIZ.getActiveCount());
            C469380IMb.LIZLLL("EngineThreadPool", sb.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ut.eng6", "aexetaint1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (LIZLLL) {
            return LIZ.submit(runnable);
        }
        synchronized (C1C7B.class) {
            StringBuilder sb2 = new StringBuilder("running:");
            Deque<C1C7A> deque = LIZJ;
            sb2.append(((ArrayDeque) deque).size());
            sb2.append(", ready:");
            Deque<C1C7A> deque2 = LIZIZ;
            sb2.append(((ArrayDeque) deque2).size());
            C469380IMb.LIZLLL("EngineThreadPool", sb2.toString());
            Runnable runnable2 = new Runnable(runnable) { // from class: X.1C7A
                public CallbackRunnable _d_p;
                public final Runnable a;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.run();
                    ThreadPoolExecutor threadPoolExecutor = C1C7B.LIZ;
                    synchronized (C1C7B.class) {
                        Deque<C1C7A> deque3 = C1C7B.LIZJ;
                        ((ArrayDeque) deque3).remove(this);
                        Deque<C1C7A> deque4 = C1C7B.LIZIZ;
                        if (((ArrayDeque) deque4).size() > 0) {
                            Iterator it = ((ArrayDeque) deque4).iterator();
                            if (it.hasNext()) {
                                C1C7A c1c7a = (C1C7A) it.next();
                                it.remove();
                                ((ArrayDeque) deque3).add(c1c7a);
                                C1C7B.LIZ.execute(c1c7a);
                            }
                        }
                    }
                }

                {
                    this.a = runnable;
                }
            };
            if (((ArrayDeque) deque).size() >= 5) {
                ((ArrayDeque) deque2).add(runnable2);
                return null;
            }
            ((ArrayDeque) deque).add(runnable2);
            return LIZ.submit(runnable2);
        }
    }

    public static void LIZLLL(long j, Runnable runnable) {
        if (LJ) {
            LJ(j, runnable);
        } else {
            synchronized (C1C7B.class) {
                LJ(j, runnable);
            }
        }
    }

    public static Future LIZ(Runnable runnable, boolean z) {
        Future futureLIZJ;
        if (!z && PlayerSettingCenter.getEnableCommonThreadForEngine()) {
            ThreadUtil.LIZLLL(runnable);
            return null;
        }
        if (LJ) {
            return LIZJ(runnable);
        }
        synchronized (C1C7B.class) {
            futureLIZJ = LIZJ(runnable);
        }
        return futureLIZJ;
    }

    public static Future LJ(long j, Runnable runnable) throws ExecutionException, InterruptedException, TimeoutException {
        C469380IMb.LIZLLL("EngineThreadPool", "addExecuteTaskSync timeout:" + j);
        Future futureLIZJ = LIZJ(runnable);
        if (futureLIZJ != null) {
            try {
                futureLIZJ.get(j, TimeUnit.MILLISECONDS);
                return futureLIZJ;
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ut.eng6", "aexetasyint1", "java/lang/InterruptedException", ProfileManager.VERSION);
                C469380IMb.LIZJ("EngineThreadPool", "set surface time out");
            }
        }
        return futureLIZJ;
    }
}
