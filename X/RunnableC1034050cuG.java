package X;

import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.ies.android.rifle.views.HeaderFrameLayout;
import com.bytedance.ies.android.rifle.views.ad.RifleOpenURLHintLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1034050cuG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HeaderFrameLayout a;
    public final /* synthetic */ View b;
    public final /* synthetic */ HeaderFrameLayout c;

    public RunnableC1034050cuG(RifleOpenURLHintLayout rifleOpenURLHintLayout, View view, RifleOpenURLHintLayout rifleOpenURLHintLayout2) {
        this.a = rifleOpenURLHintLayout;
        this.b = view;
        this.c = rifleOpenURLHintLayout2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.getMeasuredHeight() <= 0) {
            HeaderFrameLayout headerFrameLayout = this.a;
            headerFrameLayout.measureChild(this.b, headerFrameLayout.d, headerFrameLayout.e);
        }
        final ObjectAnimator anim = ObjectAnimator.ofInt(this.a, "scrollOffset", this.c.getScrollOffset(), this.b.getMeasuredHeight());
        Intrinsics.checkExpressionValueIsNotNull(anim, "anim");
        anim.setInterpolator(new AccelerateDecelerateInterpolator());
        anim.setDuration(250L);
        anim.addUpdateListener(new AUListenerS209S0100000_24(this, 43));
        TimonTransmit.android_animation_Animator_addListener(anim, new AnimatorListenerAdapter() { // from class: X.0cuH
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.a.a.j = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.a.j = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator, boolean z) {
                Animator animator2 = this.a.a.j;
                if (animator2 != null) {
                    animator2.cancel();
                }
                this.a.a.j = anim;
            }
        });
        anim.start();
    }
}
