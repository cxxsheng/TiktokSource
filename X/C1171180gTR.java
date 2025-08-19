package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gTR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171180gTR {
    public static int LIZ;
    public static final Map<Integer, String> LIZIZ = new LinkedHashMap();
    public static final Map<Integer, String> LIZJ = new LinkedHashMap();
    public static final Map<Integer, String> LIZLLL = new LinkedHashMap();
    public static String LJ = "";
    public static String LJFF = "";

    public static String LIZ() {
        String str = (String) ((LinkedHashMap) LIZJ).get(Integer.valueOf(LIZ));
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String LIZIZ(int i) {
        if (i == 0) {
            String str = (String) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(LIZ));
            if (str != null) {
                return str;
            }
        } else {
            String str2 = (String) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(i));
            if (str2 != null) {
                return str2;
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(int i, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LJ = LJFF;
        LJFF = id;
        String str = "";
        if (i == 0) {
            Map<Integer, String> map = LIZJ;
            Integer numValueOf = Integer.valueOf(LIZ);
            Map<Integer, String> map2 = LIZIZ;
            Object obj = ((LinkedHashMap) map2).get(Integer.valueOf(LIZ));
            if (obj != 0) {
                str = obj;
            }
            map.put(numValueOf, str);
            map2.put(Integer.valueOf(LIZ), id);
            return;
        }
        Map<Integer, String> map3 = LIZJ;
        Integer numValueOf2 = Integer.valueOf(i);
        Map<Integer, String> map4 = LIZIZ;
        Object obj2 = ((LinkedHashMap) map4).get(Integer.valueOf(i));
        if (obj2 != 0) {
            str = obj2;
        }
        map3.put(numValueOf2, str);
        map4.put(Integer.valueOf(i), id);
    }
}
