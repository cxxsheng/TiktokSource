package X;

import Y.ARunnableS347S0100000_11;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ITZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ITZ implements InterfaceC471220ITd {
    public final TransmitHandler LIZ;

    @Override // X.InterfaceC471220ITd
    public final boolean LIZIZ(ARunnableS347S0100000_11 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return this.LIZ.post(runnable);
    }

    @Override // X.InterfaceC471220ITd
    public final boolean LIZ(ARunnableS347S0100000_11 runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return this.LIZ.postDelayed(runnable, j);
    }

    public C0ITZ(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(name, i);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "SerialQueueAdapter_<init>_handler");
        this.LIZ = transmitHandler;
    }
}
