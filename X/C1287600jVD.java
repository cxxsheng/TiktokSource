package X;

import android.content.Context;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0jVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287600jVD {
    public static PthreadHandlerThreadV2 LIZ;
    public static HandlerC1287590jVC LIZIZ;
    public static InterfaceC1287640jVH LIZJ;
    public static int LIZLLL;

    static {
        new AtomicInteger(0);
    }

    public static void LIZ(Context context, C1287580jVB c1287580jVB, int i) {
        if (LIZ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Thor-Handler-Thread");
            LIZ = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(LIZ.getLooper()) { // from class: X.0jVC
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message message) {
                    InterfaceC1287640jVH interfaceC1287640jVH = C1287600jVD.LIZJ;
                    if (interfaceC1287640jVH == null) {
                        return;
                    }
                    int i2 = message.what;
                    Context context2 = (Context) message.obj;
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.thor.Thor$ThorHandler", "com_ss_thor_Thor$ThorHandler_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 == 5) {
                                        float fLIZJ = C20161313ns.LIZJ(context2);
                                        C20161313ns.LIZLLL(context2);
                                        ((C1287580jVB) interfaceC1287640jVH).LIZ(fLIZJ, C20161313ns.LIZIZ(context2));
                                    }
                                    sendMessageDelayed(obtainMessage(i2, context2), C1287600jVD.LIZLLL);
                                }
                                float fLIZJ2 = C20161313ns.LIZJ(context2);
                                C20161313ns.LIZLLL(context2);
                                ((C1287580jVB) interfaceC1287640jVH).LIZ(fLIZJ2, -1L);
                            } else {
                                ((C1287580jVB) interfaceC1287640jVH).LIZ(-1.0f, C20161313ns.LIZIZ(context2));
                            }
                        } else {
                            C20161313ns.LIZLLL(context2);
                            ((C1287580jVB) interfaceC1287640jVH).LIZ(-1.0f, -1L);
                        }
                    } else {
                        ((C1287580jVB) interfaceC1287640jVH).LIZ(C20161313ns.LIZJ(context2), -1L);
                    }
                    sendMessageDelayed(obtainMessage(i2, context2), C1287600jVD.LIZLLL);
                }
            };
            QmiHandler.setName2(transmitHandler, "Thor_start_thorHandler");
            LIZIZ = (HandlerC1287590jVC) transmitHandler;
            LIZJ = c1287580jVB;
            c1287580jVB.LIZ.LJIIJ();
            LIZLLL = i;
        }
        HandlerC1287590jVC handlerC1287590jVC = LIZIZ;
        handlerC1287590jVC.sendMessage(handlerC1287590jVC.obtainMessage(5, context));
    }
}
