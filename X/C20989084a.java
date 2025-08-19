package X;

import java.util.Map;

/* renamed from: X.084a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20989084a {
    public static C084Z LIZ(Map map) {
        Number number;
        if (map == null) {
            return null;
        }
        Object obj = map.get("timestamp");
        if (!(obj instanceof Number) || (number = (Number) obj) == null) {
            return null;
        }
        return new C084Z(Long.valueOf(number.longValue()));
    }
}
