package X;

import Y.AObjectS0S0212000_8;
import Y.AObjectS17S0000000_8;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F36, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F36 {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, boolean z, Function0<Unit> function0, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        Function0<Unit> function02 = function0;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1419644216);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i | i4;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJJII(z)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        if ((i3 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i6 != 0) {
                interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
            }
            if ((i2 & 4) != 0) {
                composerImplLJIJJLI.LJIILJJIL(1123135495);
                Object objLJII = composerImplLJIJJLI.LJII();
                C0F5S.LIZ.getClass();
                if (objLJII == C0F5X.LIZIZ) {
                    objLJII = new AObjectS17S0000000_8(3);
                    composerImplLJIJJLI.LJIILIIL(objLJII);
                }
                function02 = (Function0) objLJII;
                composerImplLJIJJLI.LJJJJ(false);
            }
            InterfaceC387190Ezy interfaceC387190EzyLJII = C0F3W.LJII(interfaceC387190Ezy2, 20);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function03 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJII);
            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                composerImplLJIJJLI.LJIIJ();
                if (composerImplLJIJJLI.LJJJI) {
                    composerImplLJIJJLI.LJIIIIZZ(function03);
                } else {
                    composerImplLJIJJLI.LJFF();
                }
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                if (z) {
                    composerImplLJIJJLI.LJIILJJIL(1168537027);
                    Intrinsics.checkNotNullParameter(C0F33.LIZ, "<this>");
                    ImageKt.LIZ(C0F6I.LIZ((C389280F7z) C0FCM.LJFF.getValue(), composerImplLJIJJLI), "", null, null, null, 0.0f, null, composerImplLJIJJLI, 48, 124);
                    composerImplLJIJJLI.LJJJJ(false);
                } else {
                    composerImplLJIJJLI.LJIILJJIL(1168664933);
                    Intrinsics.checkNotNullParameter(C0F33.LIZ, "<this>");
                    ImageKt.LIZ(C0F6I.LIZ((C389280F7z) C0FCM.LJ.getValue(), composerImplLJIJJLI), "", null, null, null, 0.0f, null, composerImplLJIJJLI, 48, 124);
                    composerImplLJIJJLI.LJJJJ(false);
                }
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
            c1iovLJJJJJL.LIZLLL = new AObjectS0S0212000_8(interfaceC387190Ezy2, z, function02, i, i2, 0);
        }
    }
}
