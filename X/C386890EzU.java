package X;

import Y.AObjectS0S1202100_8;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.dux.compose.notification.DuxBasicPopupKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* renamed from: X.0EzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386890EzU {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, final String text, long j, Function0<Unit> function0, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Function0<Unit> function02 = function0;
        long duration = j;
        final InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        Intrinsics.checkNotNullParameter(text, "text");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(481399220);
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
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0 && composerImplLJIJJLI.LJJIIJZLJL(duration)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i3 |= i7;
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function02)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        if ((i3 & 1171) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else {
                if (i8 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
                if ((i2 & 4) != 0) {
                    Duration.Companion companion = Duration.Companion;
                    duration = DurationKt.toDuration(3000, DurationUnit.MILLISECONDS);
                    i3 &= -897;
                }
                if (i9 != 0) {
                    function02 = null;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            int i10 = i3 >> 6;
            DuxBasicPopupKt.LIZ(duration, function02, null, 0.0f, C0FTM.LIZIZ(composerImplLJIJJLI, 759258229, new Function3<InterfaceC387730F2a, C0F5S, Integer, Unit>() { // from class: X.0F1N
                @Override // kotlin.jvm.functions.Function3
                public final Unit invoke(InterfaceC387730F2a DuxBasicPopup, C0F5S c0f5s2, Integer num) {
                    C0F5S c0f5s3 = c0f5s2;
                    int iIntValue = num.intValue();
                    Intrinsics.checkNotNullParameter(DuxBasicPopup, "$this$DuxBasicPopup");
                    if ((iIntValue & 17) == 16 && c0f5s3.LJIIZILJ()) {
                        c0f5s3.LJIJ();
                    } else {
                        InterfaceC387190Ezy interfaceC387190EzyLJ = PaddingKt.LJ(C0F1W.LIZIZ(C0F3T.LIZ(interfaceC387190Ezy2, C388840F6h.LIZ), C0F6K.LIZ(c0f5s3).LJFF(), C0F40.LIZ), 16, 10);
                        C0F24.LIZ.getClass();
                        C0F1P c0f1p = C0F1O.LJFF;
                        String str = text;
                        c0f5s3.LJIILJJIL(733328855);
                        C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, c0f5s3);
                        c0f5s3.LJIILJJIL(-1323940314);
                        int iLIZ = C0F5V.LIZ(c0f5s3);
                        C0FRQ c0frqLJIIIZ = c0f5s3.LJIIIZ();
                        ComposeUiNode.LJFF.getClass();
                        Function0<ComposeUiNode> function03 = ComposeUiNode.Companion.LIZIZ;
                        ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJ);
                        if (c0f5s3.LJIL() instanceof C1IP8) {
                            c0f5s3.LJIIJ();
                            if (c0f5s3.LJIIL()) {
                                c0f5s3.LJIIIIZZ(function03);
                            } else {
                                c0f5s3.LJFF();
                            }
                            C388350F4k.LIZ(c0f5s3, c0fh2LIZJ, ComposeUiNode.Companion.LJ);
                            C388350F4k.LIZ(c0f5s3, c0frqLJIIIZ, ComposeUiNode.Companion.LIZLLL);
                            Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                            if (c0f5s3.LJIIL() || !Intrinsics.areEqual(c0f5s3.LJII(), Integer.valueOf(iLIZ))) {
                                c0f5s3.LJIILIIL(Integer.valueOf(iLIZ));
                                c0f5s3.LJJI(Integer.valueOf(iLIZ), function2);
                            }
                            composableLambdaImplLIZ.invoke(new C0F4V(c0f5s3), c0f5s3, 0);
                            c0f5s3.LJIILJJIL(2058660585);
                            TextKt.LIZ(str, null, C0F6K.LIZ(c0f5s3).LIZIZ(), C0FIE.LIZJ(14), null, C387540F1h.b, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0f5s3, 199680, 0, 131026);
                            c0f5s3.LJJIJIIJI();
                            c0f5s3.LJIJJ();
                            c0f5s3.LJJIJIIJI();
                            c0f5s3.LJJIJIIJI();
                        } else {
                            C0F5V.LIZIZ();
                            throw null;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }), composerImplLJIJJLI, (i10 & 14) | 24576 | (i10 & 112), 12);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS0S1202100_8(interfaceC387190Ezy2, text, duration, function02, i, i2, 0);
        }
    }
}
