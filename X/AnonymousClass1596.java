package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1596, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1596 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final List<Integer> LJ;
    public final Map<Integer, Integer> LJFF;
    public boolean LJI;

    public final int LIZ() {
        return CollectionsKt___CollectionsKt.sumOfInt(this.LJFF.values());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("entranceType = ");
        sb.append(this.LIZIZ);
        sb.append(", position = ");
        sb.append(this.LIZ);
        sb.append(", title = ");
        sb.append(this.LIZJ);
        sb.append(", groupList = ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public final int LIZIZ() {
        for (Map.Entry<Integer, Integer> entry : this.LJFF.entrySet()) {
            this.LJFF.put(entry.getKey(), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(NoticeManager.LJII(entry.getKey().intValue()), 0)));
        }
        return LIZ();
    }

    public AnonymousClass1596(int i, int i2, String entranceTitle, int i3) {
        Intrinsics.checkNotNullParameter(entranceTitle, "entranceTitle");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = entranceTitle;
        this.LIZLLL = i3;
        List<Integer> listLIZIZ = C159D.LIZIZ(i2);
        this.LJ = listLIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10)), 16));
        for (Object obj : listLIZIZ) {
            linkedHashMap.put(obj, Integer.valueOf(NoticeManager.LJII(((Number) obj).intValue())));
        }
        this.LJFF = MapsKt__MapsKt.toMutableMap(linkedHashMap);
    }
}
