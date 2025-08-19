package X;

import java.util.List;
import java.util.Map;

/* renamed from: X.0Cln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327440Cln {
    public static List LIZ(Map map) {
        Object obj;
        Object obj2;
        Map map2;
        if (map != null) {
            obj = map.get("nav");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            obj2 = map2.get("right_btns");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof List)) {
            return null;
        }
        return (List) obj2;
    }
}
