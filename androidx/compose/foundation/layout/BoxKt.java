package androidx.compose.foundation.layout;

import X.C0F1O;
import X.C0F24;
import X.C0F3U;
import X.C0F3Y;
import X.C0F45;
import X.C0F5S;
import X.C0F5V;
import X.C0FCX;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C386400Eyh;
import X.C388350F4k;
import X.InterfaceC387190Ezy;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BoxKt {
    public static final BoxMeasurePolicy LIZ;
    public static final BoxKt$EmptyBoxMeasurePolicy$1 LIZIZ;

    static {
        C0F24.LIZ.getClass();
        LIZ = new BoxMeasurePolicy(C0F1O.LIZIZ, false);
        LIZIZ = BoxKt$EmptyBoxMeasurePolicy$1.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0FH2 LIZJ(X.C0F24 r3, boolean r4, X.C0F5S r5) {
        /*
            r0 = 56522820(0x35e7844, float:6.5377995E-37)
            r5.LJIILJJIL(r0)
            X.0F1O r0 = X.C0F24.LIZ
            r0.getClass()
            X.0F1P r0 = X.C0F1O.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L1b
            if (r4 != 0) goto L1b
            androidx.compose.foundation.layout.BoxMeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.LIZ
        L17:
            r5.LJJIJIIJI()
            return r1
        L1b:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            r0 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r5.LJIILJJIL(r0)
            boolean r1 = r5.LJIIJJI(r3)
            boolean r0 = r5.LJIIJJI(r2)
            r0 = r0 | r1
            java.lang.Object r1 = r5.LJII()
            if (r0 != 0) goto L3d
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L45
        L3d:
            androidx.compose.foundation.layout.BoxMeasurePolicy r1 = new androidx.compose.foundation.layout.BoxMeasurePolicy
            r1.<init>(r3, r4)
            r5.LJIILIIL(r1)
        L45:
            r5.LJJIJIIJI()
            X.0FH2 r1 = (X.C0FH2) r1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.BoxKt.LIZJ(X.0F24, boolean, X.0F5S):X.0FH2");
    }

    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-211209833);
        if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy)) {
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
            BoxKt$EmptyBoxMeasurePolicy$1 boxKt$EmptyBoxMeasurePolicy$1 = LIZIZ;
            composerImplLJIJJLI.LJIILJJIL(544976794);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            InterfaceC387190Ezy interfaceC387190EzyLIZ = ComposedModifierKt.LIZ(composerImplLJIJJLI, interfaceC387190Ezy);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            composerImplLJIJJLI.LJIILJJIL(1405779621);
            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                composerImplLJIJJLI.LJIIJ();
                if (composerImplLJIJJLI.LJJJI) {
                    composerImplLJIJJLI.LJIIIIZZ(new ALambdaS839S0100000_8(function0, 18));
                } else {
                    composerImplLJIJJLI.LJFF();
                }
                C388350F4k.LIZ(composerImplLJIJJLI, boxKt$EmptyBoxMeasurePolicy$1, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                C388350F4k.LIZ(composerImplLJIJJLI, interfaceC387190EzyLIZ, ComposeUiNode.Companion.LIZJ);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function2);
                }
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(interfaceC387190Ezy, i, 1);
        }
    }

    public static final void LIZIZ(C0F45 c0f45, C0FCX c0fcx, C0F3U c0f3u, LayoutDirection layoutDirection, int i, int i2, C0F24 c0f24) {
        C0F3Y c0f3y;
        C0F24 c0f242;
        C0F24 c0f243 = c0f24;
        Object objLJJJ = c0f3u.LJJJ();
        if ((objLJJJ instanceof C0F3Y) && (c0f3y = (C0F3Y) objLJJJ) != null && (c0f242 = c0f3y.n) != null) {
            c0f243 = c0f242;
        }
        long jLIZ = c0f243.LIZ(C386400Eyh.LIZ(c0fcx.a, c0fcx.b), C386400Eyh.LIZ(i, i2), layoutDirection);
        c0f45.getClass();
        C0F45.LJ(c0fcx, jLIZ, 0.0f);
    }
}
