package X;

import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0hF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1200750hF8 implements Runnable {
    public CallbackRunnable _d_p;
    public final float a;
    public final float b;
    public final long c = System.currentTimeMillis();
    public final float d;
    public final float e;
    public final /* synthetic */ ViewOnTouchListenerC1200740hF7 f;

    @Override // java.lang.Runnable
    public final void run() {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = this.f.LJII();
        if (draweeViewLJII == null) {
            return;
        }
        float interpolation = ((AccelerateDecelerateInterpolator) this.f.c).getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.c) * 1.0f) / this.f.h));
        float f = this.d;
        this.f.LIZLLL((f + ((this.e - f) * interpolation)) / this.f.LJIIIIZZ(), this.a, this.b);
        if (interpolation < 1.0f) {
            this.f.getClass();
            TimonTransmit.android_view_View_postOnAnimation(draweeViewLJII, this);
        }
    }

    public RunnableC1200750hF8(ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7, float f, float f2, float f3, float f4) {
        this.f = viewOnTouchListenerC1200740hF7;
        this.a = f3;
        this.b = f4;
        this.d = f;
        this.e = f2;
    }
}
