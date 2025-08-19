package X;

import com.bytedance.android.shopping.slice.action.bottombtn.PDPBuyWithoutCheckParam;
import java.util.Map;

/* renamed from: X.0D0I, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0I {
    public static PDPBuyWithoutCheckParam LIZ(Map map) {
        String str;
        long jLongValue;
        long jLongValue2;
        boolean zBooleanValue;
        C330710Cr4 c330710Cr4LJII;
        Map map2;
        Boolean bool;
        Long l;
        Long l2;
        Map map3 = null;
        if (map == null) {
            return null;
        }
        Object obj = map.get("order_url");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = map.get("sec_activity_begin_time");
        if ((obj2 instanceof Long) && (l2 = (Long) obj2) != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        Object obj3 = map.get("sec_activity_end_time");
        if ((obj3 instanceof Long) && (l = (Long) obj3) != null) {
            jLongValue2 = l.longValue();
        } else {
            jLongValue2 = 0;
        }
        Object obj4 = map.get("has_sec_activity");
        if ((obj4 instanceof Boolean) && (bool = (Boolean) obj4) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object obj5 = map.get("btm_fields");
        if ((obj5 instanceof Map) && (map2 = (Map) obj5) != null) {
            c330710Cr4LJII = C0D0O.LJII(map2);
        } else {
            c330710Cr4LJII = null;
        }
        Object obj6 = map.get("update_params");
        if (obj6 instanceof Map) {
            map3 = (Map) obj6;
        }
        return new PDPBuyWithoutCheckParam(jLongValue, jLongValue2, zBooleanValue, str, c330710Cr4LJII, map3);
    }
}
