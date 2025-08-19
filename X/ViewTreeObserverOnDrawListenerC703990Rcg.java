package X;

import Y.ARunnableS352S0100000_16;
import android.view.ViewTreeObserver;
import t.TimonTransmit;

/* renamed from: X.0Rcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewTreeObserverOnDrawListenerC703990Rcg implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ C703870RcU a;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        C703870RcU c703870RcU = this.a;
        if (c703870RcU.P0 <= 0) {
            c703870RcU.P0 = System.currentTimeMillis();
        }
        C703870RcU c703870RcU2 = this.a;
        c703870RcU2.l.LJFF(Long.valueOf(c703870RcU2.P0));
        this.a.C1();
        C703930Rca c703930Rca = this.a.P;
        if (c703930Rca != null) {
            TimonTransmit.android_view_View_post(c703930Rca.getCkCameraViewLikeFunction().getView(), new ARunnableS352S0100000_16(this, 17));
        }
    }

    public ViewTreeObserverOnDrawListenerC703990Rcg(C703880RcV c703880RcV) {
        this.a = c703880RcV;
    }
}
