package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200420hEb {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    public static String LIZ(String gid) {
        Intrinsics.checkNotNullParameter(gid, "gid");
        String str = (String) ((LinkedHashMap) LIZ).get(gid);
        if (str == null) {
            return "";
        }
        return str;
    }
}
