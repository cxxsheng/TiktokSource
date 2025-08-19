package Y;

import X.C1101304Ci;
import X.C1ATV;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.feed.cocreate.live.CoCreateLiveAvatar;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class AUListenerS161S0300000_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS161S0300000_1 aUListenerS161S0300000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS161S0300000_1.l0;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        if (fFloatValue > 0.0f && !((Ref.BooleanRef) aUListenerS161S0300000_1.l1).element) {
            ((Function0) aUListenerS161S0300000_1.l2).invoke();
            ((Ref.BooleanRef) aUListenerS161S0300000_1.l1).element = true;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS161S0300000_1 aUListenerS161S0300000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aUListenerS161S0300000_1.l0;
        SmartImageView smartImageView = (SmartImageView) aUListenerS161S0300000_1.l1;
        CoCreateLiveAvatar coCreateLiveAvatar = (CoCreateLiveAvatar) aUListenerS161S0300000_1.l2;
        float animatedFraction = it.getAnimatedFraction();
        feedCocreatorsNewStyleThreePresenter.getClass();
        coCreateLiveAvatar.setFraction(animatedFraction);
        if (animatedFraction >= 0.5d) {
            animatedFraction = Math.abs(animatedFraction - 1);
        }
        float f = (float) ((animatedFraction * (-0.15d)) + 1);
        smartImageView.setScaleX(f);
        smartImageView.setScaleY(f);
    }

    public static final void onAnimationUpdate$2(AUListenerS161S0300000_1 aUListenerS161S0300000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS161S0300000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
        View view2 = (View) aUListenerS161S0300000_1.l1;
        if (view2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view2.setAlpha(((Float) animatedValue2).floatValue());
        }
        View view3 = (View) aUListenerS161S0300000_1.l2;
        if (view3 != null) {
            Object animatedValue3 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
            view3.setTranslationY((1.0f - ((Float) animatedValue3).floatValue()) * TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onAnimationUpdate$3(AUListenerS161S0300000_1 aUListenerS161S0300000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        SmartImageView smartImageView = ((C1ATV) aUListenerS161S0300000_1.l0).f;
        if (smartImageView != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aUListenerS161S0300000_1.l1;
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aUListenerS161S0300000_1.l2;
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            T t2 = objectRef.element;
            Intrinsics.checkNotNull(t2);
            float fFloatValue = ((Number) t2).floatValue();
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            layoutParams.height = (int) (fFloatValue * ((Float) animatedValue).floatValue());
            T t3 = objectRef2.element;
            Intrinsics.checkNotNull(t3);
            float fFloatValue2 = ((Number) t3).floatValue();
            Object animatedValue2 = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            layoutParams.width = (int) (fFloatValue2 * ((Float) animatedValue2).floatValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS161S0300000_1 aUListenerS161S0300000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C1101304Ci) aUListenerS161S0300000_1.l2).LJJLIIJ(new Pair<>(Integer.valueOf(((Number) ((Pair) aUListenerS161S0300000_1.l0).getFirst()).intValue() + ((int) ((((Number) ((Pair) aUListenerS161S0300000_1.l1).getFirst()).intValue() - ((Number) ((Pair) aUListenerS161S0300000_1.l0).getFirst()).intValue()) * fFloatValue))), Integer.valueOf(((Number) ((Pair) aUListenerS161S0300000_1.l0).getSecond()).intValue() + ((int) ((((Number) ((Pair) aUListenerS161S0300000_1.l1).getSecond()).intValue() - ((Number) ((Pair) aUListenerS161S0300000_1.l0).getSecond()).intValue()) * fFloatValue)))));
    }

    public static final void onAnimationUpdate$5(AUListenerS161S0300000_1 aUListenerS161S0300000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C1101304Ci) aUListenerS161S0300000_1.l2).LJJLIIJ(new Pair<>(Integer.valueOf(((Number) ((Pair) aUListenerS161S0300000_1.l0).getFirst()).intValue() + ((int) ((((Number) ((Pair) aUListenerS161S0300000_1.l1).getFirst()).intValue() - ((Number) ((Pair) aUListenerS161S0300000_1.l0).getFirst()).intValue()) * fFloatValue))), Integer.valueOf(((Number) ((Pair) aUListenerS161S0300000_1.l0).getSecond()).intValue() + ((int) ((((Number) ((Pair) aUListenerS161S0300000_1.l1).getSecond()).intValue() - ((Number) ((Pair) aUListenerS161S0300000_1.l0).getSecond()).intValue()) * fFloatValue)))));
    }

    public AUListenerS161S0300000_1(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
