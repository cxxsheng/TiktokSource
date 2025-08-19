package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ehr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103240ehr implements InterfaceC1114190ezW {
    public boolean LIZ;

    @Override // X.InterfaceC1114190ezW
    public final boolean shouldShow() {
        return this.LIZ;
    }

    public C1103240ehr() {
        Long lLIZ;
        long jLongValue;
        C390401Wx c390401WxLIZIZ = ((C1103230ehq) IntelligentPopupExperiment.LIZIZ.getValue()).LIZIZ();
        if (c390401WxLIZIZ != null) {
            lLIZ = c390401WxLIZIZ.LIZ();
        } else {
            lLIZ = null;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ColdLaunchRule_<init>");
        Runnable runnable = new Runnable() { // from class: X.0ehs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ = true;
            }
        };
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 30000;
        }
        transmitHandler.postDelayed(runnable, jLongValue);
    }
}
