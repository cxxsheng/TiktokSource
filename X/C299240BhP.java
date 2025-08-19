package X;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299240BhP {
    public static void LIZIZ(Button button) {
        String description = button.getText().toString();
        Intrinsics.checkNotNullParameter(description, "description");
        C1474605jB.LIZIZ(button, description);
    }

    public static void LIZJ(AppCompatTextView appCompatTextView) {
        String description = appCompatTextView.getText().toString();
        Intrinsics.checkNotNullParameter(description, "description");
        C1474605jB.LIZIZ(appCompatTextView, description);
    }

    public static void LJFF(View view, Integer num, Float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            if (num != null) {
                ((GradientDrawable) background).setColor(num.intValue());
                return;
            }
            return;
        }
        view.setBackground(LIZLLL(0, num, null, null, f, null, null));
    }

    public static final AnimationSet LIZ(View view, Pair pair, Pair pair2, boolean z, boolean z2, Interpolator interpolator, Animation.AnimationListener animationListener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setDuration(500L);
        animationSet.setInterpolator(interpolator);
        animationSet.setFillAfter(z2);
        if (pair != null) {
            animationSet.addAnimation(new AlphaAnimation(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue()));
        }
        if (pair2 != null) {
            animationSet.addAnimation(new TranslateAnimation(((PointF) pair2.getFirst()).x, ((PointF) pair2.getSecond()).x, ((PointF) pair2.getFirst()).y, ((PointF) pair2.getSecond()).y));
        }
        if (animationListener != null) {
            List<Animation> animations = animationSet.getAnimations();
            Intrinsics.checkNotNullExpressionValue(animations, "getAnimations(...)");
            Animation animation = (Animation) CollectionsKt___CollectionsKt.firstOrNull((List) animations);
            if (animation != null) {
                animation.setAnimationListener(animationListener);
            }
        }
        if (z) {
            view.startAnimation(animationSet);
        }
        return animationSet;
    }

    public static final GradientDrawable LIZLLL(int i, Integer num, int[] iArr, Pair<Integer, Integer> pair, Float f, float[] fArr, Pair<Integer, Integer> pair2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i);
        if (num != null) {
            gradientDrawable.setColor(num.intValue());
        }
        if (iArr != null) {
            gradientDrawable.setColors(iArr);
        }
        if (pair != null) {
            gradientDrawable.setStroke(pair.getFirst().intValue(), pair.getSecond().intValue());
        }
        if (f != null) {
            gradientDrawable.setCornerRadius(f.floatValue());
        }
        if (fArr != null) {
            gradientDrawable.setCornerRadii(fArr);
        }
        if (pair2 != null) {
            gradientDrawable.setSize(pair2.getFirst().intValue(), pair2.getSecond().intValue());
        }
        return gradientDrawable;
    }
}
