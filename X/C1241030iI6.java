package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0iI6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241030iI6 {
    public static volatile C1241030iI6 LIZLLL;
    public final TransmitHandler LIZ;
    public final PthreadHandlerThreadV2 LIZIZ;
    public final HandlerC1234450i7U LIZJ;

    public static C1241030iI6 LIZ() {
        if (LIZLLL == null) {
            synchronized (C1241030iI6.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1241030iI6();
                }
            }
        }
        return LIZLLL;
    }

    public C1241030iI6() throws InterruptedException {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "c_<init>_a");
        this.LIZ = transmitHandler;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SDK Looper Thread");
        this.LIZIZ = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        while (this.LIZIZ.getLooper() == null) {
            try {
                this.LIZIZ.wait();
            } catch (InterruptedException e) {
                e.getMessage();
                int i = C1278940jHF.LIZ;
            }
        }
        final Looper looper = this.LIZIZ.getLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looper) { // from class: X.0i7U
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    try {
                        super.handleMessage(message);
                    } catch (Throwable th) {
                        th.getMessage();
                        int i2 = C1278940jHF.LIZ;
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler2, "c_<init>_c");
        this.LIZJ = (HandlerC1234450i7U) transmitHandler2;
    }
}
