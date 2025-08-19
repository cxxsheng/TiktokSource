package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18BW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18BW {
    public static Map<String, Boolean> LIZ = new LinkedHashMap();

    public static void LIZIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (LIZ == null) {
            LIZ = new LinkedHashMap();
        }
        Map<String, Boolean> map = LIZ;
        if (map != null) {
            map.put(pageName, Boolean.TRUE);
        }
    }

    public static boolean LIZ(String pageName) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (LIZ == null) {
            LIZ = new LinkedHashMap();
        }
        Map<String, Boolean> map = LIZ;
        if (map != null && (bool = (Boolean) ((LinkedHashMap) map).get(pageName)) != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
