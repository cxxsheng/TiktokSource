package X;

import java.util.List;

/* renamed from: X.0DYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345270DYs {
    public static C345260DYr LIZ(long j) {
        List<C345260DYr> listLIZIZ;
        C345310DYw c345310DYwLIZ = C345280DYt.LIZ();
        if (c345310DYwLIZ != null && (listLIZIZ = c345310DYwLIZ.LIZIZ()) != null) {
            for (C345260DYr c345260DYr : listLIZIZ) {
                List<Long> listLIZLLL = c345260DYr.LIZLLL();
                if (listLIZLLL != null && listLIZLLL.contains(Long.valueOf(j))) {
                    return c345260DYr;
                }
            }
            return null;
        }
        return null;
    }
}
