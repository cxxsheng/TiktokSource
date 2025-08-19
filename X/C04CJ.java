package X;

import Y.AUListenerS0S0100002_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.04CJ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04CJ {
    public static Animator LIZ(View view, float f, float f2, long j, int i, AnimatorListenerAdapter animationListener, boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(animationListener, "animationListener");
        if (i != 0) {
            if (i != 1) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown slide orientation ");
                sb.append(i);
                campaignLogger.d("CountDownTimerFloatView", StringBuilderCache.release(sb));
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.0f);
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -1.0f);
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, animationListener);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100002_1(f, f2, view, 4));
        valueAnimatorOfFloat.setDuration(j);
        if (z) {
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.17f, 0.17f, 0.0f, 1.0f));
        }
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
