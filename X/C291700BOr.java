package X;

import android.graphics.PointF;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291700BOr {
    public static AnimationSet LIZ(View view, Pair pair, Pair pair2, Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setDuration(500L);
        animationSet.setInterpolator(interpolator);
        animationSet.setFillAfter(false);
        if (pair != null) {
            animationSet.addAnimation(new AlphaAnimation(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue()));
        }
        if (pair2 != null) {
            animationSet.addAnimation(new TranslateAnimation(((PointF) pair2.getFirst()).x, ((PointF) pair2.getSecond()).x, ((PointF) pair2.getFirst()).y, ((PointF) pair2.getSecond()).y));
        }
        return animationSet;
    }
}
