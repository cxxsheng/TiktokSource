package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0eXM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096730eXM {
    public final TransmitHandler LIZ;

    public C1096730eXM() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("relax-engine-worker");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "RelaxEngineFactory_<init>_workerHandler");
        this.LIZ = transmitHandler;
    }
}
