package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0yhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1871620yhB {
    public final long LIZ;
    public final long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public final HandlerC1871630yhC LJ;

    public abstract void LIZIZ();

    public abstract void LIZJ(long j);

    public final synchronized void LIZ() {
        this.LIZLLL = true;
        QmiHandler.removeMessages2(this.LJ, 1);
    }

    public AbstractC1871620yhB(long j, long j2) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0yhC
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
                    AbstractC1871620yhB abstractC1871620yhB = this.r;
                    if (abstractC1871620yhB.LIZLLL) {
                        return;
                    }
                    long jElapsedRealtime = abstractC1871620yhB.LIZJ - SystemClock.elapsedRealtime();
                    long j3 = 0;
                    if (jElapsedRealtime <= 0) {
                        this.r.LIZIZ();
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        this.r.LIZJ(jElapsedRealtime);
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        long j4 = this.r.LIZIZ;
                        if (jElapsedRealtime < j4) {
                            long j5 = jElapsedRealtime - jElapsedRealtime3;
                            if (j5 >= 0) {
                                j3 = j5;
                            }
                        } else {
                            long j6 = j4 - jElapsedRealtime3;
                            while (j6 < 0) {
                                j6 += this.r.LIZIZ;
                            }
                            j3 = j6;
                        }
                        sendMessageDelayed(obtainMessage(1), j3);
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CountDownTimer_<init>_mHandler");
        this.LJ = (HandlerC1871630yhC) transmitHandler;
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
