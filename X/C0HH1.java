package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0HH1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HH1 {
    public static final int LIZ = Runtime.getRuntime().availableProcessors();
    public static final C0HH2 LIZIZ = new AbstractC442360HGd<Executor>() { // from class: X.0HH2
        @Override // X.AbstractC442360HGd
        public final Executor LIZ(Object[] objArr) {
            int i = C0HH1.LIZ;
            return new TransmitThreadPoolExecutor((int) (i * 0.5d), i * 20, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
        }
    };
    public static final C0HH0 LIZJ = new AbstractC442360HGd<ExecutorService>() { // from class: X.0HH0
        @Override // X.AbstractC442360HGd
        public final ExecutorService LIZ(Object[] objArr) {
            int i = C0HH1.LIZ;
            return new TransmitThreadPoolExecutor((int) (i * 0.5d), i * 20, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
        }
    };
    public static final C0HH3 LIZLLL = new AbstractC442360HGd<ExecutorService>() { // from class: X.0HH3
        @Override // X.AbstractC442360HGd
        public final ExecutorService LIZ(Object[] objArr) {
            int i = C0HH1.LIZ;
            return new TransmitThreadPoolExecutor((int) (i * 0.5d), i * 20, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
        }
    };
    public static final C0HH4 LJ = new AbstractC442360HGd<ExecutorService>() { // from class: X.0HH4
        @Override // X.AbstractC442360HGd
        public final ExecutorService LIZ(Object[] objArr) {
            int i = C0HH1.LIZ;
            return new TransmitThreadPoolExecutor((int) (i * 0.5d), i * 10, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
        }
    };
    public static final C442570HGy LJFF = new AbstractC442360HGd<Looper>() { // from class: X.0HGy
        @Override // X.AbstractC442360HGd
        public final Looper LIZ(Object[] objArr) {
            try {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("applog_device_register");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                return pthreadHandlerThreadV2.getLooper();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.exe.ExecutorUtil$5", "c", "java/lang/Exception", ProfileManager.VERSION);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
        }
    };
    public static final C442580HGz LJI = new AbstractC442360HGd<Handler>() { // from class: X.0HGz
        @Override // X.AbstractC442360HGd
        public final Handler LIZ(Object[] objArr) {
            TransmitHandler transmitHandler = new TransmitHandler(C0HH1.LJFF.LIZIZ(new Object[0]));
            QmiHandler.setName2(transmitHandler, "ExecutorUtil$6_create");
            return transmitHandler;
        }
    };
}
