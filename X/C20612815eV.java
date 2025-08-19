package X;

import Y.AUListenerS213S0100000_29;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* renamed from: X.15eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20612815eV {
    public final View LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public Function0<Unit> LIZLLL = AFLambdaS340S0000000_42.get$arr$(137);
    public Function0<Unit> LJ = AFLambdaS340S0000000_42.get$arr$(136);
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(139));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(138));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(140));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(141));
    public AnimatorSet LJIIIZ;
    public AnimatorSet LJIIJ;
    public AnimatorSet LJIIJJI;
    public AnimatorSet LJIIL;

    public final ValueAnimator LIZIZ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 84));
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator LIZJ() {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.LIZJ, PropertyValuesHolder.ofKeyframe(View.ALPHA, Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.4f, 1.0f), Keyframe.ofFloat(1.0f, 0.0f)));
        objectAnimatorOfPropertyValuesHolder.setDuration(150L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        return objectAnimatorOfPropertyValuesHolder;
    }

    public final void LIZ() {
        AnimatorSet animatorSet = this.LJIIIZ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LJIIJ;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.LJIIJJI;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.LJIIL;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.LIZIZ;
        if (view3 != null) {
            LIZLLL(view3);
        }
        View view4 = this.LIZ;
        if (view4 != null) {
            LIZLLL(view4);
        }
        TextView textView = this.LIZJ;
        if (textView != null) {
            LIZLLL(textView);
        }
    }

    public static void LIZLLL(View view) {
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotation(0.0f);
        view.setAlpha(1.0f);
    }

    public C20612815eV(RemoteImageView remoteImageView, RemoteImageView remoteImageView2, DuxTextView duxTextView) {
        this.LIZ = remoteImageView;
        this.LIZIZ = remoteImageView2;
        this.LIZJ = duxTextView;
    }
}
