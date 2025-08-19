package X;

import android.animation.ValueAnimator;

/* renamed from: X.0xfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832000xfH extends ValueAnimator {
    public static final /* synthetic */ int b = 0;
    public boolean a;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        this.a = false;
        super.start();
    }

    @Override // android.animation.ValueAnimator
    public final void reverse() {
        this.a = !this.a;
        super.reverse();
    }
}
