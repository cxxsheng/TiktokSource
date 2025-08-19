package X;

import android.app.Activity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0x1J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1807220x1J implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1807180x1F a;

    @Override // java.lang.Runnable
    public final void run() {
        C1807180x1F c1807180x1F = this.a;
        if (c1807180x1F.LIZIZ != null && c1807180x1F.LIZJ) {
            c1807180x1F.LIZJ = false;
            Activity activity = c1807180x1F.LIZ;
            if (activity != null && !activity.isFinishing()) {
                this.a.LIZIZ.dismiss();
            }
            InterfaceC1807230x1K interfaceC1807230x1K = this.a.LIZLLL;
            if (interfaceC1807230x1K != null) {
                interfaceC1807230x1K.onHide();
            }
        }
    }

    public RunnableC1807220x1J(C1807180x1F c1807180x1F) {
        this.a = c1807180x1F;
    }
}
