package X;

import com.bytedance.platform.thread.PlatformHandlerThread;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;

/* renamed from: X.0Gvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435450Gvc {
    public static final /* synthetic */ int LIZ = 0;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(PlatformHandlerThread.getNewHandlerThread("pool-monitor").getLooper());
        QmiHandler.setName2(transmitHandler, "ThreadMonitor_<clinit>");
        HandlerHub.createHandler(transmitHandler);
    }
}
