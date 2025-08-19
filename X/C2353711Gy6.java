package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;

/* renamed from: X.1Gy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2353711Gy6 {
    public static final HandlerC2353701Gy5 LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.1Gy5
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
                C2353731Gy8 c2353731Gy8 = (C2353731Gy8) message.obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        AnimaXLog.LIZ("CleanupReference", String.format("Bad message=%d", Integer.valueOf(i)));
                    } else {
                        c2353731Gy8.LIZIZ(C2353731Gy8.LJ);
                    }
                } else {
                    ((HashSet) C2353731Gy8.LJ).add(c2353731Gy8);
                }
                synchronized (C2353731Gy8.LIZLLL) {
                    while (true) {
                        C2353731Gy8 c2353731Gy82 = (C2353731Gy8) C2353731Gy8.LIZJ.poll();
                        if (c2353731Gy82 != null) {
                            if (!c2353731Gy82.LIZ) {
                                C2353731Gy8.LJI.offer(c2353731Gy82);
                            } else {
                                c2353731Gy82.LIZIZ(C2353731Gy8.LJ);
                            }
                        } else {
                            C2353731Gy8.LIZLLL.notifyAll();
                        }
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CleanupReference$LazyHolder_<clinit>_sHandler");
        LIZ = (HandlerC2353701Gy5) transmitHandler;
    }
}
