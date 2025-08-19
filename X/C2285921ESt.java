package X;

import android.animation.ValueAnimator;

/* renamed from: X.1ESt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2285921ESt implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final /* synthetic */ C2285911ESs b;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        if (b == 0) {
            this.b.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (1 == b) {
            C2285911ESs c2285911ESs = this.b;
            if (c2285911ESs.h) {
                valueAnimator.cancel();
                return;
            }
            c2285911ESs.f4812m = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
        } else if (2 == b) {
            this.b.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (3 == b) {
            this.b.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (4 == b) {
            this.b.f4813t = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        this.b.invalidate();
    }

    public C2285921ESt(C2285911ESs c2285911ESs, byte b) {
        this.b = c2285911ESs;
        this.a = b;
    }
}
