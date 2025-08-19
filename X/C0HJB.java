package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HJB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJB {
    public static final TransmitHandler LIZ;
    public static final TransmitHandler LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final TransmitHandler LIZLLL;
    public static final long LJ;
    public static final ScheduledExecutorService LJFF;
    public static final ScheduledExecutorService LJI;
    public static final ExecutorService LJII;
    public static final ExecutorService LJIIIIZZ;
    public static final boolean LJIIIZ;

    static {
        boolean z = C721202kx.LJIJ;
        LJIIIZ = z;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        Thread looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        Intrinsics.checkExpressionValueIsNotNull(looperThread, "Looper.getMainLooper().thread");
        LJ = looperThread.getId();
        if (z) {
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
            Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor, "Executors.newSingleThreadScheduledExecutor()");
            LJFF = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor;
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
            Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor2, "Executors.newSingleThreadScheduledExecutor()");
            LJI = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor2;
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
            LJII = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor2, "Executors.newSingleThreadExecutor()");
            LJIIIIZZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor2;
            return;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("RulerMainBackThread");
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("RulerBackThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        ThreadMethodProxy.start(pthreadHandlerThreadV22);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AsyncExecutor_<clinit>_mainHandler");
        LIZ = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
        QmiHandler.setName2(transmitHandler2, "AsyncExecutor_<clinit>_backHandler");
        LIZIZ = transmitHandler2;
        PthreadHandlerThreadV2 pthreadHandlerThreadV23 = new PthreadHandlerThreadV2("RulerLogThread");
        PthreadHandlerThreadV2 pthreadHandlerThreadV24 = new PthreadHandlerThreadV2("RulerMainLogThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV23);
        ThreadMethodProxy.start(pthreadHandlerThreadV24);
        TransmitHandler transmitHandler3 = new TransmitHandler(pthreadHandlerThreadV23.getLooper());
        QmiHandler.setName2(transmitHandler3, "AsyncExecutor_<clinit>_logHandler");
        LIZJ = transmitHandler3;
        TransmitHandler transmitHandler4 = new TransmitHandler(pthreadHandlerThreadV24.getLooper());
        QmiHandler.setName2(transmitHandler4, "AsyncExecutor_<clinit>_mainLogHandler");
        LIZLLL = transmitHandler4;
    }

    public static void LIZIZ(Function0 function0) {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        if (threadCurrentThread.getId() == LJ) {
            if (LJIIIZ) {
                ExecutorService executorService = LJII;
                if (executorService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("executorForMainLog");
                }
                executorService.execute(new RunnableC2011507na(function0));
                return;
            }
            TransmitHandler transmitHandler = LIZLLL;
            if (transmitHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainLogHandler");
            }
            transmitHandler.post(new RunnableC2011507na(function0));
            return;
        }
        if (LJIIIZ) {
            ExecutorService executorService2 = LJIIIIZZ;
            if (executorService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executorForLog");
            }
            executorService2.execute(new RunnableC2011507na(function0));
            return;
        }
        TransmitHandler transmitHandler2 = LIZJ;
        if (transmitHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logHandler");
        }
        transmitHandler2.post(new RunnableC2011507na(function0));
    }

    public static void LIZ(long j, Function0 function0) {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        if (threadCurrentThread.getId() == LJ) {
            if (LJIIIZ) {
                ScheduledExecutorService scheduledExecutorService = LJFF;
                if (scheduledExecutorService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("executorForMain");
                }
                scheduledExecutorService.schedule(new RunnableC2011507na(function0), j, TimeUnit.MILLISECONDS);
                return;
            }
            TransmitHandler transmitHandler = LIZ;
            if (transmitHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainHandler");
            }
            transmitHandler.postDelayed(new RunnableC2011507na(function0), j);
            return;
        }
        if (LJIIIZ) {
            ScheduledExecutorService scheduledExecutorService2 = LJI;
            if (scheduledExecutorService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executorForBack");
            }
            scheduledExecutorService2.schedule(new RunnableC2011507na(function0), j, TimeUnit.MILLISECONDS);
            return;
        }
        TransmitHandler transmitHandler2 = LIZIZ;
        if (transmitHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backHandler");
        }
        transmitHandler2.postDelayed(new RunnableC2011507na(function0), j);
    }
}
