package X;

import Y.AUListenerS3S0111000_4;
import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.08G0, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08G0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ boolean b;

    public C08G0(View view, boolean z) {
        this.a = view;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        float f;
        int height = (int) (this.a.getHeight() * 0.075f);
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
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS3S0111000_4(height, this.a, this.b, 0));
        objectAnimatorOfFloat.setInterpolator(new EaseOutInterpolator());
        objectAnimatorOfFloat.start();
    }
}
