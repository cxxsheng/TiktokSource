package X;

import Y.AUListenerS208S0200000_1;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.transition.ChangeBounds;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2137808Iz extends ChangeBounds {
    public final boolean a;

    @Override // android.transition.Transition
    public final long getDuration() {
        return 250L;
    }

    public C2137808Iz(boolean z) {
        this.a = z;
    }

    @Override // android.transition.ChangeBounds, android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        if (transitionValues != null) {
            Map values = transitionValues.values;
            Intrinsics.checkNotNullExpressionValue(values, "values");
            values.put("width", Integer.valueOf(transitionValues.view.getWidth()));
        }
        super.captureEndValues(transitionValues);
    }

    @Override // android.transition.ChangeBounds, android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        if (transitionValues != null) {
            Map values = transitionValues.values;
            Intrinsics.checkNotNullExpressionValue(values, "values");
            values.put("width", Integer.valueOf(transitionValues.view.getWidth()));
        }
        super.captureStartValues(transitionValues);
    }

    @Override // android.transition.ChangeBounds, android.transition.Transition
    public final Animator createAnimator(ViewGroup sceneRoot, TransitionValues transitionValues, TransitionValues transitionValues2) {
        boolean z;
        float fLJ;
        Intrinsics.checkNotNullParameter(sceneRoot, "sceneRoot");
        if (transitionValues != null && transitionValues2 != null) {
            Object obj = transitionValues.values.get("width");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = transitionValues2.values.get("width");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) obj2).intValue() > iIntValue) {
                z = true;
            } else {
                z = false;
            }
            View view = transitionValues2.view;
            Intrinsics.checkNotNullExpressionValue(view, "view");
            if (Intrinsics.areEqual(transitionValues.view.getTag(), "mask_bg")) {
                fLJ = MomentUtilsInnerKt.LJ();
            } else {
                fLJ = 0.0f;
            }
            Pair pair = TuplesKt.to(Float.valueOf(150.0f), Float.valueOf(fLJ));
            if (!z) {
                pair = TuplesKt.to(pair.getSecond(), pair.getFirst());
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.setInterpolator(new EaseCubicInterpolator() { // from class: X.0fcv
                {
                    PointF pointF = this.mControlPoint1;
                    pointF.x = 0.4f;
                    pointF.y = 0.0f;
                    PointF pointF2 = this.mControlPoint2;
                    pointF2.x = 0.6f;
                    pointF2.y = 0.9f;
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(this, view, 7));
            Pair pair2 = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(1.0f));
            if (!z) {
                pair2 = TuplesKt.to(pair2.getSecond(), pair2.getFirst());
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue());
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.setInterpolator(new EaseCubicInterpolator() { // from class: X.0fcu
                {
                    PointF pointF = this.mControlPoint1;
                    pointF.x = 0.33f;
                    pointF.y = 0.0f;
                    PointF pointF2 = this.mControlPoint2;
                    pointF2.x = 0.67f;
                    pointF2.y = 1.0f;
                }
            });
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS208S0200000_1(view, valueAnimatorOfFloat2, 20));
            Animator animatorCreateAnimator = super.createAnimator(sceneRoot, transitionValues, transitionValues2);
            if (animatorCreateAnimator != null) {
                animatorCreateAnimator.setDuration(250L);
                animatorCreateAnimator.setInterpolator(new EaseCubicInterpolator() { // from class: X.0fcv
                    {
                        PointF pointF = this.mControlPoint1;
                        pointF.x = 0.4f;
                        pointF.y = 0.0f;
                        PointF pointF2 = this.mControlPoint2;
                        pointF2.x = 0.6f;
                        pointF2.y = 0.9f;
                    }
                });
            }
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(valueAnimatorOfFloat);
            if (animatorCreateAnimator != null) {
                listMutableListOf.add(animatorCreateAnimator);
            }
            if (this.a) {
                Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                listMutableListOf.add(valueAnimatorOfFloat2);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            Animator[] animatorArr = (Animator[]) listMutableListOf.toArray(new Animator[0]);
            animatorSet.playTogether((Animator[]) Arrays.copyOf(animatorArr, animatorArr.length));
            return animatorSet;
        }
        return null;
    }
}
