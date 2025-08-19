package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0mGC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class RunnableC1393610mGC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ List b;
    public final /* synthetic */ AbstractC1393380mFp c;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            AbstractC1393380mFp abstractC1393380mFp = this.c;
            abstractC1393380mFp.LIZ(abstractC1393380mFp.LJIIIIZZ);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BeautyPresenter$2_run");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0mGF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.c.LIZIZ.LIZLLL()) {
                    RunnableC1393610mGC runnableC1393610mGC = this.a;
                    runnableC1393610mGC.c.LIZ.LJFF(runnableC1393610mGC.b);
                } else {
                    this.a.c.LIZ.LJFF(Collections.emptyList());
                }
            }
        }, 50L);
    }

    public RunnableC1393610mGC(AbstractC1393380mFp abstractC1393380mFp, boolean z, List list) {
        this.c = abstractC1393380mFp;
        this.a = z;
        this.b = list;
    }
}
