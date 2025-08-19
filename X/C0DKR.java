package X;

import Y.AUListenerS194S0100000_7;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DKR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DKR implements C0DOV {
    public static final /* synthetic */ int h = 0;
    public final InterfaceC1392405Qh a;
    public final C0DE8 b;
    public C0DJS c;
    public Animator d;
    public boolean e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 552));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(372));

    @Override // X.C0DOW
    public final void onLoad() {
    }

    @Override // X.C0DOW
    public final void onUnload() {
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Override // X.C0DOW
    public final void onDestroy() {
        this.a.ei((C0DKS) this.f.getValue());
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Override // X.C0DOW
    public final void onInit() {
        C0DJS c0djs = this.c;
        if (c0djs != null) {
            c0djs.LIZ(this.b, (C0DKQ) this.g.getValue(), MapsKt__MapsKt.emptyMap());
        }
        this.a.di((C0DKS) this.f.getValue());
    }

    @Override // X.C0DOV
    public final void LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0DJS c0djs = this.c;
        if (c0djs == null) {
            c0djs = new C0DJS(context);
            c0djs.setVisibility(8);
            this.c = c0djs;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        parent.addView(c0djs, layoutParams);
    }

    public final void LIZLLL(final boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0DJy
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                C0DJS c0djs;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z && (c0djs = this.c) != null) {
                    c0djs.setVisibility(0);
                }
                this.e = z;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    C0DJS c0djs = this.c;
                    if (c0djs != null) {
                        c0djs.setVisibility(8);
                    }
                } else {
                    C0DJS c0djs2 = this.c;
                    if (c0djs2 != null && !c0djs2.n) {
                        c0djs2.n = true;
                        C0DKQ viewListener = c0djs2.getViewListener();
                        if (viewListener != null) {
                            viewListener.LIZIZ(c0djs2, c0djs2.getData(), c0djs2.getInflowMainCardLocationType());
                        }
                    }
                }
                this.d = null;
            }
        };
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(C357840Dtj.LIZIZ(114), 0.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, C357840Dtj.LIZIZ(114));
        }
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS194S0100000_7(this, 5));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, animatorListenerAdapter);
        valueAnimatorOfFloat.start();
        this.d = valueAnimatorOfFloat;
    }

    public C0DKR(C342740DOz c342740DOz, C0DE8 c0de8) {
        this.a = c342740DOz;
        this.b = c0de8;
    }
}
