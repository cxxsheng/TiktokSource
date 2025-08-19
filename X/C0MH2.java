package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0MH2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MH2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0MH0 a;

    public C0MH2(C0MH0 c0mh0) {
        this.a = c0mh0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QmiHandler.removeCallbacks2(GoldBoosterKtxKt.getMainThreadHandler(), this.a.LIZJ);
        DmtStatusViewDialog dmtStatusViewDialog = this.a.LIZIZ;
        if (dmtStatusViewDialog != null) {
            dmtStatusViewDialog.dismiss();
        }
        this.a.LIZIZ = null;
    }
}
