package X;

import android.view.View;
import android.view.animation.ScaleAnimation;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19ZM, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19ZM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150L).withEndAction(new Runnable() { // from class: X.19ZN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ScaleAnimation scaleAnimation = new ScaleAnimation(0.95f, 1.02f, 0.95f, 1.02f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(600L);
                scaleAnimation.setRepeatMode(2);
                scaleAnimation.setRepeatCount(-1);
                this.a.a.startAnimation(scaleAnimation);
            }
        }).start();
    }

    public C19ZM(View view) {
        this.a = view;
    }
}
