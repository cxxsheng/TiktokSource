package Y;

import X.C1383460lzp;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIDetailView;
import com.ss.android.ugc.aweme.aggregation.ui.IncompleteDiggAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AUListenerS1S0202000_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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

    public static final void onAnimationUpdate$0(AUListenerS1S0202000_4 aUListenerS1S0202000_4, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS1S0202000_4.l0;
        int i = aUListenerS1S0202000_4.i2;
        int i2 = aUListenerS1S0202000_4.i3;
        GiftMVIDetailView giftMVIDetailView = (GiftMVIDetailView) aUListenerS1S0202000_4.l1;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.width = (int) ((((Float) animatedValue).floatValue() * (i - i2)) + i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(giftMVIDetailView.LJIJJLI(), layoutParams);
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0202000_4 aUListenerS1S0202000_4, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((IncompleteDiggAnimationView) aUListenerS1S0202000_4.l0).getContext() != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            Object objEvaluate = ((IncompleteDiggAnimationView) aUListenerS1S0202000_4.l0).getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(aUListenerS1S0202000_4.i2), Integer.valueOf(aUListenerS1S0202000_4.i3));
            if ((objEvaluate instanceof Integer) && (num = (Integer) objEvaluate) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            DrawableCompat.setTint(((ImageView) aUListenerS1S0202000_4.l1).getDrawable(), iIntValue);
            ((ImageView) aUListenerS1S0202000_4.l1).setPivotX(r1.getWidth() / 2.0f);
            ((ImageView) aUListenerS1S0202000_4.l1).setPivotY(r1.getHeight() / 2.0f);
            ((ImageView) aUListenerS1S0202000_4.l1).setRotation((-5) * fFloatValue);
            float f = 1 + (0.1f * fFloatValue);
            ((ImageView) aUListenerS1S0202000_4.l1).setScaleX(f);
            ((ImageView) aUListenerS1S0202000_4.l1).setScaleY(f);
            if (fFloatValue == 1.0f) {
                IncompleteDiggAnimationView incompleteDiggAnimationView = (IncompleteDiggAnimationView) aUListenerS1S0202000_4.l0;
                ImageView imageView = (ImageView) aUListenerS1S0202000_4.l1;
                if (incompleteDiggAnimationView.getContext() != null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.setInterpolator(new C1383460lzp());
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(incompleteDiggAnimationView, imageView, 6));
                    incompleteDiggAnimationView.h = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                }
            }
        }
    }

    public AUListenerS1S0202000_4(IncompleteDiggAnimationView incompleteDiggAnimationView, int i, int i2, ImageView imageView, int i3) {
        this.$t = i3;
        this.l0 = incompleteDiggAnimationView;
        this.i2 = i;
        this.i3 = i2;
        this.l1 = imageView;
    }

    public AUListenerS1S0202000_4(ObjectAnimator objectAnimator, ViewGroup.LayoutParams layoutParams, int i, int i2, GiftMVIDetailView giftMVIDetailView, int i3) {
        this.$t = i3;
        this.l0 = layoutParams;
        this.i2 = i;
        this.i3 = i2;
        this.l1 = giftMVIDetailView;
    }
}
