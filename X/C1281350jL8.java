package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0jL8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281350jL8 {
    public final Set<String> LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile int LIZLLL;
    public volatile int LJ;
    public long LJFF;
    public final String LJI;

    public final Map<String, Integer> LIZ() {
        Integer numValueOf;
        C2319531Fk4.LIZ().getClass();
        Map<String, C2319521Fk3> map = C2319531Fk4.LIZLLL;
        Set<String> set = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10)), 16));
        for (Object obj : set) {
            C2319521Fk3 c2319521Fk3 = (C2319521Fk3) ((ConcurrentHashMap) map).get(obj);
            if (c2319521Fk3 != null) {
                numValueOf = Integer.valueOf(c2319521Fk3.LJII);
            } else {
                numValueOf = null;
            }
            linkedHashMap.put(obj, numValueOf);
        }
        return linkedHashMap;
    }

    public C1281350jL8(Set<String> plugins) {
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        this.LIZ = plugins;
        this.LJFF = -1L;
        this.LJI = CollectionsKt___CollectionsKt.joinToString$default(plugins, null, null, null, 0, null, null, 63, null);
    }
}
