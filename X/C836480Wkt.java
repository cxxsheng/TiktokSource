package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Wkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836480Wkt {
    public final List<C836490Wku> LIZ = new ArrayList();

    public static boolean LIZ(C836490Wku c836490Wku) {
        if (c836490Wku.LIZLLL > 0.0f && c836490Wku.LIZJ > 0.0f) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(float f, float f2, float f3, float f4) {
        ((ArrayList) this.LIZ).add(new C836490Wku(f, f2, f3, f4));
    }
}
