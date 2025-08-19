package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0UhX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783440UhX {
    public TransmitHandler LIZIZ;
    public long LIZ = System.currentTimeMillis();
    public long LIZJ = 1000;

    public final void LIZ(final long j, final Function1<? super Integer, Unit> function1) {
        long j2 = j / 100;
        this.LIZJ = j2;
        if (j2 < 150) {
            this.LIZJ = 150L;
        }
        this.LIZ = System.currentTimeMillis();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FakeProgress_start");
        final TransmitHandler transmitHandler2 = transmitHandler;
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0UhW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iCurrentTimeMillis = (int) (((System.currentTimeMillis() - this.LIZ) / (j * 1.0d)) * 100);
                if (iCurrentTimeMillis > 100) {
                    iCurrentTimeMillis = 100;
                }
                function1.invoke(Integer.valueOf(iCurrentTimeMillis));
                if (iCurrentTimeMillis < 100) {
                    transmitHandler2.postDelayed(this, this.LIZJ);
                }
            }
        }, this.LIZJ);
        this.LIZIZ = transmitHandler2;
    }
}
