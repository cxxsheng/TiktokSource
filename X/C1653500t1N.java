package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0t1N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653500t1N {
    public static int LIZ;
    public static boolean LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static final HandlerC1653510t1O LJFF;

    static {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.0t1O
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    int i = message.what;
                    if (i != 1000) {
                        if (i == 1001) {
                            QmiHandler.removeMessages2(C1653500t1N.LJFF, 1000);
                        }
                    } else {
                        HandlerC1653510t1O handlerC1653510t1O = C1653500t1N.LJFF;
                        QmiHandler.removeMessages2(handlerC1653510t1O, 1000);
                        int i2 = C1653500t1N.LIZ + 1;
                        C1653500t1N.LIZ = i2;
                        if (i2 <= C1653500t1N.LIZLLL) {
                            C1653500t1N.LIZ(C1653500t1N.LJ);
                            handlerC1653510t1O.sendEmptyMessageDelayed(1000, C1653500t1N.LIZJ);
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CatonSimulate_<clinit>_mHandler");
        LJFF = (HandlerC1653510t1O) transmitHandler;
    }

    public static void LIZ(int i) {
        try {
            Thread.sleep(i);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.cat9", "sincat5", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
