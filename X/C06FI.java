package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06FI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06FI {
    public final ViewProxy LIZ;
    public ViewPropertyAnimator LIZIZ;
    public Function0<Boolean> LIZJ;

    public final void LIZ() {
        ViewPropertyAnimator viewPropertyAnimator = this.LIZIZ;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public C06FI(ViewProxy viewProxy) {
        Intrinsics.checkNotNullParameter(viewProxy, "viewProxy");
        this.LIZ = viewProxy;
    }

    public final void onEvent(ClearScreenEvent value) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        Intrinsics.checkNotNullParameter(value, "value");
        ViewPropertyAnimator listener = null;
        if (value.cleared) {
            ViewPropertyAnimator viewPropertyAnimator = this.LIZIZ;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.setListener(null);
            }
            ViewPropertyAnimator viewPropertyAnimator2 = this.LIZIZ;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorLIZ = this.LIZ.LIZ();
            if (viewPropertyAnimatorLIZ != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorLIZ.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(200L)) != null && (interpolator2 = duration2.setInterpolator(new C1576205zZ())) != null) {
                listener = interpolator2.setListener(new AnimatorListenerAdapter() { // from class: X.06FL
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Function0<Boolean> function0 = this.a.LIZJ;
                        if (function0 != null && function0.invoke().booleanValue()) {
                            return;
                        }
                        this.a.LIZ.setVisibility(8);
                    }
                });
            }
            this.LIZIZ = listener;
            if (listener != null) {
                listener.start();
                return;
            }
            return;
        }
        Function0<Boolean> function0 = this.LIZJ;
        if (function0 == null || function0.invoke().booleanValue()) {
            this.LIZ.setVisibility(0);
        }
        ViewPropertyAnimator viewPropertyAnimator3 = this.LIZIZ;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.setListener(null);
        }
        ViewPropertyAnimator viewPropertyAnimator4 = this.LIZIZ;
        if (viewPropertyAnimator4 != null) {
            viewPropertyAnimator4.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorLIZ2 = this.LIZ.LIZ();
        if (viewPropertyAnimatorLIZ2 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorLIZ2.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new C1576205zZ())) != null) {
            listener = interpolator.setListener(new AnimatorListenerAdapter() { // from class: X.06FK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    if (Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.06FM
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue(), Boolean.TRUE)) {
                        Function0<Boolean> function02 = this.a.LIZJ;
                        if (function02 != null && !function02.invoke().booleanValue()) {
                            return;
                        }
                        this.a.LIZ.setVisibility(0);
                        this.a.LIZ.setAlpha(1.0f);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Boolean> function02 = this.a.LIZJ;
                    if (function02 != null && !function02.invoke().booleanValue()) {
                        return;
                    }
                    this.a.LIZ.setVisibility(0);
                    this.a.LIZ.setAlpha(1.0f);
                }
            });
        }
        this.LIZIZ = listener;
        if (listener == null) {
            return;
        }
        listener.start();
    }
}
