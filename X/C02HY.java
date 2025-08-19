package X;

import com.bytedance.squirtle.security.logbook.solidify.AbsKevaAccessor;
import com.bytedance.squirtle.security.logbook.tessa.data.RouterTessaUsage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.02HY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HY extends AbsKevaAccessor {
    public static ConcurrentHashMap<String, RouterTessaUsage> LIZIZ;
    public static final C02HY LIZJ = new C02HY();

    public C02HY() {
        super("RouterTessaUsage", 0);
    }

    public final List<String> LIZJ() {
        if (LIZIZ == null) {
            LIZLLL();
        }
        ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap = LIZIZ;
        if (concurrentHashMap == null) {
            Intrinsics.throwNpe();
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(SequencesKt___SequencesKt.toList(MapsKt___MapsKt.asSequence(concurrentHashMap)), new Comparator<T>() { // from class: X.02HX
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                RouterTessaUsage routerTessaUsage = (RouterTessaUsage) ((Map.Entry) t2).getValue();
                int i = 0;
                long jLongValue = 0;
                long jLongValue2 = 0;
                for (int i2 = 0; i2 <= 6; i2++) {
                    Long l = routerTessaUsage.LIZ.get(i2);
                    Intrinsics.checkExpressionValueIsNotNull(l, "weeklyUsage[i]");
                    jLongValue2 += l.longValue();
                }
                routerTessaUsage.getClass();
                Long lValueOf = Long.valueOf(jLongValue2);
                RouterTessaUsage routerTessaUsage2 = (RouterTessaUsage) ((Map.Entry) t3).getValue();
                do {
                    Long l2 = routerTessaUsage2.LIZ.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(l2, "weeklyUsage[i]");
                    jLongValue += l2.longValue();
                    i++;
                } while (i <= 6);
                routerTessaUsage2.getClass();
                return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(jLongValue));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getKey());
        }
        return arrayList;
    }

    public final synchronized void LIZLLL() {
        if (LIZIZ == null) {
            Map<String, String> mapLIZ = LIZ();
            ArrayList arrayList = new ArrayList(mapLIZ.size());
            for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                String key = entry.getKey();
                Lazy lazy = RouterTessaUsage.LIZIZ;
                arrayList.add(TuplesKt.to(key, C02HW.LIZ(entry.getValue())));
            }
            LIZIZ = new ConcurrentHashMap<>(MapsKt__MapsKt.toMap(arrayList));
        }
    }

    public final void LIZIZ(String str) {
        CopyOnWriteArrayList<Long> copyOnWriteArrayList;
        if (LIZIZ == null) {
            LIZLLL();
        }
        ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap = LIZIZ;
        if (concurrentHashMap == null) {
            Intrinsics.throwNpe();
        }
        RouterTessaUsage routerTessaUsage = concurrentHashMap.get(str);
        if (routerTessaUsage != null) {
            routerTessaUsage.LIZ();
        } else {
            ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap2 = LIZIZ;
            if (concurrentHashMap2 == null) {
                Intrinsics.throwNpe();
            }
            RouterTessaUsage routerTessaUsage2 = new RouterTessaUsage();
            routerTessaUsage2.LIZ();
            concurrentHashMap2.put(str, routerTessaUsage2);
        }
        ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap3 = LIZIZ;
        if (concurrentHashMap3 == null) {
            Intrinsics.throwNpe();
        }
        RouterTessaUsage routerTessaUsage3 = concurrentHashMap3.get(str);
        if (routerTessaUsage3 != null) {
            copyOnWriteArrayList = routerTessaUsage3.LIZ;
        } else {
            copyOnWriteArrayList = null;
        }
        Objects.toString(copyOnWriteArrayList);
    }
}
