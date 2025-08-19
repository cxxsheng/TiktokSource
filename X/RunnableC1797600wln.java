package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1797600wln implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1797540wlh a;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.a.LIZ;
        if (view == null) {
            return;
        }
        view.clearAnimation();
        view.startAnimation(this.a.LIZLLL);
    }

    public RunnableC1797600wln(C1797540wlh c1797540wlh) {
        this.a = c1797540wlh;
    }
}
