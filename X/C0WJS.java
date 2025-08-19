package X;

import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WJS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WJS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ActivityC826010WLs a;

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.a.b;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(0);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.a.b.startAnimation(rotateAnimation);
    }

    public C0WJS(ActivityC826010WLs activityC826010WLs) {
        this.a = activityC826010WLs;
    }
}
