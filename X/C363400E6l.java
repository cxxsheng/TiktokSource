package X;

import com.bytedance.android.ec.yata.common.biz.callback.YataRequestEventParams;
import java.util.Map;

/* renamed from: X.0E6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363400E6l {
    public static YataRequestEventParams LIZ(C0E62 c0e62) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Map<String, Object> mapLJJII = c0e62.LJJII();
        Object obj7 = null;
        if (mapLJJII != null) {
            obj = mapLJJII.get("api");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (mapLJJII != null) {
            obj2 = mapLJJII.get("header");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Map)) {
            obj2 = null;
        }
        Map map = (Map) obj2;
        if (map == null || map.isEmpty()) {
            if (mapLJJII != null) {
                obj3 = mapLJJII.get("headers");
            } else {
                obj3 = null;
            }
            if (!(obj3 instanceof Map)) {
                obj3 = null;
            }
            map = (Map) obj3;
        }
        if (mapLJJII != null) {
            obj4 = mapLJJII.get("config");
        } else {
            obj4 = null;
        }
        if (!(obj4 instanceof Map)) {
            obj4 = null;
        }
        Map map2 = (Map) obj4;
        if (mapLJJII != null) {
            obj5 = mapLJJII.get("query");
        } else {
            obj5 = null;
        }
        if (!(obj5 instanceof Map)) {
            obj5 = null;
        }
        Map map3 = (Map) obj5;
        if (mapLJJII != null) {
            obj6 = mapLJJII.get("body");
        } else {
            obj6 = null;
        }
        if (obj6 instanceof Map) {
            obj7 = obj6;
        }
        return new YataRequestEventParams(str, map, map2, map3, (Map) obj7);
    }
}
