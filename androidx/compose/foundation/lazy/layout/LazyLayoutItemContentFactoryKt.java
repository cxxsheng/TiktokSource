package androidx.compose.foundation.lazy.layout;

import X.C0F2J;
import X.C0F5S;
import X.C0FTM;
import X.C1IOV;
import X.InterfaceC388110F3m;
import androidx.compose.runtime.ComposerImpl;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.ALambdaS6S0302000_8;

/* loaded from: classes54.dex */
public final class LazyLayoutItemContentFactoryKt {
    public static final void LIZ(C0F2J c0f2j, Object obj, int i, Object obj2, C0F5S c0f5s, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1439843069);
        if ((i2 & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0f2j)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            i3 = i7 | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(obj)) {
                i6 = 32;
            } else {
                i6 = 16;
            }
            i3 |= i6;
        }
        if ((i2 & 896) == 0) {
            if (composerImplLJIJJLI.LJJIIJ(i)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        if ((i2 & 7168) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(obj2)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 5851) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            ((InterfaceC388110F3m) obj).LJ(obj2, C0FTM.LIZIZ(composerImplLJIJJLI, 980966366, new ALambdaS140S0201000_8(c0f2j, i, obj2, 3)), composerImplLJIJJLI, 568);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS6S0302000_8(c0f2j, obj, i, obj2, i2, 0);
        }
    }
}
