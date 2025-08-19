package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969670bEQ {
    public static void LIZ(InterfaceC969680bER interfaceC969680bER, List<Float> radiusList) {
        Intrinsics.checkNotNullParameter(radiusList, "radiusList");
        if (radiusList.size() != 4) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(radiusList, 10));
        Iterator<T> it = radiusList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(C983060ba1.LIZIZ(Float.valueOf(((Number) it.next()).floatValue()))));
        }
        interfaceC969680bER.setRadius(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue(), ((Number) arrayList.get(2)).intValue(), ((Number) arrayList.get(3)).intValue());
    }
}
