package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ITX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ITX {
    public final TransmitHandler LIZ;

    public C0ITX() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("com.bytedance.pythia.scheduler");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "PythiaScheduler_<init>_backHandler");
        this.LIZ = transmitHandler;
    }

    public static void LIZ(C0ITX c0itx, Runnable runnable) {
        c0itx.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        c0itx.LIZ.postDelayed(runnable, 0L);
    }
}
