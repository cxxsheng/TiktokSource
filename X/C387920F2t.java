package X;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.dux.compose.capability.DuxLottieKt;
import com.bytedance.kmp.image.KImage_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387920F2t {
    public static final void LIZ(boolean z, boolean z2, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        final boolean z3 = z;
        final boolean z4 = z2;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(924088291);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJJII(z3)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJJII(z4)) {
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
                z3 = true;
            }
            if (i7 != 0) {
                z4 = false;
            }
            if (z3) {
                if (!z4) {
                    composerImplLJIJJLI.LJIILJJIL(-916697413);
                    C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
                    InterfaceC387190Ezy interfaceC387190EzyLJII = C0F3W.LJII(c387180Ezx, 32);
                    composerImplLJIJJLI.LJIILJJIL(733328855);
                    C0F24.LIZ.getClass();
                    C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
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
                        C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ, ComposeUiNode.Companion.LJ);
                        C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                        Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                        if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                            composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                            composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function2);
                        }
                        composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                        composerImplLJIJJLI.LJIILJJIL(2058660585);
                        Intrinsics.checkNotNullParameter(C385250Ewq.LIZ, "<this>");
                        KImage_androidKt.LIZ(new C0F84((C389280F7z) C2405561IzX.LIZJ.getValue()), null, null, null, C0F3W.LJII(c387180Ezx, 36), composerImplLJIJJLI, 24576, 14);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(true);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                    } else {
                        C0F5V.LIZIZ();
                        throw null;
                    }
                } else {
                    composerImplLJIJJLI.LJIILJJIL(-916436610);
                    float f = 32;
                    DuxLottieKt.LIZ("double_color_ball_animation.json", f, f, null, composerImplLJIJJLI, 438, 8);
                    composerImplLJIJJLI.LJJJJ(false);
                }
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2() { // from class: X.0F2u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    boolean z5 = z3;
                    boolean z6 = z4;
                    int i8 = i;
                    int i9 = i2;
                    ((Integer) obj2).intValue();
                    C387920F2t.LIZ(z5, z6, (C0F5S) obj, C385010EwS.LIZ(i8 | 1), i9);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
