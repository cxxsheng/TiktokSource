package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193V, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193V {
    public static final /* synthetic */ int LIZ = 0;

    public static ViewPropertyAnimator LIZ(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        target.setPivotX(target.getWidth() / 2);
        target.setPivotY(target.getHeight() / 2);
        ViewPropertyAnimator viewPropertyAnimatorScaleY = target.animate().setDuration(210L).alpha(0.0f).scaleX(0.863f).scaleY(0.863f);
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorScaleY, "scaleY(...)");
        return viewPropertyAnimatorScaleY;
    }

    public static ViewPropertyAnimator LJII(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        target.setPivotX(target.getWidth() / 2);
        ViewPropertyAnimator viewPropertyAnimatorScaleX = target.animate().setDuration(210L).alpha(0.0f).scaleX(1.571f);
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorScaleX, "scaleX(...)");
        return viewPropertyAnimatorScaleX;
    }

    public static Animator LJIIJ(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "alpha", target.getAlpha(), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(210L);
        animatorSet.play(objectAnimatorOfFloat);
        return animatorSet;
    }

    public static ViewPropertyAnimator LIZLLL(View target, boolean z) {
        float f;
        long j;
        Intrinsics.checkNotNullParameter(target, "target");
        target.setPivotX(target.getWidth() / 2);
        target.setPivotY(target.getHeight() / 2);
        if (z) {
            f = 0.714f;
            j = 0;
        } else {
            f = 0.642f;
            j = 250;
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleY = target.animate().setStartDelay(j).setDuration(470L).scaleX(f).scaleY(f);
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorScaleY, "scaleY(...)");
        return viewPropertyAnimatorScaleY;
    }

    public static ViewPropertyAnimator LJ(float f, View target, boolean z) {
        long j;
        Intrinsics.checkNotNullParameter(target, "target");
        if (z) {
            j = 0;
        } else {
            j = 250;
        }
        ViewPropertyAnimator viewPropertyAnimatorTranslationX = target.animate().setStartDelay(j).setDuration(470L).translationX(-f);
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorTranslationX, "translationX(...)");
        return viewPropertyAnimatorTranslationX;
    }

    public static Animator LJIIIIZZ(View target, PointF viewSize, int i) {
        float f;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        target.setAlpha(0.0f);
        target.setVisibility(0);
        if (i == 1) {
            f = viewSize.x;
        } else {
            f = 0.0f;
        }
        target.setPivotX(f);
        target.setScaleX(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(210L);
        animatorSet.setStartDelay(120L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        return animatorSet;
    }

    public static Animator LJIIIZ(View target, PointF viewSize, int i) {
        float f;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        target.setAlpha(0.0f);
        target.setVisibility(0);
        if (i == 1) {
            f = viewSize.x;
        } else {
            f = 0.0f;
        }
        target.setPivotX(f);
        target.setScaleX(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(120L);
        animatorSet.setStartDelay(270L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        return animatorSet;
    }

    public static Animator LIZIZ(View target, PointF viewSize, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        float f = 0.0f;
        target.setAlpha(0.0f);
        target.setVisibility(0);
        target.setPivotY(target.getHeight() / 2);
        if (i == 1) {
            f = viewSize.x;
        }
        target.setPivotX(f);
        target.setScaleX(0.545f);
        target.setScaleY(0.545f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", 0.545f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(target, "ScaleY", 0.545f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(310L);
        animatorSet.setDuration(290L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        return animatorSet;
    }

    public static Animator LIZJ(View target, PointF viewSize, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        float f = 0.0f;
        target.setAlpha(0.0f);
        target.setVisibility(0);
        target.setPivotY(target.getHeight() / 2);
        if (i == 1) {
            f = viewSize.x;
        }
        target.setPivotX(f);
        target.setScaleX(0.545f);
        target.setScaleY(0.545f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", 0.545f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(target, "ScaleY", 0.545f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(250L);
        animatorSet.setDuration(290L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        return animatorSet;
    }

    public static Animator LJFF(View target, PointF viewSize, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        float f = 0.0f;
        target.setAlpha(0.0f);
        target.setVisibility(0);
        target.setPivotY(viewSize.y / 2);
        target.setTranslationX(0.0f);
        if (i == 1) {
            f = viewSize.x;
        }
        target.setPivotX(f);
        target.setScaleX(0.392f);
        target.setScaleY(0.392f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", 0.392f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(target, "ScaleY", 0.392f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(250L);
        animatorSet.setDuration(290L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        return animatorSet;
    }

    public static Animator LJI(View target, PointF viewSize, int i) {
        float f;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        target.setAlpha(0.0f);
        target.setVisibility(0);
        target.setPivotY(viewSize.y / 2);
        if (i == 1) {
            f = viewSize.x;
        } else {
            f = 0.0f;
        }
        target.setPivotX(f);
        target.setScaleX(0.392f);
        target.setScaleY(0.392f);
        target.setTranslationX(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", 0.545f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(target, "ScaleY", 0.545f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(310L);
        animatorSet.setDuration(290L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        return animatorSet;
    }
}
