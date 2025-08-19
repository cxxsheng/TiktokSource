package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* renamed from: X.0H1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438670H1y {
    public static final C438670H1y LIZIZ = new C438670H1y();
    public static final int LIZJ;
    public static final int LIZLLL;
    public final C03DT LIZ = new Executor() { // from class: X.03DT
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AndroidExecutors$UIThreadExecutor_execute");
            transmitHandler.post(runnable);
        }
    };

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        LIZJ = iAvailableProcessors + 1;
        LIZLLL = (iAvailableProcessors * 2) + 1;
    }
}
