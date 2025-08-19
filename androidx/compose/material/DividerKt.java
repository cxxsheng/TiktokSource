package androidx.compose.material;

import X.C0F1W;
import X.C0F3W;
import X.C0F40;
import X.C0F5M;
import X.C0F5S;
import X.C0FBA;
import X.C1IOV;
import X.C385010EwS;
import X.C386750EzG;
import X.InterfaceC371120Ea3;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public final class DividerKt {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, long j, float f, float f2, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        InterfaceC387190Ezy interfaceC387190EzyLJII;
        float density;
        int i7;
        final float f3 = f2;
        final float f4 = f;
        final long jLIZIZ = j;
        final InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1249392198);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            if ((i2 & 2) == 0 && composerImplLJIJJLI.LJJIIJZLJL(jLIZIZ)) {
                i7 = 32;
            } else {
                i7 = 16;
            }
            i3 |= i7;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            if (composerImplLJIJJLI.LJJIII(f4)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (composerImplLJIJJLI.LJJIII(f3)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        if ((i3 & 5851) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
            } else {
                if (i8 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
                if ((i2 & 2) != 0) {
                    jLIZIZ = C0FBA.LIZIZ(C0F5M.LIZ(composerImplLJIJJLI).LIZ(), 0.12f);
                }
                if (i9 != 0) {
                    f4 = 1;
                }
                if (i10 != 0) {
                    f3 = 0;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            if (f3 == 0.0f) {
                interfaceC387190EzyLJII = InterfaceC387190Ezy.LIZ;
            } else {
                interfaceC387190EzyLJII = PaddingKt.LJII(InterfaceC387190Ezy.LIZ, f3, 0.0f, 0.0f, 0.0f, 14);
            }
            composerImplLJIJJLI.LJIILJJIL(1228914189);
            if (C386750EzG.LIZIZ(f4, 0.0f)) {
                density = 1.0f / ((InterfaceC371120Ea3) composerImplLJIJJLI.LJIILLIIL(CompositionLocalsKt.LJ)).getDensity();
            } else {
                density = f4;
            }
            composerImplLJIJJLI.LJJJJ(false);
            BoxKt.LIZ(C0F1W.LIZIZ(C0F3W.LJ(C0F3W.LIZLLL(interfaceC387190Ezy2.LJIIIZ(interfaceC387190EzyLJII)), density), jLIZIZ, C0F40.LIZ), composerImplLJIJJLI, 0);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.material.DividerKt$Divider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    DividerKt.LIZ(interfaceC387190Ezy2, jLIZIZ, f4, f3, c0f5s2, C385010EwS.LIZ(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
