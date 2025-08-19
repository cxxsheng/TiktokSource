package X;

import com.ss.android.ugc.aweme.poi.virgo.TaskStatusAction;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.1GSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2336781GSj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC2336721GSd a;

    public RunnableC2336781GSj(InterfaceC2336721GSd interfaceC2336721GSd) {
        this.a = interfaceC2336721GSd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC2336811GSm c2336821GSn;
        if (C2336801GSl.LIZ(this.a)) {
            this.a.LJ(TaskStatusAction.DISPATCH, null);
            int i = C2336771GSi.LIZ[this.a.LJIIIIZZ().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            c2336821GSn = new C2336831GSo(this.a);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        c2336821GSn = new C2336851GSq(this.a);
                    }
                } else {
                    c2336821GSn = new C2336861GSr(this.a);
                }
            } else {
                c2336821GSn = new C2336821GSn(this.a);
            }
            c2336821GSn.LIZ();
        }
    }
}
