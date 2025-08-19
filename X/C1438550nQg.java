package X;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0nQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438550nQg {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final Set<String> LIZIZ;
    public final Map<String, C1438550nQg> LIZJ;
    public final Map<Class<?>, AbstractC1438560nQh<?>> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map<java.lang.Class<?>, X.0nQh<?>>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    public C1438550nQg(String name, Set<String> keeps, Map<String, C1438550nQg> children, Collection<? extends AbstractC1438560nQh<?>> options) {
        ?? linkedHashMap;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(keeps, "keeps");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(options, "options");
        this.LIZ = name;
        this.LIZIZ = keeps;
        this.LIZJ = children;
        if (options.isEmpty()) {
            linkedHashMap = MapsKt__MapsKt.emptyMap();
        } else {
            linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(options, 10)), 16));
            for (Object obj : options) {
                linkedHashMap.put(obj.getClass(), obj);
            }
        }
        this.LIZLLL = linkedHashMap;
    }
}
