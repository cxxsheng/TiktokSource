package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.13Ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20061613Ut {
    public final TransmitHandler LIZ;
    public final C20061513Us LIZIZ;

    public C20061613Ut(C20061513Us c20061513Us) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("preload-schedule-thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "VideoCachePreloader$PreloadHandler_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = c20061513Us;
    }
}
