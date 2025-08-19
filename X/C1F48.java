package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F48, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F48 {
    public static final <T> C1F42<T> LIZ(List<? extends C1F42<? super T>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        C1F42 c1f42 = new C1F42(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        if (!list.isEmpty()) {
            ListIterator<? extends C1F42<? super T>> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                c1f42 = LIZIZ(listIterator.previous(), c1f42);
            }
        }
        return LIZJ(c1f42, CollectionsKt__CollectionsKt.emptyList());
    }

    public static final <T> C1F42<T> LIZIZ(C1F42<? super T> c1f42, C1F42<? super T> c1f422) {
        if (c1f42.LIZIZ.isEmpty()) {
            return new C1F42<>(CollectionsKt___CollectionsKt.plus((Collection) c1f42.LIZ, (Iterable) c1f422.LIZ), c1f422.LIZIZ);
        }
        List<InterfaceC2304871F3q<? super T>> list = c1f42.LIZ;
        List<C1F42<? super T>> list2 = c1f42.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZIZ((C1F42) it.next(), c1f422));
        }
        return new C1F42<>(list, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    public static final <T> C1F42<T> LIZJ(C1F42<? super T> c1f42, List<C2304931F3w<T>> list) {
        C1F42 c1f422;
        List listListOf;
        ArrayList arrayList = new ArrayList();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        List mutableList2 = null;
        for (InterfaceC2304871F3q<? super T> interfaceC2304871F3q : c1f42.LIZ) {
            if (interfaceC2304871F3q instanceof C2304941F3x) {
                if (mutableList2 != null) {
                    mutableList2.addAll(((C2304941F3x) interfaceC2304871F3q).LIZ);
                } else {
                    mutableList2 = CollectionsKt___CollectionsKt.toMutableList(((C2304941F3x) interfaceC2304871F3q).LIZ);
                }
            } else if (interfaceC2304871F3q instanceof C2304931F3w) {
                mutableList.add(interfaceC2304871F3q);
            } else {
                if (mutableList2 != null) {
                    arrayList.add(new C2304941F3x(mutableList2));
                    mutableList2 = null;
                }
                arrayList.add(interfaceC2304871F3q);
            }
        }
        List<C1F42<? super T>> list2 = c1f42.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            C1F42 c1f42LIZJ = LIZJ((C1F42) it.next(), mutableList);
            if (c1f42LIZJ.LIZ.isEmpty()) {
                List listListOf2 = c1f42LIZJ.LIZIZ;
                if (listListOf2.isEmpty()) {
                    listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(c1f42LIZJ);
                }
                listListOf = listListOf2;
            } else {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1f42LIZJ);
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listListOf);
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        ArrayList<C1F42> arrayListListOf = arrayList2;
        if (zIsEmpty) {
            arrayListListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1F42(mutableList, CollectionsKt__CollectionsKt.emptyList()));
        }
        if (mutableList2 == null) {
            return new C1F42<>(arrayList, arrayListListOf);
        }
        if (!(arrayListListOf instanceof Collection) || !arrayListListOf.isEmpty()) {
            Iterator<T> it2 = arrayListListOf.iterator();
            while (it2.hasNext()) {
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C1F42) it2.next()).LIZ);
                if (objFirstOrNull != null && (objFirstOrNull instanceof C2304941F3x)) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListListOf, 10));
                    for (C1F42 c1f423 : arrayListListOf) {
                        InterfaceC2304871F3q interfaceC2304871F3q2 = (InterfaceC2304871F3q) CollectionsKt___CollectionsKt.firstOrNull(c1f423.LIZ);
                        if (interfaceC2304871F3q2 instanceof C2304941F3x) {
                            c1f422 = new C1F42(CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(new C2304941F3x(CollectionsKt___CollectionsKt.plus((Collection) mutableList2, (Iterable) ((C2304941F3x) interfaceC2304871F3q2).LIZ))), (Iterable) CollectionsKt___CollectionsKt.drop(c1f423.LIZ, 1)), c1f423.LIZIZ);
                        } else if (interfaceC2304871F3q2 == null) {
                            c1f422 = new C1F42(CollectionsKt__CollectionsJVMKt.listOf(new C2304941F3x(mutableList2)), c1f423.LIZIZ);
                        } else {
                            c1f422 = new C1F42(CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(new C2304941F3x(mutableList2)), (Iterable) c1f423.LIZ), c1f423.LIZIZ);
                        }
                        arrayList3.add(c1f422);
                    }
                    return new C1F42<>(arrayList, arrayList3);
                }
            }
        }
        arrayList.add(new C2304941F3x(mutableList2));
        return new C1F42<>(arrayList, arrayListListOf);
    }
}
