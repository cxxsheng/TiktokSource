package X;

import android.view.View;
import android.view.animation.ScaleAnimation;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.widget.VisibilityFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06NU, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06NU {
    public final View LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public ScaleAnimation LIZLLL;

    public final void LIZIZ() {
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.0f, 1, 0.8f);
        scaleAnimation.setDuration(440L);
        this.LIZLLL = scaleAnimation;
        UtilityKotlinExtentionsKt.LJIL(view);
        view.startAnimation(this.LIZLLL);
    }

    public final void LIZ(boolean z) {
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        ScaleAnimation scaleAnimation = this.LIZLLL;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
        if (z) {
            this.LIZIZ.invoke();
            if (!LIVE_WELFARE_CONFIG.INSTANCE.getValue().isToolbarAnimatedEnable()) {
                LIZIZ();
                return;
            } else {
                GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.06NW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ();
                    }
                }, 500L);
                return;
            }
        }
        UtilityKotlinExtentionsKt.LJIL(view);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
        this.LIZIZ.invoke();
    }

    public C06NU(VisibilityFrameLayout visibilityFrameLayout, Function0 onShow, Function0 onDismiss) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.LIZ = visibilityFrameLayout;
        this.LIZIZ = onShow;
        this.LIZJ = onDismiss;
    }
}
