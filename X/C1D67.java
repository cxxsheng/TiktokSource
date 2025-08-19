package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1D67, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D67 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list, C1D69 c1d69) {
        if (c1d69 instanceof C1D6A) {
            if (c1d69 instanceof C1D68) {
                C1D68 c1d68 = (C1D68) c1d69;
                LIZ(list, c1d68.LIZ);
                LIZ(list, c1d68.LIZIZ);
                return;
            } else if (c1d69 instanceof C1D6C) {
                c1d69.getClass();
                LIZ(list, null);
                LIZ(list, null);
                return;
            } else {
                if (!(c1d69 instanceof C1D6B)) {
                    return;
                }
                c1d69.getClass();
                LIZ(list, null);
                return;
            }
        }
        if (!(c1d69 instanceof C1D5L)) {
            return;
        }
        ((ArrayList) list).add(c1d69);
    }
}
