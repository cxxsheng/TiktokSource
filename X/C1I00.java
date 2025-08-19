package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.relax.RelaxEngine;
import com.relax.RelaxJNI;
import com.relax.RelaxView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1I00, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I00 {
    public RelaxEngine LIZ;
    public final RelaxView LIZIZ;
    public final TransmitHandler LIZJ;

    public C1I00(RelaxView relaxView) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RenderTimingTracker_<init>_mainHandler");
        this.LIZJ = transmitHandler;
        this.LIZIZ = relaxView;
    }

    public final void LIZ(AbstractC950900ak9 abstractC950900ak9) {
        RelaxEngine relaxEngine = this.LIZ;
        C1I03 c1i03 = new C1I03(this, abstractC950900ak9);
        synchronized (relaxEngine) {
            if (!relaxEngine.LIZJ.LIZIZ()) {
                return;
            }
            RelaxJNI relaxJNI = relaxEngine.LIZIZ;
            if (relaxJNI != null) {
                relaxJNI.LIZIZ = c1i03;
            }
        }
    }
}
