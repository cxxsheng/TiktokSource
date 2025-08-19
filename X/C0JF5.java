package X;

import android.view.animation.Animation;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JF5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JF5 extends C0JF7 {
    public final /* synthetic */ C0JF1 a;

    public C0JF5(C0JF1 c0jf1) {
        this.a = c0jf1;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JF6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.LIZIZ(3);
            }
        });
    }
}
