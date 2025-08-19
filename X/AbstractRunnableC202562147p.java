package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.147p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractRunnableC202562147p implements Runnable, InterfaceC202597148y {
    public CallbackRunnable _d_p;
    public C202549147c a;
    public C148T b;

    public abstract void LIZ(C202549147c c202549147c);

    @Override // X.InterfaceC202597148y
    public final void recycle() {
        this.a = null;
        this.b = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LIZ(this.a);
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        C147S c147s = AnonymousClass1477.e;
        if (c147s != null) {
            c147s.LIZJ(this.a);
        }
        C147S c147s2 = AnonymousClass1477.e;
        if (c147s2 != null) {
            c147s2.LIZJ(this);
        }
    }
}
