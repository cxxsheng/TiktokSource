package X;

import androidx.collection.RenamedArrayMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785830UlO<T> extends AbstractC786000Ulf<T> {
    @Override // X.AbstractC786000Ulf
    public final List LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0O4I c0o4i = (C0O4I) it.next();
            List list2 = (List) renamedArrayMap.get(Integer.valueOf(c0o4i.LIZ.LIZJ));
            if (renamedArrayMap.get(Integer.valueOf(c0o4i.LIZ.LIZJ)) == 0) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(c0o4i);
                renamedArrayMap.put(Integer.valueOf(c0o4i.LIZ.LIZJ), arrayList3);
            } else if (list2 != null) {
                list2.add(c0o4i);
            }
        }
        Iterator it2 = renamedArrayMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Map.Entry) it2.next()).getKey());
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, C785780UlJ.LIZ);
        Iterator it3 = arrayList2.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next = it3.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            V v = renamedArrayMap.get(Integer.valueOf(((Number) next).intValue()));
            Intrinsics.checkNotNull(v);
            arrayList.addAll((Collection) v);
        }
        return arrayList;
    }
}
