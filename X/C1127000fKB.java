package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fKB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127000fKB implements InterfaceC1128290fMG {
    public final View a;

    public C1127000fKB(View pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.a = pendantView;
    }

    @Override // X.InterfaceC1128290fMG
    public final void LJJJJL(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPendantAlpha ");
        sb.append(f);
        ALog.i("SwitchBlock", StringBuilderCache.release(sb));
        this.a.setAlpha(f);
    }

    @Override // X.InterfaceC1128320fMJ
    public final void LIZLLL(final Function0 function0) {
        ALog.i("PendantSwitchGuideDiALog", "showPendant");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0fKA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.a.setVisibility(0);
                this.a.a.setAlpha(1.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.k23).setVisibility(0);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                ALog.i("PendantSwitchGuideDiALog", "onAnimationEnd");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.a.setVisibility(0);
                this.a.a.setAlpha(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.k23).setVisibility(8);
                ALog.i("PendantSwitchGuideDiALog", "onAnimationStart");
            }
        });
        objectAnimatorOfFloat.start();
    }
}
