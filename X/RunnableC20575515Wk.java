package X;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20575515Wk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ boolean b;

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        float f;
        final int height = (int) (this.a.getHeight() * 0.075f);
        boolean z = this.b;
        if (z) {
            j = 300;
        } else {
            j = 100;
        }
        View view = this.a;
        float[] fArr = new float[2];
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.15Wl
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f3;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                int i = height;
                int i2 = (int) (i - (i * animatedFraction));
                RunnableC20575515Wk runnableC20575515Wk = this.b;
                View view2 = runnableC20575515Wk.a;
                if (runnableC20575515Wk.b) {
                    f3 = i2;
                } else {
                    f3 = animatedFraction * (-i);
                }
                view2.setTranslationY(f3);
            }
        });
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC2368721HhD() { // from class: X.1HhE
            {
                PointF pointF = this.LIZIZ;
                pointF.x = 0.35f;
                pointF.y = 0.0f;
                PointF pointF2 = this.LIZJ;
                pointF2.x = 0.25f;
                pointF2.y = 1.0f;
            }
        });
        objectAnimatorOfFloat.start();
    }

    public RunnableC20575515Wk(View view, boolean z) {
        this.a = view;
        this.b = z;
    }
}
