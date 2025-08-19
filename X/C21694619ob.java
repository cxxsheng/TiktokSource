package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21694619ob {
    public static final TransmitHandler LIZ;

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AccelerateWorkThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AcceleratedWorker_<clinit>_workHandler");
        LIZ = transmitHandler;
    }

    public static void LIZ(AbstractRunnableC2272891Dr2 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (C1126204Lx.LIZ.getValue().booleanValue()) {
            provider.getClass();
            LIZ.post(provider);
        }
    }
}
