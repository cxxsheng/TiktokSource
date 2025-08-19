package X;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.02OR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OR {
    public static final Map<Class<Object>, Map<String, Method>> LIZ = new LinkedHashMap();

    public static Map LIZ(Method[] methodArr, Class cls, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (Method method : methodArr) {
            if (method.getAnnotation(cls) != null) {
                arrayList.add(method);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(function1.invoke(next), next);
        }
        return linkedHashMap;
    }
}
