package Y;

import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ad.splash.core.ui.interact.SplashAdInteractView;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ARunnableS0S0100200_44 implements Runnable {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    public static final void run$1(ARunnableS0S0100200_44 aRunnableS0S0100200_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorAdCacheExpired((BaseAd) aRunnableS0S0100200_44.l0, aRunnableS0S0100200_44.j1, aRunnableS0S0100200_44.j2);
    }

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

    public static final void run$0(ARunnableS0S0100200_44 aRunnableS0S0100200_44) {
        final SplashAdInteractView this$0 = (SplashAdInteractView) aRunnableS0S0100200_44.l0;
        long j = aRunnableS0S0100200_44.j1;
        long j2 = aRunnableS0S0100200_44.j2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        long jMin = Math.min(j, j2);
        if (jMin != 0) {
            PthreadTimer pthreadTimer = this$0.c;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            this$0.f = jMin;
            int i = (int) (jMin / 1000);
            this$0.e = i;
            this$0.o.setText(this$0.LIZJ(i));
            QmiHandler.removeMessages2(this$0.d, 1);
            this$0.d.sendEmptyMessageDelayed(1, this$0.f);
            this$0.c = null;
            PthreadTimer pthreadTimer2 = new PthreadTimer("SplashAdInteractView");
            pthreadTimer2.scheduleAtFixedRate(new TransmitTimerTask() { // from class: X.18ZK
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        Message messageObtainMessage = this$0.d.obtainMessage();
                        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mHandler.obtainMessage()");
                        messageObtainMessage.what = 2;
                        this$0.d.sendMessage(messageObtainMessage);
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, (this$0.f % 1000) + 1000, 1000L);
            this$0.c = pthreadTimer2;
            return;
        }
        this$0.getClass();
    }

    public ARunnableS0S0100200_44(Object obj, long j, long j2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
        this.j2 = j2;
    }
}
