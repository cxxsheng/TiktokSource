package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* renamed from: X.0Uhf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class ExecutorC783520Uhf implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TaskExecutor$UIThreadExecutor_execute");
        transmitHandler.post(runnable);
    }
}
