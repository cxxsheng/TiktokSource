package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0z0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883560z0R extends BaseAnimationListener {
    public final /* synthetic */ C1891900zDt a;
    public final /* synthetic */ HSImageView b;

    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStop(final AnimatedDrawable2 animatedDrawable2) {
        final HSImageView hSImageView = this.b;
        final C1891900zDt c1891900zDt = this.a;
        TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: X.0z0S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1891900zDt.LIZIZ(hSImageView, animatedDrawable2);
            }
        });
    }

    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
        int iHashCode;
        C1891900zDt c1891900zDt = this.a;
        c1891900zDt.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnimationStart.Tasklet:");
        sb.append(c1891900zDt.hashCode());
        sb.append(",drawable:");
        if (animatedDrawable2 != null) {
            iHashCode = animatedDrawable2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.d("InteractAnimation.SenderSeatTasklet", StringBuilderCache.release(sb));
    }

    public C1883560z0R(C1891900zDt c1891900zDt, HSImageView hSImageView) {
        this.a = c1891900zDt;
        this.b = hSImageView;
    }
}
