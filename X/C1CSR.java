package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1CSR, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CSR extends AbstractC2275221Dun {
    public final C08I5 LIZJ = new C08I5();

    @Override // X.AbstractC2275091Dua
    public final void LJ(Class cls, Class cls2) {
    }

    @Override // X.AbstractC2275221Dun
    public final void LJI() {
    }

    @Override // X.AbstractC2275221Dun
    public final Animator LJII(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
        if (c2275191Duk.LIZJ) {
            return this.LIZJ.LJII(c2275191Duk, c2275191Duk2);
        }
        View view = c2275191Duk2.LIZ;
        View view2 = c2275191Duk.LIZ;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.setStartDelay(50L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, view.getHeight() * 0.08f);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator(2.0f));
        objectAnimatorOfFloat2.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.7f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new LinearOutSlowInInterpolator());
        objectAnimatorOfFloat3.setDuration(200L);
        List listAsList = Arrays.asList(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(listAsList);
        return animatorSet;
    }

    @Override // X.AbstractC2275221Dun
    public final Animator LJIIIIZZ(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
        if (c2275191Duk2.LIZJ) {
            return this.LIZJ.LJIIIIZZ(c2275191Duk, c2275191Duk2);
        }
        View view = c2275191Duk.LIZ;
        View view2 = c2275191Duk2.LIZ;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new FastOutSlowInInterpolator());
        objectAnimatorOfFloat.setDuration(120L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(2.0f));
        objectAnimatorOfFloat2.setDuration(120L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, view2.getHeight() * 0.08f, 0.0f);
        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(2.5f));
        objectAnimatorOfFloat3.setDuration(200L);
        List listAsList = Arrays.asList(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(listAsList);
        return animatorSet;
    }
}
