package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;

/* renamed from: X.19um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21732919um {
    public static final HandlerC21732819ul LIZ;

    static {
        TransmitHandler transmitHandler;
        synchronized (C21733019un.LIZ) {
            if (C21733019un.LIZIZ == null) {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "TTAdblockThreadUtil_getMainThreadHandler_sMainThreadHandler");
                C21733019un.LIZIZ = transmitHandler2;
            }
            transmitHandler = C21733019un.LIZIZ;
        }
        TransmitHandler transmitHandler3 = new TransmitHandler(transmitHandler.getLooper()) { // from class: X.19ul
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public static void LJI(Message message) {
                C21732619uj c21732619uj = (C21732619uj) message.obj;
                int i = message.what;
                if (i != 1) {
                    if (i == 2) {
                        c21732619uj.getClass();
                        ((HashSet) C21732619uj.LIZLLL).remove(c21732619uj);
                        Runnable runnable = c21732619uj.LIZ;
                        c21732619uj.LIZ = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                        c21732619uj.clear();
                    }
                } else {
                    ((HashSet) C21732619uj.LIZLLL).add(c21732619uj);
                }
                synchronized (C21732619uj.LIZJ) {
                    while (true) {
                        C21732619uj c21732619uj2 = (C21732619uj) C21732619uj.LIZIZ.poll();
                        if (c21732619uj2 != null) {
                            ((HashSet) C21732619uj.LIZLLL).remove(c21732619uj2);
                            Runnable runnable2 = c21732619uj2.LIZ;
                            c21732619uj2.LIZ = null;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                            c21732619uj2.clear();
                        } else {
                            C21732619uj.LIZJ.notifyAll();
                        }
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler3, "TTCleanupReference$LazyHolder_<clinit>_sHandler");
        LIZ = (HandlerC21732819ul) transmitHandler3;
    }
}
