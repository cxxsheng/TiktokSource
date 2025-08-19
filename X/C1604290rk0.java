package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0rk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604290rk0 {
    public static Animator LIZJ(View view, C1604270rjy c1604270rjy, boolean z) {
        return LIZIZ(view, c1604270rjy, -1, -1, -1, z, false);
    }

    public static Animator LIZ(View view, String str, float... fArr) {
        if (((Integer) InteractivityOpt.LIZJ(LiveInfraSettingKeys.LIVE_ANIMATOR_DEGRADE_FPS_OPT)).intValue() > 0) {
            return LiveDegradeFpsAnimator.ofFloat(view, str, fArr);
        }
        return ObjectAnimator.ofFloat(view, str, fArr);
    }

    public static Animator LIZIZ(View view, final C1604270rjy c1604270rjy, int i, int i2, int i3, boolean z, boolean z2) {
        long j;
        ValueAnimator valueAnimatorOfFloat;
        int iLJJI = i;
        int iLJJI2 = i2;
        if (view == null) {
            if (((Integer) InteractivityOpt.LIZJ(LiveInfraSettingKeys.LIVE_ANIMATOR_DEGRADE_FPS_OPT)).intValue() > 0) {
                valueAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(0.0f, 1.0f);
            } else {
                valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
            }
            valueAnimatorOfFloat.setDuration(100L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, c1604270rjy);
            return valueAnimatorOfFloat;
        }
        int iLJJI3 = (C1621630sBy.LJJI() * 375) / 375;
        if (iLJJI <= 0) {
            iLJJI = (16 * C1621630sBy.LJJI()) / 375;
        }
        if (iLJJI2 <= 0) {
            iLJJI2 = (6 * C1621630sBy.LJJI()) / 375;
        }
        int i4 = -((C1621630sBy.LJJI() * 375) / 375);
        float f = iLJJI;
        Animator duration = LIZ(view, "translationX", iLJJI3, f).setDuration(600L);
        float f2 = iLJJI2;
        Animator animatorLIZ = LIZ(view, "translationX", f, f2);
        if (i3 > 0) {
            j = i3;
        } else {
            j = 1700;
        }
        Animator duration2 = animatorLIZ.setDuration(j);
        Animator duration3 = LIZ(view, "translationX", f2, i4).setDuration(400L);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0rjz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C1604270rjy c1604270rjy2 = c1604270rjy;
                if (c1604270rjy2 != null) {
                    c1604270rjy2.LIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                C1604270rjy c1604270rjy2 = c1604270rjy;
                if (c1604270rjy2 != null) {
                    c1604270rjy2.onAnimationStart(animator);
                }
            }
        });
        duration.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.8f, 0.74f, 1.0f));
        duration2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        duration3.setInterpolator(PathInterpolatorCompat.create(0.26f, 0.0f, 0.6f, 0.2f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2, duration3);
        if (z2 && view.getParent() != null) {
            view = (View) view.getParent();
        }
        view.setAlpha(0.0f);
        Animator duration4 = LIZ(view, "alpha", 0.0f, 1.0f).setDuration(600L);
        if (z) {
            duration4.setStartDelay(400L);
        }
        duration4.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animatorSet, duration4);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, c1604270rjy);
        return animatorSet2;
    }
}
