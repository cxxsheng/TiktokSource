package Y;

import X.C04EJ;
import X.C0WTD;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public class AUListenerS4S0102000_20 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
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

    public static final void onAnimationUpdate$1(AUListenerS4S0102000_20 aUListenerS4S0102000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewExtensionFunctionsKt.updateLayoutSize(RangesKt___RangesKt.coerceAtLeast((int) (aUListenerS4S0102000_20.i1 * fFloatValue), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), (int) (aUListenerS4S0102000_20.i2 * fFloatValue), ((C0WTD) aUListenerS4S0102000_20.l0).LIZJ);
    }

    public static final void onAnimationUpdate$2(AUListenerS4S0102000_20 aUListenerS4S0102000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        ((C04EJ) aUListenerS4S0102000_20.l0).setX(point.x - (aUListenerS4S0102000_20.i1 / 2));
        ((C04EJ) aUListenerS4S0102000_20.l0).setY(point.y - (aUListenerS4S0102000_20.i2 / 2));
    }

    public static final void onAnimationUpdate$0(AUListenerS4S0102000_20 aUListenerS4S0102000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C0WTD) aUListenerS4S0102000_20.l0).LIZLLL.setScaleX(fFloatValue);
        ((C0WTD) aUListenerS4S0102000_20.l0).LIZLLL.setScaleY(fFloatValue);
        ViewExtensionFunctionsKt.updateLayoutSize(RangesKt___RangesKt.coerceAtLeast((int) (aUListenerS4S0102000_20.i1 * fFloatValue), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), (int) (aUListenerS4S0102000_20.i2 * fFloatValue), ((C0WTD) aUListenerS4S0102000_20.l0).LIZJ);
    }

    public AUListenerS4S0102000_20(C04EJ c04ej, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = c04ej;
        this.i1 = i;
        this.i2 = i2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AUListenerS4S0102000_20(int r2, int r3, X.C0WTD r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            if (r5 == 0) goto Lf
            r0 = r1
            r0.i1 = r2
            r0.i2 = r3
            r0.l0 = r4
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r4
            r0.i1 = r2
            r0.i2 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS4S0102000_20.<init>(int, int, X.0WTD, int):void");
    }
}
