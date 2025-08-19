package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970530bFo {
    public static final Map<String, C961260b0r> LIZ = new LinkedHashMap();

    public static void LIZ(String str, String sourceBtm, Map map) {
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        if (str != null && str.length() != 0 && map != null && !map.isEmpty()) {
            Map<String, C961260b0r> map2 = LIZ;
            ((LinkedHashMap) map2).clear();
            map2.put(str, new C961260b0r(sourceBtm, map));
        }
    }
}
