package X;

import com.bytedance.android.chainlog.ChainLogLevel;
import com.ss.android.ugc.aweme.horizon.playcontrol.StrategyResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657490t7o implements InterfaceC1657480t7n {
    public final InterfaceC1657510t7q LIZ;
    public C1664430tJ0 LIZIZ;
    public InterfaceC1657330t7Y<?> LIZJ;

    @Override // X.InterfaceC1657480t7n
    public final InterfaceC1657330t7Y<?> LIZ() {
        return this.LIZJ;
    }

    public C1657490t7o(InterfaceC1657510t7q chainLogNodeOwner) {
        Intrinsics.checkNotNullParameter(chainLogNodeOwner, "chainLogNodeOwner");
        this.LIZ = chainLogNodeOwner;
    }

    @Override // X.InterfaceC1657480t7n
    public final void LIZIZ(String subMsg) {
        Intrinsics.checkNotNullParameter(subMsg, "subMsg");
        C1664430tJ0 c1664430tJ0 = this.LIZIZ;
        if (c1664430tJ0 != null) {
            c1664430tJ0.LIZIZ(subMsg);
        }
    }

    public final void LIZLLL(C04T2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ChainLogLevel chainLogLevel = ChainLogLevel.INFO;
        String simpleName = state.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C1664430tJ0 c1664430tJ0LIZ = C1657840t8N.LIZ(chainLogLevel, "FeedPhotosPlayControlTrace", simpleName, C1670350tSY.LIZ);
        InterfaceC1661380tE5 interfaceC1661380tE5LJJII = this.LIZ.LJJII();
        if (interfaceC1661380tE5LJJII != null) {
            C1661370tE4.LIZ(interfaceC1661380tE5LJJII, c1664430tJ0LIZ);
        }
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "state", state.toString());
        this.LIZIZ = c1664430tJ0LIZ;
    }

    public final void LIZJ(InterfaceC1657330t7Y<?> interfaceC1657330t7Y, StrategyResult strategyResult) {
        if (interfaceC1657330t7Y == null) {
            C1664430tJ0 c1664430tJ0 = this.LIZIZ;
            if (c1664430tJ0 != null) {
                c1664430tJ0.LIZIZ("no strategy intercepted!");
            }
        } else {
            C1664430tJ0 c1664430tJ02 = this.LIZIZ;
            if (c1664430tJ02 != null) {
                C1664430tJ0.LIZ(c1664430tJ02, "strategy", interfaceC1657330t7Y.getClass().getSimpleName());
            }
            C1664430tJ0 c1664430tJ03 = this.LIZIZ;
            if (c1664430tJ03 != null) {
                C1664430tJ0.LIZ(c1664430tJ03, "result", strategyResult);
            }
        }
        this.LIZJ = null;
        C1664430tJ0 c1664430tJ04 = this.LIZIZ;
        if (c1664430tJ04 != null) {
            c1664430tJ04.LIZLLL();
        }
    }
}
