package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;

/* renamed from: X.0H2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ExecutorC438800H2l implements Executor {
    public final TransmitHandler a;

    public ExecutorC438800H2l() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UIThreadExecutor_<init>_mHandler");
        this.a = transmitHandler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.a.getLooper())) {
            runnable.run();
        } else {
            this.a.post(runnable);
        }
    }
}
