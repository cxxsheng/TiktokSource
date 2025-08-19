package X;

import com.bytedance.android.locallife.core.service.LifeServiceManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0p4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501880p4p {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Map map, Function1 function1) {
        String str;
        String str2;
        String string;
        String str3;
        String str4;
        List<String> listLJJJJLL;
        String str5;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            str = (String) map.get("enterprise_tab_extra");
        } else {
            str = null;
        }
        Pair pairLJI = C16GP.LJI(str);
        if (map != null) {
            str2 = (String) map.get("activity_id");
        } else {
            str2 = null;
        }
        C1022990ccQ.LIZJ("product_id", str2, linkedHashMap);
        C1022990ccQ.LIZJ("source_id", (String) pairLJI.getFirst(), linkedHashMap);
        Integer num = (Integer) pairLJI.getSecond();
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        C1022990ccQ.LIZJ("source_type", string, linkedHashMap);
        if (map != null) {
            str3 = (String) map.get("poi_id");
        } else {
            str3 = null;
        }
        C1022990ccQ.LIZJ("from_poi_id", str3, linkedHashMap);
        if (map != null) {
            str4 = (String) map.get("order_id");
        } else {
            str4 = null;
        }
        C1022990ccQ.LIZJ("order_id", str4, linkedHashMap);
        C1022990ccQ.LIZJ("collect_new_user_guide", String.valueOf(C1501890p4q.LIZ()), linkedHashMap);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        linkedHashMap.putAll(((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZIZ());
        C16PI c16pi = C16PK.LIZ;
        if (c16pi == null || (listLJJJJLL = c16pi.LJJJJLL()) == null) {
            listLJJJJLL = C16PK.LIZIZ;
        }
        for (String str6 : listLJJJJLL) {
            if (map == null || (str5 = (String) map.get(str6)) == null) {
                if (function1 != null) {
                    str5 = (String) function1.invoke(str6);
                } else {
                    str5 = null;
                }
            }
            C1022990ccQ.LIZJ(str6, str5, linkedHashMap);
        }
        return linkedHashMap;
    }
}
