package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0j1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1269380j1p implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1269340j1l a;

    public RunnableC1269380j1p(C1269340j1l c1269340j1l) {
        this.a = c1269340j1l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!C1269390j1q.LIZ) {
            C1269190j1W c1269190j1W = C1269200j1X.LIZ;
            C1269200j1X.LIZ(C1269190j1W.LIZ(C1269200j1X.LIZ, true, 30));
        } else {
            C1269340j1l c1269340j1l = this.a;
            c1269340j1l.LJII.postDelayed(new RunnableC1269380j1p(c1269340j1l), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
    }
}
