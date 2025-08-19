package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1ATm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2184191ATm {
    public long LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public final HandlerC2184201ATn LIZLLL;

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public final synchronized void LIZ() {
        QmiHandler.removeMessages2(this.LIZLLL, 1);
        this.LIZJ = true;
    }

    public AbstractC2184191ATm() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1ATn
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI();
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI() {
                synchronized (this.r) {
                    AbstractC2184191ATm abstractC2184191ATm = this.r;
                    if (abstractC2184191ATm.LIZJ) {
                        return;
                    }
                    long currentTime = abstractC2184191ATm.LIZ - TimeManager.INSTANCE.getCurrentTime();
                    long j = 0;
                    if (currentTime <= 0) {
                        this.r.LIZIZ();
                    } else {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        this.r.LIZJ();
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        long j2 = this.r.LIZIZ;
                        if (currentTime < j2) {
                            long j3 = currentTime - jElapsedRealtime2;
                            if (j3 >= 0) {
                                j = j3;
                            }
                        } else {
                            long j4 = j2 - jElapsedRealtime2;
                            while (j4 < 0) {
                                j4 += this.r.LIZIZ;
                            }
                            j = j4;
                        }
                        sendMessageDelayed(obtainMessage(1), j);
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CountDownServerTimer_<init>_mHandler");
        this.LIZLLL = (HandlerC2184201ATn) transmitHandler;
    }

    public final synchronized void LIZLLL() {
        this.LIZJ = false;
        if (this.LIZ - TimeManager.INSTANCE.getCurrentTime() <= 0) {
            LIZIZ();
        } else {
            HandlerC2184201ATn handlerC2184201ATn = this.LIZLLL;
            handlerC2184201ATn.sendMessage(handlerC2184201ATn.obtainMessage(1));
        }
    }
}
