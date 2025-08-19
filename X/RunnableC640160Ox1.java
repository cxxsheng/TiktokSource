package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Ox1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC640160Ox1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ C640610Oxk c;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            if (this.b) {
                this.c.LJIJJ++;
                return;
            } else {
                this.c.LJIL++;
                return;
            }
        }
        if (this.b) {
            this.c.LJIJJLI++;
        } else {
            this.c.LJJ++;
        }
    }

    public RunnableC640160Ox1(C640610Oxk c640610Oxk, boolean z, boolean z2) {
        this.c = c640610Oxk;
        this.a = z;
        this.b = z2;
    }
}
