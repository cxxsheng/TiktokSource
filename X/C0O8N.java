package X;

import android.animation.ValueAnimator;

/* renamed from: X.0O8N, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0O8N implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final /* synthetic */ C0O8M b;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        if (b == 0) {
            this.b.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (1 == b) {
            C0O8M c0o8m = this.b;
            if (c0o8m.h) {
                valueAnimator.cancel();
                return;
            }
            c0o8m.f1905m = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
        } else if (2 == b) {
            this.b.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (3 == b) {
            this.b.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (4 == b) {
            this.b.f1906t = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        this.b.invalidate();
    }

    public C0O8N(C0O8M c0o8m, byte b) {
        this.b = c0o8m;
        this.a = b;
    }
}
