package X;

import java.util.Map;

/* renamed from: X.0N1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591500N1t {
    public final Map<String, Object> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final float LIZLLL;
    public final long LJ;
    public final boolean LJFF;

    public C591500N1t(Map<String, ? extends Object> map) {
        Object obj;
        long jCurrentTimeMillis;
        boolean zBooleanValue;
        Boolean bool;
        Long l;
        Object obj2;
        String string;
        Object obj3;
        String string2;
        Object obj4;
        String string3;
        this.LIZ = map;
        String str = "";
        this.LIZIZ = (map == null || (obj4 = map.get("page_name")) == null || (string3 = obj4.toString()) == null) ? "" : string3;
        if (map != null && (obj3 = map.get("enter_from")) != null && (string2 = obj3.toString()) != null) {
            str = string2;
        }
        this.LIZJ = str;
        this.LIZLLL = Float.parseFloat((map == null || (obj2 = map.get("ec_device_score")) == null || (string = obj2.toString()) == null) ? "0" : string);
        if (map != null) {
            obj = map.get("real_open_time");
        } else {
            obj = null;
        }
        if ((obj instanceof Long) && (l = (Long) obj) != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.LJ = jCurrentTimeMillis;
        Object obj5 = map != null ? map.get("is_guide_to_mall_by_schema") : null;
        if ((obj5 instanceof Boolean) && (bool = (Boolean) obj5) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJFF = zBooleanValue;
    }
}
