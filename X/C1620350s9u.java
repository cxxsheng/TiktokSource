package X;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620350s9u implements InterfaceC1620430sA2 {
    public final C1620340s9t LIZ;
    public final C1620320s9r LIZIZ;
    public Function2<? super String, ? super C1594080rTX, Unit> LIZJ;

    @Override // X.InterfaceC1620430sA2
    public final void LIZIZ(C1620460sA5<Object> factor, Object oldState, Object newState) {
        Intrinsics.checkNotNullParameter(factor, "factor");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    public C1620350s9u() {
        C1620340s9t c1620340s9t = new C1620340s9t();
        this.LIZ = c1620340s9t;
        this.LIZIZ = new C1620320s9r(c1620340s9t);
    }

    @Override // X.InterfaceC1620430sA2
    public final void LIZJ(C1620000s9L scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1620340s9t c1620340s9t = this.LIZ;
        String name = scene.LIZIZ();
        c1620340s9t.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        c1620340s9t.LIZIZ.get(name);
    }

    @Override // X.InterfaceC1620430sA2
    public final void LIZ(InterfaceC1620450sA4 strategy, C1594080rTX newResult, Map stateMap) {
        InterfaceC1620630sAM interfaceC1620630sAM;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(newResult, "newResult");
        Intrinsics.checkNotNullParameter(stateMap, "stateMap");
        C1620340s9t c1620340s9t = this.LIZ;
        String name = strategy.LIZLLL();
        c1620340s9t.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        C1620480sA7 c1620480sA7 = c1620340s9t.LIZJ.get(name);
        if (c1620480sA7 != null && (interfaceC1620630sAM = c1620480sA7.LIZIZ) != null) {
            interfaceC1620630sAM.LIZ(newResult);
        }
        Function2<? super String, ? super C1594080rTX, Unit> function2 = this.LIZJ;
        if (function2 != null) {
            function2.invoke(strategy.LIZLLL(), newResult);
        }
    }
}
