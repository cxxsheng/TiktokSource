package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0doJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068800doJ {
    public static void LJI(EventJsonBuilder eventJsonBuilder, InterfaceC1067450dm8 interfaceC1067450dm8) {
        List trackGroups = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(eventJsonBuilder, "<this>");
        Intrinsics.checkNotNullParameter(trackGroups, "trackGroups");
        for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZIZ(interfaceC1067450dm8, trackGroups)).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (!eventJsonBuilder.getHasMap().containsKey(str)) {
                if (value instanceof Integer) {
                    eventJsonBuilder.addValuePair(str, (Integer) value);
                } else if (value instanceof Long) {
                    eventJsonBuilder.addValuePair(str, (Long) value);
                } else if (value instanceof Double) {
                    eventJsonBuilder.addValuePair(str, (Double) value);
                } else if (value instanceof String) {
                    eventJsonBuilder.addValuePair(str, (String) value);
                } else {
                    eventJsonBuilder.addValuePair(str, GsonProtectorUtils.toJson(new Gson(), value));
                }
            }
        }
    }

    public static void LJIIIIZZ(Map map, InterfaceC1067450dm8 interfaceC1067450dm8) {
        List trackGroups = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(trackGroups, "trackGroups");
        if (interfaceC1067450dm8 == null) {
            interfaceC1067450dm8 = C1067470dmA.a;
        }
        for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZIZ(interfaceC1067450dm8, trackGroups)).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (!map.containsKey(str) || C1068810doK.LIZIZ(str)) {
                if (value instanceof String) {
                    map.put(str, value);
                } else {
                    map.put(str, String.valueOf(value));
                }
            }
        }
    }

    public static void LJ(C03B7 c03b7, String key, Object obj) {
        Intrinsics.checkNotNullParameter(c03b7, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            c03b7.LIZJ(obj, key, false, "default");
        }
    }

    public static final void LJFF(EventMapBuilder eventMapBuilder, InterfaceC1067450dm8 interfaceC1067450dm8, List trackGroups) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(trackGroups, "trackGroups");
        if (interfaceC1067450dm8 == null) {
            interfaceC1067450dm8 = C1067470dmA.a;
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Map<String, Object> mapLIZIZ = C1067440dm7.LIZIZ(interfaceC1067450dm8, trackGroups);
        for (Map.Entry entry : ((LinkedHashMap) mapLIZIZ).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (!mapBuilder.containsKey(str) || C1068810doK.LIZIZ(str) || C1068810doK.LIZJ(mapLIZIZ)) {
                if (value instanceof Integer) {
                    eventMapBuilder.appendParam(str, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    eventMapBuilder.appendParam(str, ((Number) value).longValue());
                } else if (value instanceof Double) {
                    eventMapBuilder.appendParam(str, value);
                } else if (value instanceof String) {
                    eventMapBuilder.appendParam(str, (String) value);
                } else {
                    eventMapBuilder.appendParam(str, value);
                }
            }
        }
    }

    public static final void LIZ(C03B7 c03b7, String key, String str, InterfaceC1992507kW rule) {
        Intrinsics.checkNotNullParameter(c03b7, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rule, "rule");
        c03b7.LIZJ(rule.LIZ(str), key, false, "default");
    }

    public static final void LIZJ(C03B7 c03b7, String key, String str, String group) {
        Intrinsics.checkNotNullParameter(c03b7, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(group, "group");
        if (str != null && str.length() != 0) {
            c03b7.LIZJ(str, key, false, group);
        }
    }
}
