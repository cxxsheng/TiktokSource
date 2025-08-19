package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ITC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ITC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0ITB a;

    public C0ITC(C0ITB c0itb) {
        this.a = c0itb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZIZ.invoke();
        C0ITB c0itb = this.a;
        ((Handler) c0itb.LIZ.getValue()).postDelayed(new C0ITC(c0itb), 60000L);
    }
}
