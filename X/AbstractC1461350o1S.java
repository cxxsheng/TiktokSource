package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.Reason;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.State;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o1S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1461350o1S {
    public State LIZ = State.INIT;
    public Reason LIZIZ = Reason.NONE;
    public final List<InterfaceC1461410o1Y> LIZJ = new ArrayList();

    public abstract void LIZIZ(Reason reason);

    public abstract void LIZJ();

    public abstract Type LIZLLL();

    public final void LIZ(InterfaceC1461410o1Y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZJ).add(listener);
    }
}
