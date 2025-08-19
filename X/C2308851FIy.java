package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.1FIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308851FIy extends C1FJ0 {
    public final long LIZLLL;
    public ObjectAnimator LJ;
    public ObjectAnimator LJFF;

    @Override // X.C1FJ0
    public final void LIZ() {
        ObjectAnimator objectAnimator = this.LJ;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.LJFF;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.LJ = null;
        this.LJFF = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2308851FIy(View view) {
        super(-1, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZLLL = 200L;
    }

    @Override // X.C1FJ0
    public final void LIZLLL(C1FJ0 disappear, final C1FJ0 appear, int i, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appear.LIZIZ, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(this.LIZLLL);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FIx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                booleanRef.element = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                appear.LIZIZ.setVisibility(0);
                appear.LIZIZ.setAlpha(0.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (booleanRef.element) {
                    return;
                }
                this.LJ = null;
                appear.LIZIZ.setAlpha(1.0f);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        objectAnimatorOfFloat.start();
        this.LJ = objectAnimatorOfFloat;
    }

    @Override // X.C1FJ0
    public final void LJFF(final C1FJ0 disappear, C1FJ0 appear, int i, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(disappear.LIZIZ, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.LIZLLL);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FIz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                booleanRef.element = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                disappear.LIZIZ.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (booleanRef.element) {
                    return;
                }
                this.LJFF = null;
                disappear.LIZIZ.setAlpha(0.0f);
                disappear.LIZIZ.setVisibility(8);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        objectAnimatorOfFloat.start();
        this.LJFF = objectAnimatorOfFloat;
    }
}
