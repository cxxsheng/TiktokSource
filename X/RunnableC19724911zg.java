package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.11zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19724911zg implements Runnable {
    public CallbackRunnable _d_p;
    public final TextView a;
    public final TextView b;
    public final View c;
    public final List<String> d;
    public TextView e;
    public TextView f;
    public int g;
    public float h;
    public AnimatorSet i;
    public final long j;
    public boolean k;

    public final void LIZIZ() {
        if (this.k) {
            return;
        }
        this.k = true;
        if (this.d.isEmpty()) {
            return;
        }
        this.e.setText(this.d.get(0));
        this.e.setVisibility(0);
        this.f.setVisibility(8);
        if (this.d.size() >= 2) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.11zl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jElapsedRealtime2 = this.a.j - (SystemClock.elapsedRealtime() - jElapsedRealtime);
                    if (jElapsedRealtime2 < 0) {
                        jElapsedRealtime2 = 0;
                    }
                    this.a.LIZ(r3.c.getHeight(), jElapsedRealtime2);
                }
            });
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f, "translationY", 0.0f, -this.h);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.e, "translationY", this.h, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.11zj
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.e.setTranslationY(0.0f);
                RunnableC19724911zg runnableC19724911zg = this.a;
                runnableC19724911zg.f.setTranslationY(runnableC19724911zg.h);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                RunnableC19724911zg runnableC19724911zg = this.a;
                runnableC19724911zg.LIZ(runnableC19724911zg.h, runnableC19724911zg.j - 300);
            }
        });
        animatorSet.start();
        this.i = animatorSet;
    }

    public final void LIZ(float f, long j) {
        this.h = f;
        this.g = (this.g + 1) % this.d.size();
        if (Intrinsics.areEqual(this.e, this.a)) {
            this.f = this.a;
            this.e = this.b;
        } else {
            this.f = this.b;
            this.e = this.a;
        }
        this.f.setTranslationY(0.0f);
        this.e.setTranslationY(this.h);
        this.f.setVisibility(0);
        this.e.setVisibility(0);
        this.e.setText(this.d.get(this.g));
        TimonTransmit.android_view_View_postDelayed(this.c, this, j);
    }

    public RunnableC19724911zg(TextView firstShowedView, TextView secondShowedView, View groupView, List<String> tips) {
        Intrinsics.checkNotNullParameter(firstShowedView, "firstShowedView");
        Intrinsics.checkNotNullParameter(secondShowedView, "secondShowedView");
        Intrinsics.checkNotNullParameter(groupView, "groupView");
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.a = firstShowedView;
        this.b = secondShowedView;
        this.c = groupView;
        this.d = tips;
        this.e = firstShowedView;
        this.f = secondShowedView;
        this.j = C19594111ea.LIZ.getValue().LIZIZ();
    }
}
