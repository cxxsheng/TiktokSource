package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0H8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440490H8y {
    public static volatile PthreadHandlerThreadV2 LIZ;
    public static volatile QmiHandler LIZIZ;
    public static volatile PthreadHandlerThreadV2 LIZJ;
    public static volatile QmiHandler LIZLLL;
    public static volatile PthreadHandlerThreadV2 LJ;
    public static volatile QmiHandler LJFF;

    public static Handler LIZ() {
        if (LIZLLL == null) {
            LIZLLL = new QmiHandler(LIZJ.getLooper(), "HandlerThreadUtil_getCollectorThreadHandler_sCollectorHandler");
        }
        return LIZLLL;
    }

    public static Handler LIZIZ() {
        if (LIZIZ == null) {
            LIZIZ = new QmiHandler(LIZ.getLooper(), "HandlerThreadUtil_getDefaultThreadHandler_sDefaultHandler");
        }
        return LIZIZ;
    }

    public static Handler LIZJ() {
        if (LJFF == null) {
            LJFF = new QmiHandler(LJ.getLooper(), "HandlerThreadUtil_getExpMapThreadHandler_sExpMapHandler");
        }
        return LJFF;
    }

    public static void LIZLLL() {
        if (LIZJ == null) {
            synchronized (C440490H8y.class) {
                if (LIZJ == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("jarvis-collector-thread");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    LIZJ = pthreadHandlerThreadV2;
                }
            }
        }
    }

    public static void LJ() {
        if (LJ == null) {
            synchronized (C440490H8y.class) {
                if (LJ == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("jarvis-exp-map-thread");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    LJ = pthreadHandlerThreadV2;
                }
            }
        }
    }
}
