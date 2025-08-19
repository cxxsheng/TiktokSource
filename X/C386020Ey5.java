package X;

import androidx.compose.animation.core.RepeatMode;
import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Ey5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386020Ey5 {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, Integer num, C0FBA c0fba, float f, C0F5S c0f5s, final int i, final int i2) {
        final C0FBA c0fba2;
        final Integer num2 = num;
        final float f2 = f;
        final InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1999452301);
        if ((i & 1) == 0 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
            c0fba2 = c0fba;
        } else {
            if ((i2 & 1) != 0) {
                interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
            }
            c0fba2 = null;
            if ((i2 & 2) != 0) {
                num2 = null;
            }
            if ((i2 & 4) == 0) {
                c0fba2 = c0fba;
            }
            if ((i2 & 8) != 0) {
                f2 = Float.NaN;
            }
            C385990Ey2.LIZ(C385990Ey2.LIZJ(0, composerImplLJIJJLI, ""), 360.0f, C386030Ey6.LIZ(C386030Ey6.LIZJ(1000, 0, C370850EZc.LIZIZ, 2), RepeatMode.Restart, 4), "", composerImplLJIJJLI, 29112, 0);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2() { // from class: X.0Ey7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC387190Ezy interfaceC387190Ezy3 = interfaceC387190Ezy2;
                    Integer num3 = num2;
                    C0FBA c0fba3 = c0fba2;
                    float f3 = f2;
                    int i3 = i;
                    int i4 = i2;
                    ((Integer) obj2).intValue();
                    C386020Ey5.LIZ(interfaceC387190Ezy3, num3, c0fba3, f3, (C0F5S) obj, C385010EwS.LIZ(i3 | 1), i4);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
