package X;

import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Awc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199911Awc {
    public final AnimatorSet LIZ = new AnimatorSet();
    public final ArrayList<Animator> LIZIZ = new ArrayList<>();
    public List<? extends View> LIZJ = new ArrayList();
    public long LIZLLL = 300;
    public TimeInterpolator LJ;

    public final void LIZLLL(List<? extends View> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZJ = list;
    }

    public static void LIZ(C2199911Awc c2199911Awc, float f, float f2) {
        c2199911Awc.getClass();
        Property<View, Float> ALPHA = View.ALPHA;
        Intrinsics.checkNotNullExpressionValue(ALPHA, "ALPHA");
        c2199911Awc.LIZIZ(ALPHA, f, f2, null);
    }

    public static void LIZJ(C2199911Awc c2199911Awc, float f, float f2) {
        c2199911Awc.getClass();
        Property<View, Float> SCALE_X = View.SCALE_X;
        Intrinsics.checkNotNullExpressionValue(SCALE_X, "SCALE_X");
        c2199911Awc.LIZIZ(SCALE_X, f, f2, null);
        Property<View, Float> SCALE_Y = View.SCALE_Y;
        Intrinsics.checkNotNullExpressionValue(SCALE_Y, "SCALE_Y");
        c2199911Awc.LIZIZ(SCALE_Y, f, f2, null);
    }

    public final void LIZIZ(Property<View, Float> property, float f, float f2, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(property, "property");
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), property, f, f2);
            objectAnimatorOfFloat.setRepeatCount(0);
            if (function1 != null) {
                objectAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(function1, 189));
            }
            this.LIZIZ.add(objectAnimatorOfFloat);
        }
    }
}
