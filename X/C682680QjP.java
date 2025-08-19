package X;

import android.animation.Animator;
import android.view.View;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682680QjP {
    public static void LIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0 && view.getAlpha() == 1.0f) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visible: ");
            sb.append(view);
            log.d("ViewFadeIn", StringBuilderCache.release(sb));
            view.animate().cancel();
            view.animate().setListener(null);
            view.setAlpha(1.0f);
            view.setVisibility(0);
            return;
        }
        Log log2 = Log.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fadeIn: ");
        sb2.append(view);
        log2.d("ViewFadeIn", StringBuilderCache.release(sb2));
        view.animate().cancel();
        view.setVisibility(0);
        view.animate().alpha(1.0f).setDuration(300L).setListener(new Animator.AnimatorListener() { // from class: X.0QjQ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Log log3 = Log.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onAnimationCancel: ");
                sb3.append(view);
                log3.d("ViewFadeIn", StringBuilderCache.release(sb3));
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Log log3 = Log.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onAnimationEnd: ");
                sb3.append(view);
                log3.d("ViewFadeIn", StringBuilderCache.release(sb3));
                view.setAlpha(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Log log3 = Log.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onAnimationStart: ");
                sb3.append(view);
                log3.d("ViewFadeIn", StringBuilderCache.release(sb3));
                view.setVisibility(0);
                view.setAlpha(0.0f);
            }
        }).start();
    }

    public static void LIZIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 4 && view.getVisibility() != 8 && view.getAlpha() != 0.0f) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fadeout: ");
            sb.append(view);
            log.d("ViewFadeOut", StringBuilderCache.release(sb));
            view.animate().cancel();
            view.animate().alpha(0.0f).setDuration(300L).setListener(new Animator.AnimatorListener() { // from class: X.0QjR
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Log log2 = Log.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAnimationCancel: ");
                    sb2.append(view);
                    log2.d("ViewFadeOut", StringBuilderCache.release(sb2));
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(4);
                    view.setAlpha(1.0f);
                    Log log2 = Log.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAnimationEnd: ");
                    sb2.append(view);
                    log2.d("ViewFadeOut", StringBuilderCache.release(sb2));
                }
            }).start();
            return;
        }
        Log log2 = Log.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invisible: $");
        sb2.append(view);
        log2.d("ViewFadeOut", StringBuilderCache.release(sb2));
        view.animate().cancel();
        view.animate().setListener(null);
        view.setAlpha(1.0f);
        view.setVisibility(4);
    }
}
