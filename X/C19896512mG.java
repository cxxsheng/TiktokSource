package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.12mG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19896512mG {
    public final synchronized void LIZ(final Runnable runnable) {
        Task.callInBackground(new Callable() { // from class: X.12mF
            @Override // java.util.concurrent.Callable
            public final Object call() {
                runnable.run();
                return Unit.INSTANCE;
            }
        });
    }

    public final synchronized void LIZIZ(long j, final Runnable runnable) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Settings$Companion$settingsExecutor$1_schedule");
        transmitHandler.postDelayed(new Runnable() { // from class: X.12mH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ(runnable);
            }
        }, j);
    }
}
