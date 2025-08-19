package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19BE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19BE {
    public final int LIZ;
    public final long LIZIZ;
    public final Function1<Function1<? super Boolean, Unit>, Unit> LIZJ;
    public final PthreadHandlerThreadV2 LIZLLL;
    public final TransmitHandler LJ;
    public int LJFF;

    public C19BE(Function1 asyncTask, int i, long j) {
        Intrinsics.checkNotNullParameter(asyncTask, "asyncTask");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = asyncTask;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AdAsyncRetryThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.LIZLLL = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "RetryTaskWorker_<init>_handler");
        this.LJ = transmitHandler;
    }
}
