package X;

import com.ss.android.ugc.aweme.trade.goods.collectguide.GuideFrequencyHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0p4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501900p4r {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Map map, Function1 function1) {
        String str;
        String str2;
        String string;
        String str3;
        String str4;
        String str5;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            str = (String) map.get("enterprise_tab_extra");
        } else {
            str = null;
        }
        Pair pairLJI = C16GN.LJI(str);
        if (map != null) {
            str2 = (String) map.get("activity_id");
        } else {
            str2 = null;
        }
        C1022980ccP.LIZIZ("product_id", str2, linkedHashMap);
        C1022980ccP.LIZIZ("source_id", (String) pairLJI.getFirst(), linkedHashMap);
        Integer num = (Integer) pairLJI.getSecond();
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        C1022980ccP.LIZIZ("source_type", string, linkedHashMap);
        if (map != null) {
            str3 = (String) map.get("poi_id");
        } else {
            str3 = null;
        }
        C1022980ccP.LIZIZ("from_poi_id", str3, linkedHashMap);
        if (map != null) {
            str4 = (String) map.get("order_id");
        } else {
            str4 = null;
        }
        C1022980ccP.LIZIZ("order_id", str4, linkedHashMap);
        Lazy<InterfaceC20802916Lw> lazy = GuideFrequencyHelper.LIZ;
        C1022980ccP.LIZIZ("collect_new_user_guide", String.valueOf(C1501910p4s.LIZ()), linkedHashMap);
        for (String str6 : C16PJ.LJIIIIZZ()) {
            if (map == null || (str5 = (String) map.get(str6)) == null) {
                if (function1 != null) {
                    str5 = (String) function1.invoke(str6);
                } else {
                    str5 = null;
                }
            }
            C1022980ccP.LIZIZ(str6, str5, linkedHashMap);
        }
        return linkedHashMap;
    }
}
