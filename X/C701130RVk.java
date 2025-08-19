package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701130RVk implements C0RVH {
    public final Function1<FrameLayout, Unit> a;
    public final Effect b;
    public FrameLayout c;
    public View d;
    public boolean e;

    @Override // X.C0RVH
    public final boolean isShowing() {
        return this.e;
    }

    @Override // X.C0RVH
    public final void hide(boolean z) {
        if (this.b == null) {
            return;
        }
        View view = this.d;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(150L).setListener(new AnimatorListenerAdapter() { // from class: X.0RVl
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C701130RVk c701130RVk = this.a;
                    FrameLayout frameLayout = c701130RVk.c;
                    if (frameLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c701130RVk.d);
                    }
                }
            }).start();
        }
        this.e = false;
    }

    @Override // X.C0RVH
    public final void LIZ(FrameLayout frameLayout) {
        if (this.b != null && frameLayout != null) {
            this.c = frameLayout;
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d2110, frameLayout, false);
            FrameLayout frameLayout2 = this.c;
            Intrinsics.checkNotNull(frameLayout2, "null cannot be cast to non-null type android.widget.FrameLayout");
            frameLayout2.addView(this.d);
            View view = this.d;
            if (view != null) {
                view.setAlpha(0.0f);
                view.animate().alpha(1.0f).setDuration(150L).start();
            }
            Function1<FrameLayout, Unit> function1 = this.a;
            if (function1 != null) {
                function1.invoke(frameLayout);
            }
            this.e = true;
        }
    }

    public C701130RVk(Function1 function1, Effect effect) {
        this.a = function1;
        this.b = effect;
    }
}
