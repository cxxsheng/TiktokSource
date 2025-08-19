package X;

import com.ss.android.ugc.aweme.rips.State;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1725830uu2<State extends State> implements InterfaceC1713350uZu<State> {
    public final State LIZ;
    public final State LIZIZ;

    @Override // X.InterfaceC1713350uZu
    public void LIZ(Function2<? super State, ? super State, Unit> block) {
        State state;
        Intrinsics.checkNotNullParameter(block, "block");
        State state2 = this.LIZ;
        if (state2 != null && (state = this.LIZIZ) != null) {
            block.invoke(state2, state);
        }
    }

    public C1725830uu2(State state, State state2) {
        this.LIZ = state;
        this.LIZIZ = state2;
    }
}
