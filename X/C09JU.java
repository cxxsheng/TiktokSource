package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* renamed from: X.09JU, reason: invalid class name */
/* loaded from: classes45.dex */
public class C09JU implements Executor {
    public final TransmitHandler a;

    public C09JU() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QAsyncListDiffer$MainThreadExecutor_<init>_mHandler");
        this.a = transmitHandler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.post(runnable);
    }
}
