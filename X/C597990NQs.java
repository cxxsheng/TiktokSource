package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0NQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597990NQs {
    public static C598000NQt LIZ(C598010NQu c598010NQu) {
        List<C0NR2> listLIZ;
        ArrayList arrayList;
        List<C0NR7> listLIZLLL;
        C598000NQt c598000NQt = new C598000NQt();
        Map<String, C0NR3> mapLJ = null;
        if (c598010NQu != null) {
            listLIZ = c598010NQu.LIZ();
        } else {
            listLIZ = null;
        }
        c598000NQt.b = listLIZ;
        if (c598010NQu != null && (listLIZLLL = c598010NQu.LIZLLL()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
            Iterator<T> it = listLIZLLL.iterator();
            while (it.hasNext()) {
                arrayList.add(C0NR6.LIZ((C0NR7) it.next()));
            }
        } else {
            arrayList = null;
        }
        c598000NQt.a = arrayList;
        if (c598010NQu != null) {
            if (c598010NQu.LIZJ()) {
                c598000NQt.c = c598010NQu.LIZIZ();
            }
            mapLJ = c598010NQu.LJ();
        }
        c598000NQt.d = mapLJ;
        return c598000NQt;
    }
}
