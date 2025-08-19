package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.08Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2123808Dp {
    public volatile HashMap<String, Object> LIZ = new HashMap<>();

    public static Integer LIZIZ(Object input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input instanceof Integer) {
            return (Integer) input;
        }
        if (input instanceof Long) {
            return Integer.valueOf((int) ((Number) input).longValue());
        }
        if (input instanceof Float) {
            return Integer.valueOf((int) ((Number) input).floatValue());
        }
        if (input instanceof Double) {
            return Integer.valueOf((int) ((Number) input).doubleValue());
        }
        if (input instanceof String) {
            return Integer.valueOf(Integer.parseInt((String) input));
        }
        return null;
    }

    public final boolean LIZLLL(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.LIZ.containsKey(key)) {
            this.LIZ.put(key, Boolean.valueOf(z));
            return true;
        }
        if (!Intrinsics.areEqual(this.LIZ.get(key), Boolean.valueOf(z))) {
            this.LIZ.put(key, Boolean.valueOf(z));
            return true;
        }
        return false;
    }

    public final boolean LIZJ(String key, String contextId, List<String> contextVals, HashMap<String, Object> newContext) {
        List<HashMap> list;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contextId, "contextId");
        Intrinsics.checkNotNullParameter(contextVals, "contextVals");
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        boolean z = false;
        if (newContext.get(contextId) == null) {
            return false;
        }
        Object obj = this.LIZ.get(key);
        if (TypeIntrinsics.isMutableList(obj) && (list = (List) obj) != null) {
            for (HashMap map : list) {
                if (map.get(contextId) != null && Intrinsics.areEqual(map.get(contextId), newContext.get(contextId))) {
                    for (String str : contextVals) {
                        if (!Intrinsics.areEqual(map.get(str), newContext.get(str))) {
                            Object obj2 = newContext.get(str);
                            Intrinsics.checkNotNull(obj2);
                            map.put(str, obj2);
                            z = true;
                        }
                    }
                }
            }
        }
        return z;
    }

    public final List<HashMap<String, Object>> LIZ(String key, String contextId, List<String> contextVals, HashMap<String, Object> newPreserveData) {
        List<HashMap> list;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contextId, "contextId");
        Intrinsics.checkNotNullParameter(contextVals, "contextVals");
        Intrinsics.checkNotNullParameter(newPreserveData, "newPreserveData");
        ArrayList arrayList = new ArrayList();
        Object obj = newPreserveData.get(key);
        List<HashMap> list2 = null;
        if (TypeIntrinsics.isMutableList(obj) && (list = (List) obj) != null && !list.isEmpty()) {
            Object obj2 = this.LIZ.get(key);
            if (TypeIntrinsics.isMutableList(obj2)) {
                list2 = (List) obj2;
            }
            for (HashMap map : list) {
                if (list2 != null && !list2.isEmpty()) {
                    for (HashMap map2 : list2) {
                        if (Intrinsics.areEqual(map2.get(contextId), map.get(contextId))) {
                            Iterator<String> it = contextVals.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String next = it.next();
                                    if (map2.get(next) != null && map.get(next) != null) {
                                        Object obj3 = map2.get(next);
                                        Intrinsics.checkNotNull(obj3);
                                        Integer numLIZIZ = LIZIZ(obj3);
                                        Object obj4 = map.get(next);
                                        Intrinsics.checkNotNull(obj4);
                                        if (!Intrinsics.areEqual(numLIZIZ, LIZIZ(obj4))) {
                                            arrayList.add(map);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        return arrayList;
    }
}
