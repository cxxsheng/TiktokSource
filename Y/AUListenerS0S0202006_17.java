package Y;

import X.C0S2L;
import X.C1776250wDM;
import X.C1G59;
import X.C717630Ryg;
import X.C718540S0j;
import X.C719380S3p;
import X.C719390S3q;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes10.dex */
public class AUListenerS0S0202006_17 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f4;
    public float f5;
    public float f6;
    public float f7;
    public float f8;
    public float f9;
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

    public static final void onAnimationUpdate$0(AUListenerS0S0202006_17 aUListenerS0S0202006_17, ValueAnimator animation) {
        float f;
        float f2;
        float f3;
        float fCoerceAtMost;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C717630Ryg c717630Ryg = (C717630Ryg) aUListenerS0S0202006_17.l0;
        float animatedFraction = animation.getAnimatedFraction();
        boolean z = ((C719380S3p) aUListenerS0S0202006_17.l1).LIZ;
        c717630Ryg.getClass();
        if (z) {
            animatedFraction = 1 - animatedFraction;
        }
        float f4 = aUListenerS0S0202006_17.f4;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(f4, ((Float) animatedValue).floatValue());
        float f5 = aUListenerS0S0202006_17.i2;
        if (fCoerceAtMost2 >= f5) {
            f = f5;
        } else {
            f = fCoerceAtMost2;
        }
        float f6 = aUListenerS0S0202006_17.i3 * (f / f5);
        float f7 = 2;
        float f8 = (aUListenerS0S0202006_17.f5 - f6) / f7;
        if (f5 < fCoerceAtMost2) {
            f2 = (fCoerceAtMost2 - f5) / f7;
        } else {
            f2 = 0.0f;
        }
        C719380S3p c719380S3p = (C719380S3p) aUListenerS0S0202006_17.l1;
        if (c719380S3p.LIZLLL == 0) {
            f3 = c719380S3p.LIZIZ * animatedFraction;
        } else {
            f3 = c719380S3p.LIZIZ;
        }
        if (aUListenerS0S0202006_17.f6 <= f5) {
            fCoerceAtMost = f2 + f3;
        } else {
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(aUListenerS0S0202006_17.f7, f2 + f3);
        }
        float f9 = ((C719380S3p) aUListenerS0S0202006_17.l1).LJ;
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue2).floatValue();
        float f10 = aUListenerS0S0202006_17.f8;
        int i = (int) (fCoerceAtMost - ((f9 * (fFloatValue - f10)) / (aUListenerS0S0202006_17.f9 - f10)));
        int i2 = (int) f8;
        int i3 = (int) f6;
        int i4 = (int) f;
        ((C717630Ryg) aUListenerS0S0202006_17.l0).LIZIZ.LJLLJ(i2, i, i3, i4);
        ((C717630Ryg) aUListenerS0S0202006_17.l0).getClass();
        ((C717630Ryg) aUListenerS0S0202006_17.l0).getClass();
        ((C717630Ryg) aUListenerS0S0202006_17.l0).getClass();
        ((C717630Ryg) aUListenerS0S0202006_17.l0).getClass();
        C717630Ryg c717630Ryg2 = (C717630Ryg) aUListenerS0S0202006_17.l0;
        c717630Ryg2.LIZLLL.invoke(Integer.valueOf((int) (f8 + c717630Ryg2.LIZ.getX())), Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i4));
        ((C717630Ryg) aUListenerS0S0202006_17.l0).LIZ((f * 1.0f) / aUListenerS0S0202006_17.i2, i2, i);
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0202006_17 aUListenerS0S0202006_17, ValueAnimator animation) {
        float f;
        float f2;
        float f3;
        float fCoerceAtMost;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C0S2L c0s2l = (C0S2L) aUListenerS0S0202006_17.l0;
        float animatedFraction = animation.getAnimatedFraction();
        boolean z = ((C719390S3q) aUListenerS0S0202006_17.l1).LIZ;
        c0s2l.getClass();
        if (z) {
            animatedFraction = 1 - animatedFraction;
        }
        float f4 = aUListenerS0S0202006_17.f4;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(f4, ((Float) animatedValue).floatValue());
        float f5 = aUListenerS0S0202006_17.i2;
        if (fCoerceAtMost2 >= f5) {
            f = f5;
        } else {
            f = fCoerceAtMost2;
        }
        float f6 = f / f5;
        float f7 = aUListenerS0S0202006_17.i3 * f6;
        float f8 = 2;
        float f9 = (aUListenerS0S0202006_17.f5 - f7) / f8;
        if (f5 < fCoerceAtMost2) {
            f2 = (fCoerceAtMost2 - f5) / f8;
        } else {
            f2 = 0.0f;
        }
        C719390S3q c719390S3q = (C719390S3q) aUListenerS0S0202006_17.l1;
        if (c719390S3q.LIZLLL == 0) {
            f3 = c719390S3q.LIZIZ * animatedFraction;
        } else {
            f3 = c719390S3q.LIZIZ;
        }
        if (aUListenerS0S0202006_17.f6 <= f5) {
            fCoerceAtMost = f2 + f3;
        } else {
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(aUListenerS0S0202006_17.f7, f2 + f3);
        }
        float f10 = ((C719390S3q) aUListenerS0S0202006_17.l1).LJ;
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue2).floatValue();
        float f11 = aUListenerS0S0202006_17.f8;
        int i = (int) (fCoerceAtMost - ((f10 * (fFloatValue - f11)) / (aUListenerS0S0202006_17.f9 - f11)));
        int i2 = (int) f9;
        int i3 = (int) f7;
        int i4 = (int) f;
        ((C0S2L) aUListenerS0S0202006_17.l0).LIZIZ.LJLLJ(i2, i, i3, i4);
        C0S2L c0s2l2 = (C0S2L) aUListenerS0S0202006_17.l0;
        View view = c0s2l2.LJ;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = i3;
            layoutParams2.height = i4;
            layoutParams2.topMargin = (int) (i + f3);
            layoutParams2.leftMargin = (int) (c0s2l2.LIZ.getX() + f9);
            c0s2l2.LJ.invalidate();
            c0s2l2.LJ.requestLayout();
        }
        C0S2L c0s2l3 = (C0S2L) aUListenerS0S0202006_17.l0;
        c0s2l3.LJFF = i2;
        c0s2l3.LJI = i;
        c0s2l3.LJII = i3;
        c0s2l3.LJIIIIZZ = i4;
        c0s2l3.LIZLLL.invoke(Integer.valueOf((int) (c0s2l3.LIZ.getX() + f9)), Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i4));
        ((C0S2L) aUListenerS0S0202006_17.l0).LIZ((1.0f * f) / aUListenerS0S0202006_17.i2, animatedFraction, i2, i);
        C718540S0j.LIZ = i2;
        C718540S0j.LIZIZ = i;
        C718540S0j.LIZJ = i3;
        C718540S0j.LIZLLL = i4;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScaleHelper->scaleVideo animating: ");
        sb.append(animatedFraction);
        sb.append(", ");
        sb.append(fCoerceAtMost2);
        sb.append(", ");
        sb.append(f);
        sb.append(", ");
        sb.append(f6);
        sb.append(", ");
        sb.append(f7);
        sb.append(", ");
        sb.append(f9);
        sb.append(", ");
        sb.append(fCoerceAtMost);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
    }

    public AUListenerS0S0202006_17(Object obj, Object obj2, float f, int i, int i2, float f2, float f3, float f4, float f5, float f6, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.f4 = f;
        this.i2 = i;
        this.i3 = i2;
        this.f5 = f2;
        this.f6 = f3;
        this.f7 = f4;
        this.f8 = f5;
        this.f9 = f6;
    }
}
