package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ur5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789360Ur5 {
    public static final <R> List<R> LIZ(LinkedHashMap<AbstractC1845140y0T<R>, List<R>> linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        ArrayList arrayList = new ArrayList();
        Collection<List<R>> collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            Intrinsics.checkNotNull(list);
            arrayList.addAll(list);
        }
        return arrayList;
    }
}
