package androidx.compose.runtime;

import X.C0F5S;
import X.C1IOV;
import X.C385950Exy;
import X.C385960Exz;
import X.C388910F6o;
import X.C393570FOm;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS140S0201000_8;

/* loaded from: classes54.dex */
public final class CompositionLocalKt {
    public static C385950Exy LIZJ(Function0 function0) {
        C388910F6o.LJIILIIL();
        return new C385950Exy(C385960Exz.LIZ, function0);
    }

    public static final void LIZ(C393570FOm<?> c393570FOm, Function2<? super C0F5S, ? super Integer, Unit> function2, C0F5S c0f5s, int i) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1350970552);
        composerImplLJIJJLI.LJJLJLI(c393570FOm);
        function2.invoke(composerImplLJIJJLI, Integer.valueOf((i >> 3) & 14));
        composerImplLJIJJLI.LJJJJIZL();
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8((C393570FOm) c393570FOm, (C393570FOm<?>) function2, (Function2<? super C0F5S, ? super Integer, Unit>) i, 5);
        }
    }

    public static final void LIZIZ(C393570FOm<?>[] c393570FOmArr, Function2<? super C0F5S, ? super Integer, Unit> function2, C0F5S c0f5s, int i) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1390796515);
        composerImplLJIJJLI.LJJLL(c393570FOmArr);
        function2.invoke(composerImplLJIJJLI, Integer.valueOf((i >> 3) & 14));
        composerImplLJIJJLI.LJJJJJ();
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8((C393570FOm[]) c393570FOmArr, (C393570FOm<?>[]) function2, (Function2<? super C0F5S, ? super Integer, Unit>) i, 4);
        }
    }
}
