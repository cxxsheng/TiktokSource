package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21031217Br {
    public static final int LIZ(C21031617Bv c21031617Bv) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(c21031617Bv, "<this>");
        int iIntValue = 0;
        if (C170G.LIZ) {
            iLIZIZ = C1641050shI.LIZIZ(20);
        } else {
            iLIZIZ = 0;
        }
        C21031317Bs c21031317Bs = c21031617Bv.LIZIZ;
        if (c21031317Bs != null && c21031317Bs.LIZ) {
            return c21031317Bs.LIZIZ + iLIZIZ;
        }
        C903360ZPf c903360ZPf = c21031617Bv.LIZ;
        if (c903360ZPf != null && c903360ZPf.LIZ) {
            Integer num = c903360ZPf.LIZIZ;
            if (num != null) {
                iIntValue = num.intValue();
            }
            return iIntValue + iLIZIZ;
        }
        return iLIZIZ;
    }
}
