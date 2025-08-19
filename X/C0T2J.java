package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T2J, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T2J {
    public final long LIZ;
    public final TransmitHandler LIZIZ;
    public final C0T2N LIZJ;
    public final AtomicBoolean LIZLLL;

    public final void LIZ() {
        if (!this.LIZLLL.compareAndSet(false, true)) {
            return;
        }
        this.LIZIZ.postDelayed(this.LIZJ, this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0T2N] */
    public C0T2J(final Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = 100L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RegularTaskQueue_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new Runnable() { // from class: X.0T2N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL.set(false);
                task.invoke();
            }
        };
        this.LIZLLL = new AtomicBoolean();
    }
}
