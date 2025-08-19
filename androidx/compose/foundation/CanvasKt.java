package androidx.compose.foundation;

import X.C0F4Y;
import X.C0F5S;
import X.C1IOV;
import X.C387590F1m;
import X.InterfaceC387190Ezy;
import X.InterfaceC388360F4l;
import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S0201000_8;

/* loaded from: classes54.dex */
public final class CanvasKt {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, Function1<? super InterfaceC388360F4l, Unit> function1, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        int i4;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-932836462);
        if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function1)) {
                i3 = 32;
            } else {
                i3 = 16;
            }
            i2 |= i3;
        }
        if ((i2 & 91) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C0F4Y.LIZ(C387590F1m.LIZ(interfaceC387190Ezy, function1), composerImplLJIJJLI);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(interfaceC387190Ezy, (InterfaceC387190Ezy) function1, (Function1<? super InterfaceC388360F4l, Unit>) i, 2);
        }
    }
}
