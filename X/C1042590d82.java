package X;

import java.util.List;

/* renamed from: X.0d82, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042590d82 {
    public static C1042550d7y LIZ(long j) {
        List<C1042550d7y> listLIZIZ;
        C1042600d83.LIZ.getClass();
        C1042610d84 c1042610d84LIZ = C1042600d83.LIZ();
        if (c1042610d84LIZ != null && (listLIZIZ = c1042610d84LIZ.LIZIZ()) != null) {
            for (C1042550d7y c1042550d7y : listLIZIZ) {
                List<Long> listLIZLLL = c1042550d7y.LIZLLL();
                if (listLIZLLL != null && listLIZLLL.contains(Long.valueOf(j))) {
                    return c1042550d7y;
                }
            }
            return null;
        }
        return null;
    }
}
