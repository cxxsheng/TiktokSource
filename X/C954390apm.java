package X;

import com.bytedance.android.live.profile.p008enum.TrackArea;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0apm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954390apm {
    public final Map<TrackArea, List<String>> LIZ = new LinkedHashMap();
    public final Map<String, String> LIZIZ = new LinkedHashMap();

    public final void LIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            map.put(((TrackArea) entry.getKey()).getParamName(), CollectionsKt___CollectionsKt.joinToString$default((Iterable) entry.getValue(), "|", null, null, 0, null, null, 62, null));
        }
        Iterator it = CollectionsKt___CollectionsKt.minus((Iterable) ArraysKt___ArraysKt.toList(TrackArea.values()), (Iterable) ((LinkedHashMap) this.LIZ).keySet()).iterator();
        while (it.hasNext()) {
            map.put(((TrackArea) it.next()).getParamName(), "");
        }
    }
}
