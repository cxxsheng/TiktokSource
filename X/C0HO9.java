package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0HO9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HO9 {
    public static C0HO9 LIZLLL;
    public static final int LJ = Runtime.getRuntime().availableProcessors();
    public static final C0HOA LJFF = new C0HOC<Looper>() { // from class: X.0HOA
        @Override // X.C0HOC
        public final Looper LIZ(Object[] objArr) {
            try {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("kite_device");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                return pthreadHandlerThreadV2.getLooper();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.ExecutorManager$1", "c", "java/lang/Exception", ProfileManager.VERSION);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
        }
    };
    public final TransmitThreadPoolExecutor LIZ;
    public final TransmitThreadPoolExecutor LIZIZ;
    public TransmitHandler LIZJ;

    public static C0HO9 LIZ() {
        if (LIZLLL == null) {
            synchronized (C0HO9.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C0HO9();
                }
            }
        }
        return LIZLLL;
    }

    public C0HO9() {
        int i = LJ * 10;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.LIZ = new TransmitThreadPoolExecutor(2, i, 30L, timeUnit, new LinkedBlockingQueue(), new ThreadPoolExecutor.DiscardOldestPolicy());
        this.LIZIZ = new TransmitThreadPoolExecutor(2, i, 30L, timeUnit, new LinkedBlockingQueue(), new ThreadPoolExecutor.DiscardOldestPolicy());
    }
}
