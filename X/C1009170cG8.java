package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cG8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009170cG8 {
    public final C1009230cGE LIZ;
    public final FullFeedExtensionsFactory LIZIZ;
    public final LinearLayout LIZJ;
    public final DmtTextView LIZLLL;
    public final ViewGroup LJ;
    public final AnimatorSet LJFF;

    public final void LIZ(boolean z) {
        if (!this.LIZIZ.LJIJ().kJ()) {
            return;
        }
        this.LJFF.cancel();
        this.LJFF.removeAllListeners();
        this.LIZ.b = false;
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZJ, "alpha", 1.0f, 0.0f);
            this.LJFF.setDuration(300L);
            this.LJFF.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.LJFF, new AnimatorListenerAdapter() { // from class: X.0cG9
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZJ.setVisibility(8);
                }
            });
            this.LJFF.playTogether(objectAnimatorOfFloat);
            this.LJFF.start();
        } else {
            this.LIZJ.setVisibility(8);
        }
        this.LIZIZ.LJIJ().WR(this.LIZ.q);
    }

    public final void LIZIZ(boolean z) {
        if (!this.LIZIZ.LJIJ().kJ()) {
            return;
        }
        this.LJFF.cancel();
        this.LJFF.removeAllListeners();
        this.LIZ.b = true;
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZJ, "alpha", 0.0f, 1.0f);
            this.LJFF.setDuration(300L);
            this.LJFF.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.LJFF, new AnimatorListenerAdapter() { // from class: X.0cGA
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZJ.setVisibility(0);
                }
            });
            this.LJFF.playTogether(objectAnimatorOfFloat);
            this.LJFF.start();
            return;
        }
        LinearLayout linearLayout = this.LIZJ;
        linearLayout.setVisibility(0);
        linearLayout.setAlpha(1.0f);
        linearLayout.setScaleX(1.0f);
        linearLayout.setScaleY(1.0f);
    }

    public C1009170cG8(View rootView, C1009230cGE mSkylightViewModel, FullFeedExtensionsFactory extensions) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(mSkylightViewModel, "mSkylightViewModel");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.LIZ = mSkylightViewModel;
        this.LIZIZ = extensions;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cln);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2tl_res_0x7f0abb22);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJFF = new AnimatorSet();
    }
}
