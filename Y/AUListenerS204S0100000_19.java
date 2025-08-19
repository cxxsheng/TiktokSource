package Y;

import X.C0VLE;
import X.C1230350i0s;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadThemeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view.TimeManagerSlider;
import com.ss.android.ugc.pendant_base.new_user.NewUserBlock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AUListenerS204S0100000_19 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
        }
    }

    public AUListenerS204S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$5(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((TimeManagerSlider) aUListenerS204S0100000_19.l0).LIZJ(((Float) animatedValue).floatValue(), false);
    }

    public static final void onAnimationUpdate$6(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DuxImageView duxImageView = ((C1230350i0s) aUListenerS204S0100000_19.l0).f3092t;
        if (duxImageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            duxImageView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            f.floatValue();
            SmartImageView smartImageViewLIZIZ = ((AccountPadThemeComponent) aUListenerS204S0100000_19.l0).LIZIZ();
            if (smartImageViewLIZIZ != null) {
                smartImageViewLIZIZ.setAlpha(f.floatValue());
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            num.intValue();
            ((ViewGroup.MarginLayoutParams) ((C0VLE) aUListenerS204S0100000_19.l0).LJIIZILJ).topMargin = num.intValue();
            C0VLE c0vle = (C0VLE) aUListenerS204S0100000_19.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0vle.LIZJ, c0vle.LJIIZILJ);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            f.floatValue();
            SmartImageView smartImageView = ((C0VLE) aUListenerS204S0100000_19.l0).LIZIZ;
            if (smartImageView != null) {
                smartImageView.setAlpha(f.floatValue());
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            num.intValue();
            ((ViewGroup.MarginLayoutParams) ((C0VLE) aUListenerS204S0100000_19.l0).LJIIZILJ).topMargin = num.intValue();
            C0VLE c0vle = (C0VLE) aUListenerS204S0100000_19.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0vle.LIZJ, c0vle.LJIIZILJ);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            f.floatValue();
            SmartImageView smartImageView = ((C0VLE) aUListenerS204S0100000_19.l0).LIZIZ;
            if (smartImageView != null) {
                smartImageView.setAlpha(f.floatValue());
            }
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aUListenerS204S0100000_19.l0).a, R.id.k2b).getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aUListenerS204S0100000_19.l0).a, R.id.k2b)).requestLayout();
    }

    public static final void onAnimationUpdate$8(AUListenerS204S0100000_19 aUListenerS204S0100000_19, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aUListenerS204S0100000_19.l0).a, R.id.k2b).getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aUListenerS204S0100000_19.l0).a, R.id.k2b)).requestLayout();
    }
}
