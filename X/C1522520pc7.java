package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0pc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522520pc7 {
    public static C1522350pbq LIZ;
    public static C1522350pbq LIZIZ;
    public static final Map<String, C1522320pbn> LIZJ;
    public static Map<String, ? extends Map<String, ? extends Object>> LIZLLL;
    public static Map<String, ? extends Map<String, ? extends Object>> LJ;
    public static final Map<String, Integer> LJFF;

    static {
        new C01LL(0);
        LIZ = new C1522350pbq(false, false, 7);
        LIZJ = new LinkedHashMap();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"1128", "2329", "8663"});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), 1);
        }
        LJFF = linkedHashMap;
    }
}
