package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.147q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202563147q extends AbstractRunnableC202562147p {
    public CallbackRunnable _d_p;

    @Override // X.AbstractRunnableC202562147p
    public final void LIZ(C202549147c c202549147c) {
        C147P.LIZJ(this, "execute");
        C148T c148t = this.b;
        if (c148t != null) {
            if (c148t.LIZ == null) {
                c148t.LIZ();
            }
            if (c148t.LIZ == null) {
                C147P.LIZ("BaseChain", "process() firstNode is null");
            }
            C147P.LIZJ(c148t, "process");
            C147I c147i = c148t.LIZ;
            if (c147i != null) {
                c147i.LIZIZ(c202549147c);
            }
        }
    }
}
