package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657310t7W {
    public final Map<Class<? extends C04T2>, List<C1657360t7b<?>>> LIZ;
    public final HashMap<Class<? extends C04T2>, List<InterfaceC1657320t7X<?>>> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1657310t7W(Map<Class<? extends C04T2>, ? extends List<? extends C1657360t7b<?>>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = new HashMap<>();
    }

    public final <STATE extends C04T2> List<InterfaceC1657320t7X<STATE>> LIZ(Class<STATE> clazz) {
        List<C1657360t7b<?>> listEmptyList;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.LIZIZ.containsKey(clazz)) {
            Collection collection = this.LIZIZ.get(clazz);
            if (!(collection instanceof List)) {
                return null;
            }
            return (List) collection;
        }
        List<C1657360t7b<?>> list = this.LIZ.get(clazz);
        if (!(list instanceof List) || (listEmptyList = list) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1657360t7b) it.next()).LIZIZ);
        }
        List<InterfaceC1657320t7X<STATE>> listFilterIsInstance = CollectionsKt___CollectionsJvmKt.filterIsInstance(arrayList, InterfaceC1657320t7X.class);
        if (!(listFilterIsInstance instanceof List) || listFilterIsInstance == null) {
            listFilterIsInstance = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LIZIZ.put(clazz, listFilterIsInstance);
        return listFilterIsInstance;
    }
}
