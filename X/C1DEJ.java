package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEJ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEJ implements C1DEN {
    public Runnable LIZ;
    public final TransmitHandler LIZIZ;

    @Override // X.C1DEN
    public final boolean LIZ() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    public C1DEJ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PadIconModifyDelayTaskHandler_<init>_delayHandler");
        this.LIZIZ = transmitHandler;
    }

    @Override // X.C1DEN
    public final void startTask() {
        C1DEI callback = C1DEI.a;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        final long jLIZLLL = PadIconModifyExperiment.LIZLLL().LIZLLL() * 1000;
        final long jUptimeMillis = SystemClock.uptimeMillis();
        this.LIZIZ.postDelayed(new Runnable() { // from class: X.1DEL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (SystemClock.uptimeMillis() - jUptimeMillis > jLIZLLL + 3000) {
                    final C1DEJ c1dej = this;
                    c1dej.LIZIZ.post(new Runnable() { // from class: X.1DEK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!ActivityStack.isAppBackGround()) {
                                C1DEH.a.getClass();
                                C603902Ha.LIZ("background_not_execute", C1DEH.LIZLLL());
                            }
                            Runnable runnable = c1dej.LIZ;
                            if (runnable != null) {
                                runnable.run();
                            }
                            C1DEJ c1dej2 = c1dej;
                            c1dej2.LIZ = null;
                            QmiHandler.removeCallbacksAndMessages2(c1dej2.LIZIZ, null);
                        }
                    });
                    return;
                }
                Runnable runnable = this.LIZ;
                if (runnable != null) {
                    runnable.run();
                }
                C1DEJ c1dej2 = this;
                c1dej2.LIZ = null;
                QmiHandler.removeCallbacksAndMessages2(c1dej2.LIZIZ, null);
            }
        }, jLIZLLL);
    }
}
