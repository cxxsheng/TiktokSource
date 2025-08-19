package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.NearbyC2ActivityEntranceView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990750bmQ implements AnimationListener {
    public final SmartImageView a;
    public final Context b;
    public final InterfaceC990790bmU c;
    public int d;
    public int e;
    public boolean f;
    public final RunnableC990760bmR g;

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationReset(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnimationStart: ");
        if (animatedDrawable2 != null) {
            numValueOf = Integer.valueOf(animatedDrawable2.getLoopCount());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (this.f) {
            if (animatedDrawable2 != null) {
                animatedDrawable2.pause();
                return;
            }
            return;
        }
        this.d++;
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
        int i = this.d;
        int i2 = this.e;
        if (i >= i2 && i2 >= 0) {
            this.c.LIZ(true);
            return;
        }
        SmartImageView smartImageView = this.a;
        if (smartImageView != null) {
            TimonTransmit.android_view_View_removeCallbacks(smartImageView, this.g);
        }
        SmartImageView smartImageView2 = this.a;
        if (smartImageView2 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(smartImageView2, this.g);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0bmR] */
    public C990750bmQ(SmartImageView smartImageView, Context context, NearbyC2ActivityEntranceView animListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(animListener, "animListener");
        this.a = smartImageView;
        this.b = context;
        this.c = animListener;
        this.g = new Runnable() { // from class: X.0bmR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DraweeController controller;
                Animatable animatable;
                SmartImageView smartImageView2 = this.a.a;
                if (smartImageView2 != null && (controller = smartImageView2.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                    animatable.start();
                }
            }
        };
    }
}
