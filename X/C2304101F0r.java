package X;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.depend.IExecutorDepend;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.thread.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304101F0r implements BtmThreadExecutor {
    public static ExecutorService LIZ;
    public static ExecutorService LIZIZ;
    public static ScheduledExecutorService LIZJ;
    public static ExecutorService LIZLLL;
    public static final C2304101F0r LJ = new C2304101F0r();

    public static ScheduledExecutorService LIZ() {
        ScheduledExecutorService scheduledExecutor;
        if (LIZJ == null) {
            synchronized (C2304101F0r.class) {
                if (LIZJ == null && !BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIILJJIL()) {
                    IExecutorDepend executorDepend = BtmHostDependManager.INSTANCE.getExecutorDepend();
                    if (executorDepend != null) {
                        scheduledExecutor = executorDepend.getScheduledExecutor();
                    } else {
                        scheduledExecutor = null;
                    }
                    LIZJ = scheduledExecutor;
                }
                if (LIZJ == null) {
                    LIZJ = new TransmitScheduledThreadPoolExecutor(3, new ThreadFactoryC435080Gv1("ScheduledThreadPool"));
                }
            }
        }
        ScheduledExecutorService scheduledExecutorService = LIZJ;
        if (scheduledExecutorService == null) {
            Intrinsics.throwNpe();
        }
        return scheduledExecutorService;
    }

    public static void LIZIZ(Runnable runnable) {
        ExecutorService serialExecutor;
        if (LIZLLL == null) {
            synchronized (C2304101F0r.class) {
                if (LIZLLL == null && !BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIILJJIL()) {
                    IExecutorDepend executorDepend = BtmHostDependManager.INSTANCE.getExecutorDepend();
                    if (executorDepend != null) {
                        serialExecutor = executorDepend.getSerialExecutor();
                    } else {
                        serialExecutor = null;
                    }
                    LIZLLL = serialExecutor;
                }
                if (LIZLLL == null) {
                    LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
            }
        }
        ExecutorService executorService = LIZLLL;
        if (executorService == null) {
            Intrinsics.throwNpe();
        }
        executorService.execute(runnable);
    }

    @Override // com.bytedance.android.btm.api.BtmThreadExecutor
    public final void submitScheduledTask(Runnable runnable, long j) {
        try {
            LIZ().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.thr2.BtmThreadPoolExecutor", "submitScheduledTask", "java/lang/Throwable", ProfileManager.VERSION);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "BtmThreadPoolExecutor#submitScheduledTask", null, th, false, 20, null);
        }
    }

    @Override // com.bytedance.android.btm.api.BtmThreadExecutor
    public final void submitCPUTask(Runnable runnable, boolean z) {
        ExecutorService cPUExecutor;
        if (runnable == null) {
            return;
        }
        if (z && !ThreadUtils.LIZIZ()) {
            runnable.run();
            return;
        }
        if (LIZ == null) {
            synchronized (C2304101F0r.class) {
                if (LIZ == null && !BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIILJJIL()) {
                    IExecutorDepend executorDepend = BtmHostDependManager.INSTANCE.getExecutorDepend();
                    if (executorDepend != null) {
                        cPUExecutor = executorDepend.getCPUExecutor();
                    } else {
                        cPUExecutor = null;
                    }
                    LIZ = cPUExecutor;
                }
                if (LIZ == null) {
                    LIZ = new TransmitThreadPoolExecutor(3, 3, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC435080Gv1("CPUThreadPool"));
                }
            }
        }
        ExecutorService executorService = LIZ;
        if (executorService == null) {
            Intrinsics.throwNpe();
        }
        executorService.execute(runnable);
    }

    @Override // com.bytedance.android.btm.api.BtmThreadExecutor
    public final void submitIOTask(Runnable runnable, boolean z) {
        ExecutorService iOExecutor;
        if (runnable == null) {
            return;
        }
        if (z && !ThreadUtils.LIZIZ()) {
            runnable.run();
            return;
        }
        if (LIZIZ == null) {
            synchronized (C2304101F0r.class) {
                if (LIZIZ == null && !BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIILJJIL()) {
                    IExecutorDepend executorDepend = BtmHostDependManager.INSTANCE.getExecutorDepend();
                    if (executorDepend != null) {
                        iOExecutor = executorDepend.getIOExecutor();
                    } else {
                        iOExecutor = null;
                    }
                    LIZIZ = iOExecutor;
                }
                if (LIZIZ == null) {
                    LIZIZ = new TransmitThreadPoolExecutor(3, 3, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC435080Gv1("IOThreadPool"));
                }
            }
        }
        ExecutorService executorService = LIZIZ;
        if (executorService == null) {
            Intrinsics.throwNpe();
        }
        executorService.execute(runnable);
    }
}
