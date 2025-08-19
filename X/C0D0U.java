package X;

import java.util.Map;

/* renamed from: X.0D0U, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0U {
    public static C0D0R LIZ(Map map) {
        String str;
        String str2;
        String str3;
        Map map2 = null;
        if (map == null) {
            return null;
        }
        Object obj = map.get("page_name");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = map.get("action_name");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        Object obj3 = map.get("rate_type");
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        Object obj4 = map.get("category");
        if (obj4 instanceof Map) {
            map2 = (Map) obj4;
        }
        return new C0D0R(str, str2, str3, map2);
    }
}
