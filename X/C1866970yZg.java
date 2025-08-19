package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866970yZg {
    public final DmtStatusView LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;
    public final RunnableC1866980yZh LIZLLL;

    public final void LIZ() {
        if (this.LIZJ) {
            this.LIZJ = false;
            QmiHandler.removeCallbacks2(this.LIZIZ, this.LIZLLL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0yZh] */
    public C1866970yZg(DmtStatusView mStatusView) {
        Intrinsics.checkNotNullParameter(mStatusView, "mStatusView");
        this.LIZ = mStatusView;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DelayShowStatusView_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZLLL = new Runnable() { // from class: X.0yZh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMLog iMLog = IMLog.LIZ;
                C1866970yZg c1866970yZg = this.a;
                c1866970yZg.LIZJ = false;
                c1866970yZg.LIZ.showLoading();
            }
        };
    }
}
