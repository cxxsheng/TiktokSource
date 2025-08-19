package X;

import java.util.Map;

/* renamed from: X.0D13, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D13 {
    public static C336490D0y LIZ(Map map) {
        Object obj;
        Object obj2;
        Integer numValueOf;
        Number number;
        Object obj3 = null;
        if (map != null) {
            obj = map.get("post_action");
        } else {
            obj = null;
        }
        String strValueOf = String.valueOf(obj);
        if (map != null) {
            obj2 = map.get("type");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
            numValueOf = Integer.valueOf(number.intValue());
        } else {
            numValueOf = null;
        }
        if (map != null) {
            obj3 = map.get("page");
        }
        return new C336490D0y(strValueOf, numValueOf, String.valueOf(obj3));
    }
}
