package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Oed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C628760Oed extends AbstractC629200OfL {
    public int a;
    public int b;
    public int c;
    public int d;
    public final Handler e;
    public boolean f;
    public boolean g;

    public synchronized void LJIIIIZZ() {
        final C628500OeD c628500OeD = (C628500OeD) this;
        C2268641DkB.LIZ(this.e, new Runnable() { // from class: X.0Of3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c628500OeD.d = 2;
            }
        });
    }

    public C628760Oed(Handler handler) {
        this.e = handler;
    }
}
