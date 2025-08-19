package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1ECk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2281671ECk implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ AdPopUpWebBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        C2281661ECj c2281661ECj = this.c.j;
        if (c2281661ECj != null) {
            if (c2281661ECj.LIZ == 2) {
                boolean zComputeScrollOffset = c2281661ECj.LJIILL.computeScrollOffset();
                int currX = c2281661ECj.LJIILL.getCurrX();
                int currY = c2281661ECj.LJIILL.getCurrY();
                int left = currX - c2281661ECj.LJIIZILJ.getLeft();
                int top = currY - c2281661ECj.LJIIZILJ.getTop();
                if (left != 0) {
                    ViewCompat.offsetLeftAndRight(c2281661ECj.LJIIZILJ, left);
                }
                if (top != 0) {
                    ViewCompat.offsetTopAndBottom(c2281661ECj.LJIIZILJ, top);
                }
                if (left != 0 || top != 0) {
                    ((C2281691ECm) c2281661ECj.LJIILLIIL).LIZ.dispatchOnSlide(currY);
                }
                if (zComputeScrollOffset) {
                    if (currX == c2281661ECj.LJIILL.getFinalX() && currY == c2281661ECj.LJIILL.getFinalY()) {
                        c2281661ECj.LJIILL.abortAnimation();
                        TimonTransmit.android_view_View_post(c2281661ECj.LJIJI, c2281661ECj.LJIJJ);
                    }
                } else {
                    TimonTransmit.android_view_View_post(c2281661ECj.LJIJI, c2281661ECj.LJIJJ);
                }
            }
            if (c2281661ECj.LIZ == 2) {
                ViewCompat.postOnAnimation(this.a, this);
                return;
            }
        }
        this.c.setStateInternal(this.b);
    }

    public RunnableC2281671ECk(AdPopUpWebBottomSheetBehavior adPopUpWebBottomSheetBehavior, View view, int i) {
        this.c = adPopUpWebBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
