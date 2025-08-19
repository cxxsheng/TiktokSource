package X;

import android.os.Process;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0ggu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179530ggu {
    public static final TransmitHandler LIZ;
    public static final C800180VKj LIZIZ;

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AsyncInflateHandler");
        LIZIZ = new C800180VKj();
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AsyncInflateExecutor_<clinit>_INFLATE_HANDLER");
        LIZ = transmitHandler;
        Process.setThreadPriority(pthreadHandlerThreadV2.getThreadId(), -20);
    }
}
