package X;

import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1H0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class RunnableC2355121H0x implements Runnable {
    public CallbackRunnable _d_p;
    public final float a;
    public final float b;
    public final long c = System.currentTimeMillis();
    public final float d;
    public final float e;
    public final /* synthetic */ ViewOnTouchListenerC2355081H0t f;

    @Override // java.lang.Runnable
    public final void run() {
        float interpolation = ((AccelerateDecelerateInterpolator) this.f.a).getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.c) * 1.0f) / this.f.b));
        float f = this.d;
        this.f.x.LIZLLL((f + ((this.e - f) * interpolation)) / this.f.LIZLLL(), this.a, this.b);
        if (interpolation < 1.0f) {
            ViewCompat.postOnAnimation(this.f.g, this);
        }
    }

    public RunnableC2355121H0x(ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t, float f, float f2, float f3, float f4) {
        this.f = viewOnTouchListenerC2355081H0t;
        this.a = f3;
        this.b = f4;
        this.d = f;
        this.e = f2;
    }
}
