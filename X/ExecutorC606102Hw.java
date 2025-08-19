package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC606102Hw implements Executor {
    public final TransmitHandler a;

    public ExecutorC606102Hw() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RifleAdExecutors$MainExecutor_<init>_mainHandler");
        this.a = transmitHandler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (runnable != null) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                runnable.run();
            } else {
                this.a.postDelayed(runnable, Math.max(-1L, 0L));
            }
        }
    }
}
