package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03iM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C959903iM {
    public final AnimatorSet LIZ = new AnimatorSet();
    public final ArrayList<Animator> LIZIZ = new ArrayList<>();
    public List<? extends View> LIZJ = new ArrayList();
    public long LIZLLL = 300;
    public TimeInterpolator LJ;

    public final void LIZJ(List<? extends View> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZJ = list;
    }

    public static void LIZ(C959903iM c959903iM, float[] values) {
        c959903iM.getClass();
        Intrinsics.checkNotNullParameter(values, "values");
        Property ALPHA = View.ALPHA;
        Intrinsics.checkNotNullExpressionValue(ALPHA, "ALPHA");
        Iterator<T> it = c959903iM.LIZJ.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), (Property<Object, Float>) ALPHA, Arrays.copyOf(values, values.length));
            objectAnimatorOfFloat.setRepeatCount(0);
            c959903iM.LIZIZ.add(objectAnimatorOfFloat);
        }
    }

    public static void LIZIZ(C959903iM c959903iM, float[] values) {
        c959903iM.getClass();
        Intrinsics.checkNotNullParameter(values, "values");
        ALambdaS938S0100000_1 aLambdaS938S0100000_1 = new ALambdaS938S0100000_1((Function1) null, (Function1<? super Integer, Unit>) 23);
        if (c959903iM.LIZJ.isEmpty()) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Arrays.copyOf(values, values.length));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS938S0100000_1, 189));
            c959903iM.LIZIZ.add(valueAnimatorOfFloat);
        } else {
            for (View view : c959903iM.LIZJ) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(Arrays.copyOf(values, values.length));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS208S0200000_1(aLambdaS938S0100000_1, view, 31));
                c959903iM.LIZIZ.add(valueAnimatorOfFloat2);
            }
        }
    }
}
