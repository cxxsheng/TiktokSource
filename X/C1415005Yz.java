package X;

import Y.AUListenerS209S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.05Yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1415005Yz {
    public static final void LIZ(final ValueAnimator valueAnimator, final String scene, final boolean z) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = -1L;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = -1L;
        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter(longRef, valueAnimator, longRef2, scene, z) { // from class: X.05Z0
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ Ref.LongRef b;
            public final /* synthetic */ ValueAnimator c;
            public final /* synthetic */ Ref.LongRef d;
            public final /* synthetic */ String e;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Ref.IntRef intRef2 = this.a;
                intRef2.element--;
                System.nanoTime();
                String scene2 = this.e;
                Intrinsics.checkNotNullParameter(scene2, "scene");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.element = 0;
                this.b.element = this.c.getDuration();
            }
        });
        valueAnimator.addUpdateListener(new AUListenerS209S0200000_2(longRef2, intRef, 8));
    }
}
