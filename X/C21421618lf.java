package X;

import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;

/* renamed from: X.18lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21421618lf implements AnimationListener {
    public final int a;
    public int b = -1;

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationReset(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
    }

    public C21421618lf(int i) {
        this.a = i;
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
        if (animatedDrawable2 != null) {
            animatedDrawable2.jumpToFrame(this.a - 1);
        }
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
        if (this.b <= i && i < this.a - 1) {
            this.b = i;
        } else {
            if (animatedDrawable2 == null) {
                return;
            }
            animatedDrawable2.jumpToFrame(this.a - 1);
            animatedDrawable2.stop();
        }
    }
}
