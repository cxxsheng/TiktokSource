package androidx.compose.foundation.lazy.layout;

import X.C0F5S;
import X.C0FAB;
import X.C0FAC;
import X.C0FAH;
import X.C0FTM;
import X.C1IOV;
import X.C385940Exx;
import X.InterfaceC388110F3m;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class LazySaveableStateHolderKt {
    public static final void LIZ(Function3<? super InterfaceC388110F3m, ? super C0F5S, ? super Integer, Unit> function3, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(674185128);
        if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function3)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C385940Exx c385940Exx = SaveableStateRegistryKt.LIZ;
            C0FAC c0fac = (C0FAC) composerImplLJIJJLI.LJIILLIIL(c385940Exx);
            LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) C0FAB.LIZ(new Object[]{c0fac}, new C0FAH(AFLambdaS421S0000000_8.get$arr$(22), new ALambdaS892S0100000_8(c0fac, 31)), new ALambdaS839S0100000_8(c0fac, 25), composerImplLJIJJLI, 4);
            CompositionLocalKt.LIZ(c385940Exx.LIZIZ(lazySaveableStateHolder), C0FTM.LIZIZ(composerImplLJIJJLI, 1863926504, new ALambdaS584S0200000_8(lazySaveableStateHolder, (LazySaveableStateHolder) function3, (Function3<? super InterfaceC388110F3m, ? super C0F5S, ? super Integer, Unit>) 4)), composerImplLJIJJLI, 56);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(function3, (Function3<? super InterfaceC388110F3m, ? super C0F5S, ? super Integer, Unit>) i, 4);
        }
    }
}
