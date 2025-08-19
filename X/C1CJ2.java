package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CJ2, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CJ2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1CJ0 a;

    @Override // java.lang.Runnable
    public final void run() {
        C1CJ0 c1cj0 = this.a;
        c1cj0.f4629m = null;
        c1cj0.drawableStateChanged();
    }

    public C1CJ2(C1CJ0 c1cj0) {
        this.a = c1cj0;
    }
}
