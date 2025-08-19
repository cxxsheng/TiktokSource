package X;

import android.animation.Animator;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zkz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912980Zkz {
    @JvmStatic
    public static VideoViewLocation LIZ(Activity activity) {
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Bundle extras = activity.getIntent().getExtras();
        if (extras != null) {
            obj = extras.get("video_view_location");
        } else {
            obj = null;
        }
        return (VideoViewLocation) obj;
    }

    @JvmStatic
    public static void LIZIZ(FragmentActivity activity, VideoViewLocation videoViewLocation, View view, View view2, final C1313510kB0 c1313510kB0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoViewLocation, "videoViewLocation");
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(videoViewLocation.width / view.getMeasuredWidth());
            view.setScaleY(videoViewLocation.height / view.getMeasuredHeight());
            view.setTranslationX(videoViewLocation.x - r2[0]);
            view.setTranslationY(videoViewLocation.y - r2[1]);
            long j = videoViewLocation.transitionDuration;
            view.animate().translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(j).setListener(new Animator.AnimatorListener() { // from class: X.0ZRk
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener = c1313510kB0;
                    if (animatorListener != null) {
                        animatorListener.onAnimationCancel(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener = c1313510kB0;
                    if (animatorListener != null) {
                        animatorListener.onAnimationEnd(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener = c1313510kB0;
                    if (animatorListener != null) {
                        animatorListener.onAnimationRepeat(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener = c1313510kB0;
                    if (animatorListener != null) {
                        animatorListener.onAnimationStart(animation);
                    }
                }
            }).start();
            if (view2 != null) {
                view2.setVisibility(0);
                view2.setAlpha(0.0f);
                long j2 = j / 2;
                view2.animate().alpha(1.0f).setDuration(j2).setStartDelay(j2).start();
            }
        }
    }
}
