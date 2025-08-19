package X;

import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0OWF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OWF implements C0ISV {
    public boolean a;
    public boolean b;
    public final C0ISU c;
    public final TickListener d;

    public final synchronized boolean LIZIZ() {
        return this.b;
    }

    public final synchronized void LIZ() {
        this.a = true;
        this.b = false;
        QmiHandler.removeMessages2(this.c, 1);
    }

    public final synchronized void LIZJ() {
        this.a = false;
        this.b = true;
        C0ISU c0isu = this.c;
        c0isu.sendMessage(c0isu.obtainMessage(1));
    }

    public C0OWF(TickListener tickListener) {
        C0ISU c0isu = new C0ISU(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(c0isu, "TickClock_<init>_mHandler");
        this.c = c0isu;
        this.d = tickListener;
    }

    @Override // X.C0ISV
    public final void handleMsg(Message message) {
        synchronized (this) {
            if (!this.a) {
                TransmitHandler transmitHandler = C0OP7.LIZ;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                TickListener tickListener = this.d;
                if (tickListener != null) {
                    tickListener.onTick(jElapsedRealtime);
                }
                long jElapsedRealtime2 = 1000 - (SystemClock.elapsedRealtime() - jElapsedRealtime);
                while (jElapsedRealtime2 < 0) {
                    jElapsedRealtime2 += 1000;
                }
                C0ISU c0isu = this.c;
                c0isu.sendMessageDelayed(c0isu.obtainMessage(1), jElapsedRealtime2);
            }
        }
    }
}
