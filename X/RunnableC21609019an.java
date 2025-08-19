package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19an, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21609019an implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Aweme a;
    public final /* synthetic */ C21606819aR b;

    @Override // java.lang.Runnable
    public final void run() {
        final boolean z;
        C21606819aR c21606819aR = this.b;
        if (!c21606819aR.v) {
            c21606819aR.u++;
            z = true;
        } else {
            c21606819aR.u--;
            z = false;
        }
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new Runnable() { // from class: X.19ar
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC21609019an runnableC21609019an = this.b;
                runnableC21609019an.b.LJJIII(runnableC21609019an.a, z, true);
            }
        }, false));
    }

    public RunnableC21609019an(C21606819aR c21606819aR, Aweme aweme) {
        this.b = c21606819aR;
        this.a = aweme;
    }
}
