package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Dkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352220Dkf {
    public static void LIZ(List list, Function1 function1) {
        List<C363060E5d> listLIZ;
        List<C363060E5d> listLJ;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C363060E5d c363060E5d = (C363060E5d) it.next();
            if (c363060E5d != null) {
                function1.invoke(c363060E5d);
                C359060Dvh c359060DvhLJIIIIZZ = c363060E5d.LJIIIIZZ();
                if (c359060DvhLJIIIIZZ != null && (listLJ = c359060DvhLJIIIIZZ.LJ()) != null) {
                    LIZ(listLJ, function1);
                }
                C359060Dvh c359060DvhLJIIIIZZ2 = c363060E5d.LJIIIIZZ();
                if (c359060DvhLJIIIIZZ2 != null && (listLIZ = c359060DvhLJIIIIZZ2.LIZ()) != null) {
                    LIZ(listLIZ, function1);
                }
            }
        }
    }
}
