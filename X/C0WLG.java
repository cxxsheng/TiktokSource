package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WLG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WLG implements Runnable {
    public CallbackRunnable _d_p;
    public final C0WLJ a;
    public boolean b;

    @Override // java.lang.Runnable
    public final void run() {
        C0WLJ c0wlj;
        if (this.b && (c0wlj = this.a) != null) {
            c0wlj.LIZ();
        }
        this.b = false;
    }

    public C0WLG(C0WLJ c0wlj) {
        this.a = c0wlj;
    }
}
