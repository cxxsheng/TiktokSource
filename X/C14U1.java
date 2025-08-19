package X;

import Y.ARunnableS377S0100000_41;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.14U1, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14U1 {
    public final PthreadHandlerThreadV2 LIZ;
    public final TransmitHandler LIZIZ;

    public C14U1() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PublishCommandExecutor");
        this.LIZ = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "PublishCommandExecutor_<init>_mHandler");
        this.LIZIZ = transmitHandler;
    }

    public final void LIZ(C14U2 c14u2) throws InterruptedException {
        if (ThreadMethodProxy.isAlive(this.LIZ)) {
            this.LIZIZ.post(new ARunnableS377S0100000_41(c14u2, 10));
            return;
        }
        throw new InterruptedException("PublishCommandExecutor has quit");
    }
}
