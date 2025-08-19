package Y;

import X.C08GY;
import X.C1311970k8W;
import X.C2128708Fm;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AUListenerS0S0107002_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f8;
    public float f9;
    public int i1;
    public int i2;
    public int i3;
    public int i4;
    public int i5;
    public int i6;
    public int i7;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0107002_4 aUListenerS0S0107002_4, ValueAnimator it) {
        GenericDraweeHierarchy hierarchy;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C08GY c08gy = (C08GY) aUListenerS0S0107002_4.l0;
        int i4 = aUListenerS0S0107002_4.i1;
        int i5 = aUListenerS0S0107002_4.i2;
        int i6 = aUListenerS0S0107002_4.i3;
        int i7 = aUListenerS0S0107002_4.i4;
        int i8 = aUListenerS0S0107002_4.i5;
        float f = aUListenerS0S0107002_4.f8;
        float f2 = aUListenerS0S0107002_4.f9;
        int i9 = aUListenerS0S0107002_4.i6;
        int i10 = aUListenerS0S0107002_4.i7;
        UIUtils.updateLayout(c08gy.i, (int) (i5 + (i6 * fFloatValue)), (int) (i4 + (i7 * fFloatValue)));
        VideoPinchViewContainer videoPinchViewContainer = c08gy.i;
        if (videoPinchViewContainer != null) {
            videoPinchViewContainer.setTranslationY(i8 * fFloatValue);
        }
        VideoPinchViewContainer videoPinchViewContainer2 = c08gy.i;
        if (videoPinchViewContainer2 != null) {
            videoPinchViewContainer2.setRadius((f - (f2 / 2)) * fFloatValue);
        }
        int i11 = (int) (f2 * fFloatValue);
        VideoPinchViewContainer videoPinchViewContainer3 = c08gy.i;
        if (videoPinchViewContainer3 != null) {
            videoPinchViewContainer3.setPadding(i11, i11, i11, i11);
        }
        c08gy.r.setCornerRadius(f * fFloatValue);
        GradientDrawable gradientDrawable = c08gy.r;
        Integer numEvaluate = ArgbEvaluatorCompat.getInstance().evaluate(fFloatValue, Integer.valueOf(i9), Integer.valueOf(i10));
        Intrinsics.checkNotNullExpressionValue(numEvaluate, "evaluate(...)");
        gradientDrawable.setColor(numEvaluate.intValue());
        int i12 = c08gy.o;
        if (i12 != -1 && (i = c08gy.n) != -1 && (i2 = c08gy.q) != -1 && (i3 = c08gy.p) != -1) {
            int i13 = (int) (i + (i3 * fFloatValue));
            int i14 = (int) (i12 + (i2 * fFloatValue));
            UIUtils.updateLayout(c08gy.j, i13, i14);
            CoverImageView coverImageView = c08gy.k;
            if (coverImageView != null && coverImageView.getVisibility() == 0) {
                UIUtils.updateLayout(c08gy.k, i13, i14);
            }
        }
        CoverImageView coverImageView2 = c08gy.k;
        if (coverImageView2 != null && coverImageView2.getVisibility() == 0) {
            RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius((f + f2) * fFloatValue);
            CoverImageView coverImageView3 = c08gy.k;
            if (coverImageView3 != null && (hierarchy = coverImageView3.getHierarchy()) != null) {
                hierarchy.setRoundingParams(roundingParamsFromCornersRadius);
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0107002_4 aUListenerS0S0107002_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2128708Fm c2128708Fm = (C2128708Fm) aUListenerS0S0107002_4.l0;
        int i = aUListenerS0S0107002_4.i1;
        int i2 = aUListenerS0S0107002_4.i2;
        int i3 = aUListenerS0S0107002_4.i3;
        int i4 = aUListenerS0S0107002_4.i4;
        int i5 = aUListenerS0S0107002_4.i5;
        float f = aUListenerS0S0107002_4.f8;
        float f2 = aUListenerS0S0107002_4.f9;
        int i6 = aUListenerS0S0107002_4.i6;
        int i7 = aUListenerS0S0107002_4.i7;
        UIUtils.updateLayout(c2128708Fm.n, (int) (i2 + (i3 * fFloatValue)), (int) (i + (i4 * fFloatValue)));
        FrameLayout frameLayout = c2128708Fm.n;
        if (frameLayout != null) {
            frameLayout.setTranslationY(i5 * (1 - fFloatValue));
        }
        float f3 = 1 - fFloatValue;
        int i8 = (int) (f2 * f3);
        FrameLayout frameLayout2 = c2128708Fm.n;
        if (frameLayout2 != null) {
            frameLayout2.setPadding(i8, i8, i8, i8);
        }
        c2128708Fm.f1279m.setCornerRadius(f * f3);
        GradientDrawable gradientDrawable = c2128708Fm.f1279m;
        Integer numEvaluate = ArgbEvaluatorCompat.getInstance().evaluate(fFloatValue, Integer.valueOf(i6), Integer.valueOf(i7));
        Intrinsics.checkNotNullExpressionValue(numEvaluate, "evaluate(...)");
        gradientDrawable.setColor(numEvaluate.intValue());
        float f4 = c2128708Fm.g + ((c2128708Fm.f - r1) * fFloatValue);
        UIUtils.updateLayout(c2128708Fm.o, (int) (c2128708Fm.h + ((c2128708Fm.e - r2) * fFloatValue)), (int) f4);
    }

    public static final void onAnimationUpdate$2(AUListenerS0S0107002_4 aUListenerS0S0107002_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2128708Fm c2128708Fm = (C2128708Fm) aUListenerS0S0107002_4.l0;
        int i = aUListenerS0S0107002_4.i1;
        int i2 = aUListenerS0S0107002_4.i2;
        int i3 = aUListenerS0S0107002_4.i3;
        int i4 = aUListenerS0S0107002_4.i4;
        int i5 = aUListenerS0S0107002_4.i5;
        float f = aUListenerS0S0107002_4.f8;
        float f2 = aUListenerS0S0107002_4.f9;
        int i6 = aUListenerS0S0107002_4.i6;
        int i7 = aUListenerS0S0107002_4.i7;
        UIUtils.updateLayout(c2128708Fm.n, (int) (i2 + (i3 * fFloatValue)), (int) (i + (i4 * fFloatValue)));
        FrameLayout frameLayout = c2128708Fm.n;
        if (frameLayout != null) {
            frameLayout.setTranslationY(i5 * fFloatValue);
        }
        int i8 = (int) (f2 * fFloatValue);
        FrameLayout frameLayout2 = c2128708Fm.n;
        if (frameLayout2 != null) {
            frameLayout2.setPadding(i8, i8, i8, i8);
        }
        c2128708Fm.f1279m.setCornerRadius(f * fFloatValue);
        GradientDrawable gradientDrawable = c2128708Fm.f1279m;
        Integer numEvaluate = ArgbEvaluatorCompat.getInstance().evaluate(fFloatValue, Integer.valueOf(i6), Integer.valueOf(i7));
        Intrinsics.checkNotNullExpressionValue(numEvaluate, "evaluate(...)");
        gradientDrawable.setColor(numEvaluate.intValue());
        float f3 = c2128708Fm.d / c2128708Fm.c;
        float fMin = Math.min(c2128708Fm.p.getWidth() * f3, c2128708Fm.p.getHeight() - (1.5f * f2));
        float f4 = c2128708Fm.d;
        UIUtils.updateLayout(c2128708Fm.o, (int) (c2128708Fm.c + (((c2128708Fm.p.getWidth() - (f2 * 1.5d)) - c2128708Fm.c) * fFloatValue)), (int) (f4 + ((fMin - f4) * fFloatValue)));
        if ((fFloatValue == 0.0f && f3 >= 1.0f) || C1311970k8W.h) {
            UiExtKt.LIZJ(20.0f, c2128708Fm.o);
        }
    }

    public AUListenerS0S0107002_4(Object obj, int i, int i2, int i3, int i4, int i5, float f, float f2, int i6, int i7, int i8) {
        this.$t = i8;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
        this.i3 = i3;
        this.i4 = i4;
        this.i5 = i5;
        this.f8 = f;
        this.f9 = f2;
        this.i6 = i6;
        this.i7 = i7;
    }
}
