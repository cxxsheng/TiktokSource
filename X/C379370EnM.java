package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryTask;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0EnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379370EnM {
    public final String LIZ = String.valueOf(hashCode());
    public Function1<? super List<? extends AbstractC380560EpH>, Unit> LIZIZ;

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiTableQuery:");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(str);
        C379350EnK.LIZLLL(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<C379360EnL> LIZ(UCTable table, List<? extends AbstractC380560EpH> list, List<C379380EnN> list2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinQuery, primaryRows count:");
        sb.append(list.size());
        LIZIZ(StringBuilderCache.release(sb));
        if (list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC380560EpH) it.next()).getPrimaryKey());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                UCTable uCTableLIZ = C379010Emm.LIZ(((C379380EnN) it2.next()).LIZ);
                if (uCTableLIZ != null) {
                    Object objLIZIZ = new SingleTableQueryTask(uCTableLIZ, !r1.LIZJ, this.LIZ).LIZIZ(arrayList, false);
                    if ((!Result.m1872isFailureimpl(objLIZIZ) && objLIZIZ != null) || (objLIZIZ = CollectionsKt__CollectionsKt.emptyList()) != null) {
                        arrayList2.add(objLIZIZ);
                    }
                }
            }
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                UCTable uCTableLIZ2 = C379010Emm.LIZ(((C379380EnN) obj).LIZ);
                if (uCTableLIZ2 != null) {
                    Iterable iterable = (Iterable) arrayList2.get(i);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10)), 16));
                    for (Object obj2 : iterable) {
                        linkedHashMap2.put(((AbstractC380560EpH) obj2).getPrimaryKey(), obj2);
                    }
                    linkedHashMap.put(uCTableLIZ2, linkedHashMap2);
                }
                i = i2;
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj3 : list2) {
            linkedHashMap3.put(C379010Emm.LIZ(((C379380EnN) obj3).LIZ), obj3);
        }
        ArrayList arrayList3 = new ArrayList();
        for (AbstractC380560EpH abstractC380560EpH : list) {
            C379360EnL c379360EnL = new C379360EnL();
            Intrinsics.checkNotNullParameter(table, "table");
            c379360EnL.LIZ.put(table, abstractC380560EpH);
            boolean z = false;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object obj4 = ((Map) entry.getValue()).get(abstractC380560EpH.getPrimaryKey());
                if (obj4 != null) {
                    Object table2 = entry.getKey();
                    Intrinsics.checkNotNullParameter(table2, "table");
                    c379360EnL.LIZ.put(table2, obj4);
                } else {
                    C379380EnN c379380EnN = (C379380EnN) linkedHashMap3.get(entry.getKey());
                    if (c379380EnN != null && c379380EnN.LIZIZ) {
                        z = true;
                    }
                }
            }
            if (!z) {
                arrayList3.add(c379360EnL);
            }
        }
        return arrayList3;
    }
}
