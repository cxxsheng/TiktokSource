package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0OZY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C625990OaA c;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            Iterator it = ((ArrayList) this.c.LJIIJ).iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(this.b)) {
                    return;
                }
            }
            ((ArrayList) this.c.LJIIJ).add(this.b);
        } else {
            Iterator it2 = ((ArrayList) this.c.LJIIJ).iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).equals(this.b)) {
                    ((ArrayList) this.c.LJIIJ).remove(this.b);
                }
            }
            return;
        }
        this.c.LIZIZ.postDelayed(new Runnable() { // from class: X.0OZZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.LJFF();
            }
        }, 1000L);
    }

    public C0OZY(C625990OaA c625990OaA, boolean z, String str) {
        this.c = c625990OaA;
        this.a = z;
        this.b = str;
    }
}
