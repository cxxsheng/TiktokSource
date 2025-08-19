package X;

import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ruG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610650ruG {
    public final Animator LIZ = new AnimatorSet();
    public final ArrayList<Animator> LIZIZ = new ArrayList<>();
    public List<? extends View> LIZJ = new ArrayList();
    public long LIZLLL = 300;
    public Function0<Unit> LJ;
    public Function0<Unit> LJFF;
    public TimeInterpolator LJI;

    public static void LIZIZ(C1610650ruG c1610650ruG, float[] values) {
        c1610650ruG.getClass();
        Intrinsics.checkNotNullParameter(values, "values");
        float[] values2 = Arrays.copyOf(values, values.length);
        Intrinsics.checkNotNullParameter(values2, "values");
        Property<View, Float> SCALE_X = View.SCALE_X;
        Intrinsics.checkNotNullExpressionValue(SCALE_X, "SCALE_X");
        c1610650ruG.LIZ(SCALE_X, Arrays.copyOf(values2, values2.length), null);
        float[] values3 = Arrays.copyOf(values, values.length);
        Intrinsics.checkNotNullParameter(values3, "values");
        Property<View, Float> SCALE_Y = View.SCALE_Y;
        Intrinsics.checkNotNullExpressionValue(SCALE_Y, "SCALE_Y");
        c1610650ruG.LIZ(SCALE_Y, Arrays.copyOf(values3, values3.length), null);
    }

    public final void LIZ(Property<View, Float> property, float[] values, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(values, "values");
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), property, Arrays.copyOf(values, values.length));
            objectAnimatorOfFloat.setRepeatCount(0);
            if (function1 != null) {
                objectAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(function1, 0));
            }
            this.LIZIZ.add(objectAnimatorOfFloat);
        }
    }
}
