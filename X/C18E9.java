package X;

import Y.AComparatorS78S0000000_25;
import com.ss.android.ugc.aweme.shortvideo.model.PublishBehaviorModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18E9, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C18E9 extends AbstractC21290718Dm {
    @Override // X.AbstractC21290718Dm
    public final long LIZLLL() {
        return TimeUnit.HOURS.toMillis(24L);
    }

    public final List LJFF() {
        List listLJ;
        List listTakeLast;
        C18EB c18ebLJI = LJI();
        List<C18EA> list = c18ebLJI.LIZIZ;
        List<C18EA> list2 = c18ebLJI.LIZJ;
        List<C18EA> list3 = c18ebLJI.LIZLLL;
        List listTakeLast2 = CollectionsKt___CollectionsKt.takeLast(list2, 4);
        if (listTakeLast2.isEmpty()) {
            listLJ = CollectionsKt___CollectionsKt.takeLast(list3, 4);
        } else {
            listLJ = LJ(list3, listTakeLast2);
        }
        if (!listTakeLast2.isEmpty()) {
            listTakeLast = LJ(list, listTakeLast2);
        } else if (!listLJ.isEmpty()) {
            listTakeLast = LJ(list, listLJ);
        } else {
            listTakeLast = CollectionsKt___CollectionsKt.takeLast(list, 4);
        }
        return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) listTakeLast2, (Iterable) listLJ), (Iterable) listTakeLast);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    public final C18EB LJI() {
        C18EA c18ea;
        Object next;
        ?? EmptyList;
        ?? EmptyList2;
        List<PublishBehaviorModel> list;
        List<PublishBehaviorModel> list2;
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL();
        C21290918Do.LIZ.getClass();
        List listLIZIZ = C21290918Do.LIZIZ(jCurrentTimeMillis, "publish");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator it = listLIZIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(GsonUtil.fromJson(((C1786300wTZ) it.next()).LIZLLL, PublishBehaviorModel.class));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            String publishId = ((PublishBehaviorModel) next2).getPublishId();
            Object arrayList2 = linkedHashMap.get(publishId);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(publishId, arrayList2);
            }
            ((List) arrayList2).add(next2);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList3.add(new C18EA((String) entry.getKey(), CollectionsKt___CollectionsKt.sortedWith((Iterable) entry.getValue(), new AComparatorS78S0000000_25(57))));
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList3, new AComparatorS78S0000000_25(56));
        Iterator it3 = listSortedWith.iterator();
        while (true) {
            c18ea = null;
            if (it3.hasNext()) {
                next = it3.next();
                if (((C18EA) next).LIZJ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C18EA c18ea2 = (C18EA) next;
        if (c18ea2 != null && (list2 = c18ea2.LIZ) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (PublishBehaviorModel publishBehaviorModel : list2) {
                EmptyList.add(new C18EA(publishBehaviorModel.getPublishId(), CollectionsKt__CollectionsJVMKt.listOf(publishBehaviorModel)));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it4 = listSortedWith.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            ?? next3 = it4.next();
            if (((C18EA) next3).LIZLLL) {
                c18ea = next3;
                break;
            }
        }
        C18EA c18ea3 = c18ea;
        if (c18ea3 != null && (list = c18ea3.LIZ) != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (PublishBehaviorModel publishBehaviorModel2 : list) {
                EmptyList2.add(new C18EA(publishBehaviorModel2.getPublishId(), CollectionsKt__CollectionsJVMKt.listOf(publishBehaviorModel2)));
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : listSortedWith) {
            C18EA c18ea4 = (C18EA) obj;
            if (!c18ea4.LIZJ && !c18ea4.LIZLLL && c18ea4.LIZIZ) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : listSortedWith) {
            C18EA c18ea5 = (C18EA) obj2;
            if (!c18ea5.LIZJ && !c18ea5.LIZLLL && !c18ea5.LIZIZ) {
                arrayList5.add(obj2);
            }
        }
        return new C18EB(EmptyList2, EmptyList, arrayList4, arrayList5);
    }

    @Override // X.AbstractC21290718Dm
    public final boolean LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.areEqual(type, "publish");
    }

    public static List LJ(List list, List list2) {
        if (!list2.isEmpty() && !list.isEmpty()) {
            long j = ((C18EA) CollectionsKt___CollectionsKt.first(list2)).LJ;
            long j2 = ((C18EA) CollectionsKt___CollectionsKt.last(list)).LJFF;
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C18EA) it.next()).LJ > j) {
                    if (i != -1) {
                        ListIterator listIterator = list.listIterator(list.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                break;
                            }
                            if (((C18EA) listIterator.previous()).LJFF < j2) {
                                int iNextIndex = listIterator.nextIndex();
                                if (iNextIndex != -1) {
                                    return list.subList(Math.max(0, i - 2), Math.min(list.size() - 1, iNextIndex + 2) + 1);
                                }
                            }
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                } else {
                    i++;
                }
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
