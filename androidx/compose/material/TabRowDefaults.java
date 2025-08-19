package androidx.compose.material;

import X.C0F5S;
import X.C0FBA;
import X.C1IOV;
import X.C385010EwS;
import X.InterfaceC387190Ezy;
import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public final class TabRowDefaults {
    public static final TabRowDefaults LIZ = new TabRowDefaults();
    public static final float LIZIZ = 1;

    public final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, float f, long j, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long jLIZIZ = j;
        float f2 = f;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(910934799);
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
            if ((i2 & 2) == 0 && composerImplLJIJJLI.LJJIII(f2)) {
                i7 = 32;
            } else {
                i7 = 16;
            }
            i3 |= i7;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0 && composerImplLJIJJLI.LJJIIJZLJL(jLIZIZ)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(this)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i3 & 5851) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else {
                if (i8 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
                if ((i2 & 2) != 0) {
                    f2 = LIZIZ;
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jLIZIZ = C0FBA.LIZIZ(((C0FBA) composerImplLJIJJLI.LJIILLIIL(ContentColorKt.LIZ)).LIZ, 0.12f);
                    i3 &= -897;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            DividerKt.LIZ(interfaceC387190Ezy2, jLIZIZ, f2, 0.0f, composerImplLJIJJLI, (i3 & 14) | ((i3 >> 3) & 112) | ((i3 << 3) & 896), 8);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            final InterfaceC387190Ezy interfaceC387190Ezy3 = interfaceC387190Ezy2;
            final float f3 = f2;
            final long j2 = jLIZIZ;
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.material.TabRowDefaults$Divider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    this.$tmp0_rcvr.LIZ(interfaceC387190Ezy3, f3, j2, c0f5s2, C385010EwS.LIZ(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
