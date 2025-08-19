package X;

import Y.ARunnableS380S0100000_44;
import android.view.ViewTreeObserver;
import t.TimonTransmit;

/* renamed from: X.18fI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class ViewTreeObserverOnDrawListenerC21382118fI implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ C21381818fF a;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.a.LIZ == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.a.LIZ.getChildCount()) {
                break;
            }
            C21381818fF c21381818fF = this.a;
            if (c21381818fF.LIZIZ == c21381818fF.LIZ.getChildAt(i)) {
                this.a.LIZLLL = System.currentTimeMillis();
                break;
            }
            i++;
        }
        TimonTransmit.android_view_View_post(this.a.LIZ, new ARunnableS380S0100000_44(this, 6));
    }

    public ViewTreeObserverOnDrawListenerC21382118fI(C21381818fF c21381818fF) {
        this.a = c21381818fF;
    }
}
