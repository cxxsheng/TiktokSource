package X;

import com.relax.relaxui.value.JavaOnlyArray;
import com.relax.relaxui.value.JavaOnlyMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0QNK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QNK {
    public static void LIZ(JavaOnlyArray javaOnlyArray, List<Object> list) {
        if (list != null && !list.isEmpty()) {
            for (Object obj : list) {
                if (obj instanceof Map) {
                    JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                    LIZIZ(javaOnlyMap, (Map) obj);
                    javaOnlyArray.add(javaOnlyMap);
                } else if (obj instanceof List) {
                    JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                    LIZ(javaOnlyArray2, (List) obj);
                    javaOnlyArray.add(javaOnlyArray2);
                } else if (obj != null) {
                    javaOnlyArray.add(obj);
                }
            }
        }
    }

    public static void LIZIZ(JavaOnlyMap javaOnlyMap, Map<String, Object> map) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof Map) {
                JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                LIZIZ(javaOnlyMap2, (Map) obj);
                javaOnlyMap.put(str, javaOnlyMap2);
            } else if (obj instanceof List) {
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                LIZ(javaOnlyArray, (List) obj);
                javaOnlyMap.put(str, javaOnlyArray);
            } else if (obj != null) {
                javaOnlyMap.put(str, obj);
            }
        }
    }
}
