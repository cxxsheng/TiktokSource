package X;

import Y.ARunnableS380S0100000_44;
import android.view.ViewTreeObserver;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashMaskHideOpt;
import t.TimonTransmit;

/* renamed from: X.18fG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class ViewTreeObserverOnDrawListenerC21381918fG implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ C21381818fF a;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        C21381818fF c21381818fF = this.a;
        if (c21381818fF.LIZ != null && c21381818fF.LIZLLL > 0) {
            if (!EnableSplashMaskHideOpt.LIZ()) {
                C18UY.LJIIIIZZ(System.currentTimeMillis() - this.a.LIZLLL);
                this.a.LIZLLL = -1L;
            }
            TimonTransmit.android_view_View_post(this.a.LIZ, new ARunnableS380S0100000_44(this, 7));
        }
    }

    public ViewTreeObserverOnDrawListenerC21381918fG(C21381818fF c21381818fF) {
        this.a = c21381818fF;
    }
}
