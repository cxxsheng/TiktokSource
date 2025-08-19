package androidx.compose.foundation.lazy.layout;

import X.C0EV9;
import X.C0F0S;
import X.C0F2J;
import X.C0F2Y;
import X.C0F43;
import X.C0F5S;
import X.C0FTM;
import X.C1IOV;
import X.C388910F6o;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import androidx.compose.runtime.ComposerImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS186S0400000_8;
import kotlin.jvm.internal.ALambdaS3S0402000_8;

/* loaded from: classes54.dex */
public final class LazyLayoutKt {
    public static final void LIZ(Function0<? extends C0F2J> function0, InterfaceC387190Ezy interfaceC387190Ezy, C0F0S c0f0s, Function2<? super C0F2Y, ? super C0F43, ? extends InterfaceC387300F0j> function2, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        C0F0S c0f0s2 = c0f0s;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(2002163445);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function0)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0f0s2)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function2)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i3 & 5851) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i8 != 0) {
                interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
            }
            if (i9 != 0) {
                c0f0s2 = null;
            }
            LazySaveableStateHolderKt.LIZ(C0FTM.LIZIZ(composerImplLJIJJLI, -1488997347, new ALambdaS186S0400000_8(c0f0s2, (C0F0S) interfaceC387190Ezy2, (InterfaceC387190Ezy) function2, (Function2<? super C0F2Y, ? super C0F43, ? extends InterfaceC387300F0j>) C388910F6o.LJIIJJI(function0, composerImplLJIJJLI), (C0EV9<? extends Function0<? extends C0F2J>>) 1)), composerImplLJIJJLI, 6);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS3S0402000_8((Function0) function0, (Function0<? extends C0F2J>) interfaceC387190Ezy2, (InterfaceC387190Ezy) c0f0s2, (C0F0S) function2, (Function2<? super C0F2Y, ? super C0F43, ? extends InterfaceC387300F0j>) i, i2, 0);
        }
    }
}
