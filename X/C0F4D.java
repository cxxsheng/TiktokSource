package X;

import androidx.compose.ui.draw.PainterElement;
import androidx.compose.ui.graphics.painter.Painter;

/* renamed from: X.0F4D, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F4D {
    public static InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy, Painter painter, C0F24 c0f24, C0F4O c0f4o, float f, C0FD9 c0fd9, int i) {
        boolean z;
        C0FD9 c0fd92 = c0fd9;
        float f2 = f;
        C0F4O c0f4o2 = c0f4o;
        C0F24 c0f242 = c0f24;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            C0F24.LIZ.getClass();
            c0f242 = C0F1O.LJFF;
        }
        if ((i & 8) != 0) {
            C0F4O.LIZ.getClass();
            c0f4o2 = C0F4J.LIZLLL;
        }
        if ((i & 16) != 0) {
            f2 = 1.0f;
        }
        if ((i & 32) != 0) {
            c0fd92 = null;
        }
        return interfaceC387190Ezy.LJIIIZ(new PainterElement(painter, z, c0f242, c0f4o2, f2, c0fd92));
    }
}
