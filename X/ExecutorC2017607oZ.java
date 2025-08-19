package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* renamed from: X.07oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class ExecutorC2017607oZ implements Executor {
    public static final ExecutorC2017607oZ b = new ExecutorC2017607oZ();
    public final TransmitHandler a;

    public ExecutorC2017607oZ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainThreadExecutor_<init>_handler");
        this.a = transmitHandler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.post(runnable);
    }
}
