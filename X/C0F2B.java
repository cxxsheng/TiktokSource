package X;

import Y.AObjectS0S1212000_8;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F2B, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F2B {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, String text, boolean z, Function0<Unit> onCommited, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onCommited, "onCommited");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1758798149);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(text)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJJII(z)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onCommited)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i3 & 1171) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i8 != 0) {
                interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
            }
            InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(C0F3W.LIZLLL(C0F3W.LJ(C0F1W.LIZIZ(interfaceC387190Ezy2, C0FBA.LIZLLL, C0F40.LIZ), 86)), 0.0f, 8, 0.0f, 0.0f, 13);
            composerImplLJIJJLI.LJIILJJIL(693286680);
            C0F3J c0f3j = C0F3B.LIZ;
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZ = C388640F5n.LIZ(c0f3j, C0F1O.LJIIIZ, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJII);
            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                composerImplLJIJJLI.LJIIJ();
                if (composerImplLJIJJLI.LJJJI) {
                    composerImplLJIJJLI.LJIIIIZZ(function0);
                } else {
                    composerImplLJIJJLI.LJFF();
                }
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                C0F2C.LIZ(null, text, z, onCommited, composerImplLJIJJLI, (i3 & 112) | (i3 & 896) | (i3 & 7168), 1);
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(true);
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS0S1212000_8(interfaceC387190Ezy2, text, z, onCommited, i, i2, 1);
        }
    }
}
