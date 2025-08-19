package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612240Nt5 {
    public static C612250Nt6 LIZ(C612180Nsz dto) {
        boolean z;
        List<String> listLJ;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        String strLIZLLL = dto.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str = null;
        if (z && (((listLJ = dto.LJ()) == null || listLJ.isEmpty()) && ((strLJIIIZ = dto.LJIIIZ()) == null || strLJIIIZ.length() == 0))) {
            return null;
        }
        C612250Nt6 c612250Nt6 = new C612250Nt6();
        String strLIZLLL2 = dto.LIZLLL();
        if (strLIZLLL2 == null) {
            List<String> listLJ2 = dto.LJ();
            if (listLJ2 != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJ2);
            }
        } else {
            str = strLIZLLL2;
        }
        c612250Nt6.LIZ = str;
        c612250Nt6.LIZIZ = dto.LJIIIZ();
        return c612250Nt6;
    }
}
