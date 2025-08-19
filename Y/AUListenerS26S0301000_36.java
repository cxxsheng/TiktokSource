package Y;

import X.C1IJ9;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AUListenerS26S0301000_36 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onAnimationUpdate$0(AUListenerS26S0301000_36 aUListenerS26S0301000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        View view = ((AvCallViewDelegate) aUListenerS26S0301000_36.l0).f7382X;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coPlayContainer");
            view = null;
        }
        view.setY(aUListenerS26S0301000_36.i3 * animatedFraction);
        if (animatedFraction == 1.0f) {
            FragmentTransaction fragmentTransactionBeginTransaction = ((AvCallViewDelegate) aUListenerS26S0301000_36.l0).a.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.hide((Fragment) aUListenerS26S0301000_36.l1);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            ((AvCallViewDelegate) aUListenerS26S0301000_36.l0).LJJIIZI(false, true);
            Function0 function0 = (Function0) aUListenerS26S0301000_36.l2;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS26S0301000_36 aUListenerS26S0301000_36, ValueAnimator animation) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((C1IJ9) aUListenerS26S0301000_36.l0).updateContentHeight(iIntValue);
        double contentHeight = (iIntValue - ((BaseTopWindow) aUListenerS26S0301000_36.l1).getContentHeight()) / (aUListenerS26S0301000_36.i3 - ((BaseTopWindow) aUListenerS26S0301000_36.l1).getContentHeight());
        View foregroundView = ((BaseTopWindow) aUListenerS26S0301000_36.l1).getForegroundView();
        if (foregroundView != null) {
            foregroundView.setAlpha((float) contentHeight);
        }
        if (iIntValue == aUListenerS26S0301000_36.i3 && (function0 = (Function0) aUListenerS26S0301000_36.l2) != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AUListenerS26S0301000_36(Object obj, AvCallViewDelegate avCallViewDelegate, int i, Fragment fragment, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.i3 = avCallViewDelegate;
        this.l1 = i;
        this.l2 = fragment;
    }
}
