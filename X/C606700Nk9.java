package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606700Nk9 {
    public static C606710NkA LIZ(List sortTypeDtoList) {
        Intrinsics.checkNotNullParameter(sortTypeDtoList, "sortTypeDtoList");
        C606710NkA c606710NkA = new C606710NkA();
        Iterator it = sortTypeDtoList.iterator();
        while (it.hasNext()) {
            C0NRB dto = (C0NRB) it.next();
            List<C606780NkH> list = c606710NkA.j;
            Intrinsics.checkNotNullParameter(dto, "dto");
            long jLIZLLL = dto.LIZLLL();
            String strLJ = dto.LJ();
            boolean zLIZIZ = dto.LIZIZ();
            boolean z = true;
            if (dto.LIZJ() != 1) {
                z = false;
            }
            ((ArrayList) list).add(new C606780NkH(jLIZLLL, strLJ, zLIZIZ, z, dto.LJFF()));
        }
        return c606710NkA;
    }
}
