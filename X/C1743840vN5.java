package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.DiffAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0vN5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743840vN5 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public static Map LIZ(Map map) {
        ?? EmptyList;
        C0FQE.LIZ().toString();
        if (map != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                List list = (List) ((Map.Entry) it.next()).getValue();
                if (list != null) {
                    EmptyList = new ArrayList();
                    for (Object obj : list) {
                        if (!TextUtils.equals(((LocalPropertyItem) obj).uid.toString(), r6)) {
                            EmptyList.add(obj);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) EmptyList);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                LocalPropertyItem localPropertyItem = (LocalPropertyItem) next;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(localPropertyItem.key);
                sb.append(localPropertyItem.msgUuid);
                sb.append(localPropertyItem.conversationId);
                sb.append(localPropertyItem.idempotent_id);
                linkedHashMap.put(StringBuilderCache.release(sb), next);
            }
            return linkedHashMap;
        }
        return null;
    }

    public static List LIZIZ(Map map, Map map2, DiffAction diffAction) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (map2 == null || !map2.containsKey(key)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                LocalPropertyItem localPropertyItem = (LocalPropertyItem) entry2.getValue();
                String key2 = ((LocalPropertyItem) entry2.getValue()).key;
                Intrinsics.checkNotNullExpressionValue(key2, "key");
                arrayList.add(new C1743830vN4(new C1743790vN0(localPropertyItem, key2), diffAction));
            }
            return arrayList;
        }
        return null;
    }
}
