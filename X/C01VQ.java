package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01VQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01VQ {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(String str, Map userIdToTeamId) {
        Intrinsics.checkNotNullParameter(userIdToTeamId, "userIdToTeamId");
        HashMap map = new HashMap();
        for (Map.Entry entry : userIdToTeamId.entrySet()) {
            Object key = entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            if (jLongValue != 0) {
                List arrayList = (List) map.get(Long.valueOf(jLongValue));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Long.valueOf(jLongValue), arrayList);
                }
                arrayList.add(key);
            }
        }
        if (map.entrySet().size() == 1) {
            return TuplesKt.to(CollectionsKt___CollectionsKt.toList(map.values()).get(0), CollectionsKt__CollectionsKt.emptyList());
        }
        if (map.entrySet().size() == 2) {
            Object obj = CollectionsKt___CollectionsKt.toList(map.values()).get(0);
            List list = (List) CollectionsKt___CollectionsKt.toList(map.values()).get(1);
            if (CollectionsKt___CollectionsKt.contains(list, str)) {
                return TuplesKt.to(list, obj);
            }
            return TuplesKt.to(obj, list);
        }
        return TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }
}
