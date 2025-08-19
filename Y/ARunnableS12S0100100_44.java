package Y;

import X.C18ZD;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;

/* loaded from: classes40.dex */
public class ARunnableS12S0100100_44 implements Runnable {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS12S0100100_44 aRunnableS12S0100100_44) {
        ((C18ZD) aRunnableS12S0100100_44.l0).LJIJ(aRunnableS12S0100100_44.j1);
    }

    public static final void run$1(ARunnableS12S0100100_44 aRunnableS12S0100100_44) {
        final C18ZD c18zd = (C18ZD) aRunnableS12S0100100_44.l0;
        long jMin = Math.min(c18zd.s.LJJIZ(), aRunnableS12S0100100_44.j1);
        PthreadTimer pthreadTimer = c18zd.y;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        c18zd.p = jMin;
        int i = (int) (jMin / 1000);
        c18zd.x = i;
        c18zd.l.setText(c18zd.LJIILLIIL(i));
        QmiHandler.removeMessages2(c18zd.u, 1);
        c18zd.u.sendEmptyMessageDelayed(1, c18zd.p);
        c18zd.y = null;
        PthreadTimer pthreadTimer2 = new PthreadTimer("DASplashView2");
        c18zd.y = pthreadTimer2;
        pthreadTimer2.scheduleAtFixedRate(new TransmitTimerTask() { // from class: X.18ZL
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    Message messageObtainMessage = c18zd.u.obtainMessage();
                    messageObtainMessage.what = 2;
                    c18zd.u.sendMessage(messageObtainMessage);
                } finally {
                    StackCarrier.restore(this);
                }
            }
        }, (c18zd.p % 1000) + 1000, 1000L);
    }

    public ARunnableS12S0100100_44(C18ZD c18zd, long j, int i) {
        this.$t = i;
        this.l0 = c18zd;
        this.j1 = j;
    }
}
