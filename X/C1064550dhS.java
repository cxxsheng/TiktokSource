package X;

import Y.ATListenerS630S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064550dhS extends AbstractViewOnAttachStateChangeListenerC1064560dhT implements InterfaceC856300Xbl {
    public ConstraintLayout d;
    public TextView e;
    public DuxGuestureGuideLottieAnimationView f;

    @Override // X.InterfaceC856300Xbl
    public final void dismissPopView() {
    }

    @Override // X.InterfaceC856300Xbl
    public final View getRootView() {
        return this.d;
    }

    public C1064550dhS(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC1064560dhT
    public final void LIZJ(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.d = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.ws7);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.ws8);
        this.e = textView;
        if (textView != null) {
            textView.setText(C1044620dBJ.LJJJJZ(R.string.__res_0x7f11096e));
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            C1038490d1Q.LIZ(textView2, 20.0f, 1.0f);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.ws6);
        if (duxGuestureGuideLottieAnimationView != null) {
            duxGuestureGuideLottieAnimationView.setRepeatCount(3);
            duxGuestureGuideLottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0dhR
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ConstraintLayout constraintLayout = this.a.d;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ConstraintLayout constraintLayout = this.a.d;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                }
            });
        } else {
            duxGuestureGuideLottieAnimationView = null;
        }
        this.f = duxGuestureGuideLottieAnimationView;
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(constraintLayout, new ATListenerS630S0100000_24(this, 1));
        }
    }
}
