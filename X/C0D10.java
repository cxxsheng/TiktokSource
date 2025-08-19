package X;

import java.util.List;
import java.util.Map;

/* renamed from: X.0D10, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D10 {
    public static C336420D0r LIZ(Map map) {
        Map map2;
        C330710Cr4 c330710Cr4LJII;
        List list;
        String str;
        Map map3;
        Map map4;
        String str2 = null;
        if (map == null) {
            return null;
        }
        Object obj = map.get("update_params");
        if (obj instanceof Map) {
            map2 = (Map) obj;
        } else {
            map2 = null;
        }
        Object obj2 = map.get("btm_fields");
        if ((obj2 instanceof Map) && (map4 = (Map) obj2) != null) {
            c330710Cr4LJII = C0D0O.LJII(map4);
        } else {
            c330710Cr4LJII = null;
        }
        Object obj3 = map.get("update_pass_through");
        if (obj3 instanceof List) {
            list = (List) obj3;
        } else {
            list = null;
        }
        Object obj4 = map.get("optimize_type");
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        Object obj5 = map.get("update_ultimate_params");
        if (obj5 instanceof Map) {
            map3 = (Map) obj5;
        } else {
            map3 = null;
        }
        Object obj6 = map.get("diff_schema");
        if (obj6 instanceof String) {
            str2 = (String) obj6;
        }
        return new C336420D0r(map2, list, c330710Cr4LJII, str, map3, str2);
    }
}
