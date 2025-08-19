package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.Reason;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.State;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.Type;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461340o1R extends AbstractC1461350o1S {
    public final AbstractC1461350o1S LIZLLL;
    public final AbstractC1461350o1S LJ;
    public final C1459130nxs LJFF;

    @Override // X.AbstractC1461350o1S
    public final Type LIZLLL() {
        return Type.SWITCH;
    }

    @Override // X.AbstractC1461350o1S
    public final void LIZJ() {
        this.LIZLLL.LIZ(new InterfaceC1461410o1Y() { // from class: X.0o1T
            @Override // X.InterfaceC1461410o1Y
            public final void LIZ(AbstractC1461350o1S task) {
                Intrinsics.checkNotNullParameter(task, "task");
                Reason reason = Reason.NONE;
            }

            @Override // X.InterfaceC1461410o1Y
            public final void LIZIZ(AbstractC1461350o1S task) {
                Intrinsics.checkNotNullParameter(task, "task");
                C1461340o1R c1461340o1R = this.LIZ;
                State state = State.EXECUTING;
                c1461340o1R.getClass();
                Intrinsics.checkNotNullParameter(state, "<set-?>");
                c1461340o1R.LIZ = state;
                C1461340o1R c1461340o1R2 = this.LIZ;
                if (c1461340o1R2.LIZIZ == Reason.CLEAR) {
                    return;
                }
                Iterator it = ((ArrayList) c1461340o1R2.LIZJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1461410o1Y) it.next()).LIZIZ(c1461340o1R2);
                }
            }
        });
        this.LIZLLL.LIZJ();
        MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0o1W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1461340o1R c1461340o1R = this.a;
                c1461340o1R.LJ.LIZ(new InterfaceC1461410o1Y() { // from class: X.0o1V
                    @Override // X.InterfaceC1461410o1Y
                    public final void LIZIZ(AbstractC1461350o1S task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                    }

                    @Override // X.InterfaceC1461410o1Y
                    public final void LIZ(AbstractC1461350o1S task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                        C1461340o1R c1461340o1R2 = c1461340o1R;
                        if (c1461340o1R2.LIZIZ == Reason.CLEAR) {
                            return;
                        }
                        State state = State.DONE;
                        Intrinsics.checkNotNullParameter(state, "<set-?>");
                        c1461340o1R2.LIZ = state;
                        C1461340o1R c1461340o1R3 = c1461340o1R;
                        Iterator it = ((ArrayList) c1461340o1R3.LIZJ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1461410o1Y) it.next()).LIZ(c1461340o1R3);
                        }
                    }
                });
                this.a.LJ.LIZJ();
            }
        }, Math.max(this.LJFF.LJFF, 100L));
    }

    @Override // X.AbstractC1461350o1S
    public final void LIZIZ(Reason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZLLL.LIZIZ(reason);
        this.LJ.LIZIZ(reason);
    }

    public C1461340o1R(AbstractC1461350o1S pre, AbstractC1461350o1S next, C1459130nxs duration) {
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.LIZLLL = pre;
        this.LJ = next;
        this.LJFF = duration;
    }
}
