package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.040V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C040V {
    public static final /* synthetic */ int LIZ = 0;

    public static SpannableString LIZ(SpannableString ss, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(ss, "ss");
        int iMax = Math.max(0, i);
        if (!TextUtils.isEmpty(ss) && iMax <= i2 && iMax < ss.length() && i2 <= ss.length()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(ss, new ForegroundColorSpan(i3), iMax, i2, 17);
        }
        return ss;
    }

    @JvmStatic
    public static final void LIZIZ(final View view, final boolean z, int i, final View mEffectLayout, final Function0<Unit> animationEndCallBack) {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mEffectLayout, "mEffectLayout");
        Intrinsics.checkNotNullParameter(animationEndCallBack, "animationEndCallBack");
        if (z) {
            mEffectLayout.setVisibility(0);
        }
        mEffectLayout.bringToFront();
        float f4 = 0.0f;
        if (!z) {
            f = 0.0f;
            f2 = i;
        } else {
            f = i;
            f2 = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        long j = 300;
        objectAnimatorOfFloat.setDuration(j);
        if (!z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
            f4 = 1.0f;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", f3, f4);
        objectAnimatorOfFloat2.setDuration(j);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03pT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    mEffectLayout.setVisibility(4);
                }
                animationEndCallBack.invoke();
            }
        });
        animatorSet.start();
    }
}
