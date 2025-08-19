package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970560bFr {
    public static final Map<String, C961260b0r> LIZ = new LinkedHashMap();

    public static String LIZ(String str, Map map) {
        if (map != null && !map.isEmpty() && str != null && str.length() != 0 && C1014910cPO.LIZ()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            LIZ.put(string, new C961260b0r(str, map));
            return string;
        }
        return "";
    }
}
