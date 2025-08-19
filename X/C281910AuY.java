package X;

import androidx.lifecycle.Lifecycle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0AuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281910AuY {
    public static final Map<Lifecycle.Event, AbstractC281970Aue> LIZ;

    static {
        new C281920AuZ(Lifecycle.Event.ON_ANY, "");
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C281920AuZ[]{new C281920AuZ(Lifecycle.Event.ON_CREATE, "onCreate"), new C281920AuZ(Lifecycle.Event.ON_RESUME, "onResume"), new C281920AuZ(Lifecycle.Event.ON_PAUSE, "onPause"), new C281920AuZ(Lifecycle.Event.ON_DESTROY, "onDestroy")});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((C281920AuZ) obj).LIZIZ, obj);
        }
        LIZ = linkedHashMap;
    }
}
