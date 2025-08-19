package X;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.LayoutDirection;

/* renamed from: X.0F3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388200F3v {
    public static final float LIZ = 30;
    public static final InterfaceC387190Ezy LIZIZ;
    public static final InterfaceC387190Ezy LIZJ;

    static {
        C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
        LIZIZ = C0F3T.LIZ(c387180Ezx, new InterfaceC388400F4p() { // from class: X.0F3w
            @Override // X.InterfaceC388400F4p
            public final AbstractC388390F4o LIZ(long j, LayoutDirection layoutDirection, InterfaceC371120Ea3 interfaceC371120Ea3) {
                float fLJJIJIIJIL = interfaceC371120Ea3.LJJIJIIJIL(C388200F3v.LIZ);
                return new C388240F3z(new C370530EXw(0.0f, -fLJJIJIIJIL, C387000Ezf.LIZLLL(j), C387000Ezf.LIZIZ(j) + fLJJIJIIJIL));
            }
        });
        LIZJ = C0F3T.LIZ(c387180Ezx, new InterfaceC388400F4p() { // from class: X.0F3x
            @Override // X.InterfaceC388400F4p
            public final AbstractC388390F4o LIZ(long j, LayoutDirection layoutDirection, InterfaceC371120Ea3 interfaceC371120Ea3) {
                float fLJJIJIIJIL = interfaceC371120Ea3.LJJIJIIJIL(C388200F3v.LIZ);
                return new C388240F3z(new C370530EXw(-fLJJIJIIJIL, 0.0f, C387000Ezf.LIZLLL(j) + fLJJIJIIJIL, C387000Ezf.LIZIZ(j)));
            }
        });
    }

    public static final InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy, Orientation orientation) {
        InterfaceC387190Ezy interfaceC387190Ezy2;
        if (orientation == Orientation.Vertical) {
            interfaceC387190Ezy2 = LIZJ;
        } else {
            interfaceC387190Ezy2 = LIZIZ;
        }
        return interfaceC387190Ezy.LJIIIZ(interfaceC387190Ezy2);
    }
}
