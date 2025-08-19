package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2122608Dd extends C0ISC {
    public static boolean LJ;
    public static final C2122608Dd LIZIZ = new C2122608Dd();
    public static final Map<String, Integer> LIZJ = new LinkedHashMap();
    public static final Map<String, Long> LIZLLL = new LinkedHashMap();
    public static long LJFF = 600000;

    public static void LJIIIZ(String action, boolean z) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(action, "action");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLJI = C199926134f.LJI(action, "");
        List arrayList = new ArrayList();
        if (!Intrinsics.areEqual(strLJI, "")) {
            Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strLJI, new TypeToken<List<Long>>() { // from class: X.08BM
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            arrayList = (List) objFromJson;
        }
        while (!arrayList.isEmpty()) {
            Long l = (Long) CollectionsKt___CollectionsKt.firstOrNull(arrayList);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis - jLongValue < LJFF) {
                break;
            } else {
                ((Number) arrayList.remove(0)).longValue();
            }
        }
        if (!z) {
            arrayList.add(Long.valueOf(jCurrentTimeMillis));
        }
        LIZJ.put(action, Integer.valueOf(arrayList.size()));
        String json = GsonProtectorUtils.toJson(new Gson(), arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C199926134f.LJIILIIL(action, json);
    }

    public static void LJIIJ(long j, long j2, String action, boolean z) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(action, "action");
        String strLJI = C199926134f.LJI(action, "");
        Map linkedHashMap = new LinkedHashMap();
        if (!Intrinsics.areEqual(strLJI, "")) {
            Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strLJI, new TypeToken<Map<Long, Long>>() { // from class: X.08BN
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            linkedHashMap = (Map) objFromJson;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            jLongValue = 0;
            if (!(!linkedHashMap.isEmpty())) {
                break;
            }
            Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.entrySet());
            if (entry != null) {
                jLongValue2 = ((Number) entry.getKey()).longValue();
            } else {
                jLongValue2 = 0;
            }
            if (jCurrentTimeMillis - jLongValue2 < LJFF) {
                break;
            } else {
                linkedHashMap.remove(Long.valueOf(jLongValue2));
            }
        }
        if (!z) {
            linkedHashMap.put(Long.valueOf(j), Long.valueOf(j2));
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        LIZLLL.put(action, Long.valueOf(jLongValue));
        String json = GsonProtectorUtils.toJson(new Gson(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C199926134f.LJIILIIL(action, json);
    }
}
