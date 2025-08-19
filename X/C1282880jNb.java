package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0jNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1282880jNb {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final TransmitHandler LIZLLL;

    public C1282880jNb(int i) {
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZJ = -1;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("cpu_ab");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "CpuFactorLogger$CpuDeterioration_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        if (i > 0) {
            this.LIZJ = -1;
            this.LIZIZ = i % 100;
            this.LIZ = i / 100;
        }
    }
}
