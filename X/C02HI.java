package X;

import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.02HI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HI {
    public static final TransmitHandler LIZ;

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ScreenShotDetectorHandlerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        if (looper != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looper);
            QmiHandler.setName2(transmitHandler, "ScreenShotDetectorHandlerThread_<clinit>_mHandler");
            LIZ = transmitHandler;
            return;
        }
        throw new IllegalStateException("HandlerThread looper is null!");
    }
}
