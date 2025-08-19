package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Z9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Z9 {
    public static final void LIZ(Collection elements, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) elements).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!list.contains(next)) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            list.addAll(arrayList);
        }
    }
}
