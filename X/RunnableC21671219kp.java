package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.19kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class RunnableC21671219kp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C21669919kc a;

    @Override // java.lang.Runnable
    public final void run() {
        C21669919kc c21669919kc = this.a;
        C21661019jB c21661019jB = c21669919kc.LJ;
        if (c21661019jB != null) {
            if (c21669919kc.LJIIIIZZ) {
                c21669919kc.LJI.LIZIZ(c21661019jB);
            } else {
                ((ArrayList) c21669919kc.LJII).add(c21661019jB);
            }
            C21669919kc c21669919kc2 = this.a;
            c21669919kc2.LJ = null;
            c21669919kc2.LJI.LIZ();
        }
    }

    public RunnableC21671219kp(C21669919kc c21669919kc) {
        this.a = c21669919kc;
    }
}
