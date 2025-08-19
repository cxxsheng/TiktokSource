package X;

import com.bytedance.gkfs.storage.GkFSChunkStorageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0OsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637300OsP {
    public static final C637300OsP LIZLLL = new C637300OsP(0);
    public final Map<C2221271Bpy, Long> LIZ;
    public final Map<C2221271Bpy, Long> LIZIZ;
    public final Map<C2221271Bpy, GkFSChunkStorageInfo> LIZJ;

    public C637300OsP() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C637300OsP)) {
            return false;
        }
        C637300OsP c637300OsP = (C637300OsP) obj;
        return Intrinsics.areEqual(this.LIZIZ, c637300OsP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c637300OsP.LIZJ);
    }

    public final int hashCode() {
        Map<C2221271Bpy, Long> map = this.LIZIZ;
        int iHashCode = (map != null ? map.hashCode() : 0) * 31;
        Map<C2221271Bpy, GkFSChunkStorageInfo> map2 = this.LIZJ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GkFSChunkIOStatistics(timeCost=");
        sb.append(this.LIZIZ);
        sb.append(", storageCost=");
        sb.append(this.LIZJ);
        sb.append(", indexTimeCost=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C637300OsP(int i) {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public C637300OsP(Map<C2221271Bpy, Long> map, Map<C2221271Bpy, GkFSChunkStorageInfo> map2) {
        this.LIZIZ = map;
        this.LIZJ = map2;
        Set<Map.Entry<C2221271Bpy, GkFSChunkStorageInfo>> setEntrySet = map2.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getKey(), Long.valueOf(((GkFSChunkStorageInfo) entry.getValue()).LJ.LJFF));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.LIZ = linkedHashMap;
    }
}
