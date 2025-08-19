package androidx.compose.ui.layout;

import X.C0F43;
import X.C0F4X;
import X.C0F5S;
import X.C0F5V;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C2386641IOd;
import X.C388350F4k;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import X.InterfaceC388100F3l;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS6S0302000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SubcomposeLayoutKt {
    public static final C0F4X LIZ = new Object() { // from class: X.0F4X
        public final String toString() {
            return "ReusedSlotId";
        }
    };

    public static final void LIZ(SubcomposeLayoutState subcomposeLayoutState, InterfaceC387190Ezy interfaceC387190Ezy, Function2<? super InterfaceC388100F3l, ? super C0F43, ? extends InterfaceC387300F0j> function2, C0F5S c0f5s, int i, int i2) {
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-511989831);
        if ((i2 & 2) != 0) {
            interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
        }
        int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
        composerImplLJIJJLI.LJIILJJIL(-1165786124);
        C2386641IOd c2386641IOdLJJIJIL = composerImplLJIJJLI.LJJIJIL();
        composerImplLJIJJLI.LJJIJIIJI();
        InterfaceC387190Ezy interfaceC387190EzyLIZ = ComposedModifierKt.LIZ(composerImplLJIJJLI, interfaceC387190Ezy2);
        C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
        Function0<LayoutNode> function0 = LayoutNode.G;
        composerImplLJIJJLI.LJIILJJIL(1405779621);
        if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
            composerImplLJIJJLI.LJIIJ();
            if (composerImplLJIJJLI.LJJJI) {
                composerImplLJIJJLI.LJIIIIZZ(new ALambdaS839S0100000_8(function0, 43));
            } else {
                composerImplLJIJJLI.LJFF();
            }
            C388350F4k.LIZ(composerImplLJIJJLI, subcomposeLayoutState, subcomposeLayoutState.LIZJ);
            C388350F4k.LIZ(composerImplLJIJJLI, c2386641IOdLJJIJIL, subcomposeLayoutState.LIZLLL);
            C388350F4k.LIZ(composerImplLJIJJLI, function2, subcomposeLayoutState.LJ);
            ComposeUiNode.LJFF.getClass();
            C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
            C388350F4k.LIZ(composerImplLJIJJLI, interfaceC387190EzyLIZ, ComposeUiNode.Companion.LIZJ);
            Function2<ComposeUiNode, Integer, Unit> function22 = ComposeUiNode.Companion.LJFF;
            if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function22);
            }
            composerImplLJIJJLI.LJJJJ(true);
            composerImplLJIJJLI.LJJJJ(false);
            if (!composerImplLJIJJLI.LJIIZILJ()) {
                composerImplLJIJJLI.LJJIIZ(new ALambdaS839S0100000_8(subcomposeLayoutState, 44));
            }
            C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
            if (c1iovLJJJJJL != null) {
                c1iovLJJJJJL.LIZLLL = new ALambdaS6S0302000_8(subcomposeLayoutState, (SubcomposeLayoutState) interfaceC387190Ezy2, (InterfaceC387190Ezy) function2, (Function2<? super InterfaceC388100F3l, ? super C0F43, ? extends InterfaceC387300F0j>) i, i2, 2);
                return;
            }
            return;
        }
        C0F5V.LIZIZ();
        throw null;
    }
}
