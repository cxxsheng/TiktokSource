package Y;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveLinkDialog;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;

/* loaded from: classes39.dex */
public class AUListenerS231S0200000_43 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onAnimationUpdate$0(AUListenerS231S0200000_43 aUListenerS231S0200000_43, ValueAnimator valueAnimator) {
        ((ScreenLiveLinkDialog) aUListenerS231S0200000_43.l0).lambda$updateHeight$8((ViewGroup.LayoutParams) aUListenerS231S0200000_43.l1, valueAnimator);
    }

    public static final void onAnimationUpdate$1(AUListenerS231S0200000_43 aUListenerS231S0200000_43, ValueAnimator valueAnimator) {
        ((RevLinkDialog) aUListenerS231S0200000_43.l0).lambda$updateHeight$8((ViewGroup.LayoutParams) aUListenerS231S0200000_43.l1, valueAnimator);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public AUListenerS231S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
