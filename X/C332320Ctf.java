package X;

import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0Ctf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332320Ctf {
    public static C332350Cti LIZ(Map map) {
        C332670CuE c332670CuE;
        Map map2;
        Map map3;
        ArrayList arrayList;
        Integer numValueOf;
        Integer numValueOf2;
        String strLJIILL;
        Map map4;
        C330710Cr4 c330710Cr4LJII = null;
        if (map == null) {
            return null;
        }
        Integer numValueOf3 = Integer.valueOf(ExtensionsKt.asInt(map.get("scene_type"), 0));
        Integer numValueOf4 = Integer.valueOf(ExtensionsKt.asInt(map.get("action_type"), 0));
        Object obj = map.get(MiPushMessage.KEY_EXTRA);
        if ((obj instanceof Map) && (map3 = (Map) obj) != null) {
            String strValueOf = String.valueOf(map3.get("sku_from"));
            Boolean boolValueOf = Boolean.valueOf(ExtensionsKt.asBoolean(map3.get("is_groupbuying")));
            Boolean boolValueOf2 = Boolean.valueOf(ExtensionsKt.asBoolean(map3.get("is_custombuying")));
            Boolean boolValueOf3 = Boolean.valueOf(ExtensionsKt.asBoolean(map3.get("scroll_to_installment")));
            Integer numValueOf5 = Integer.valueOf(ExtensionsKt.asInt(map3.get("term_count"), 0));
            Object obj2 = map3.get("default_spec_ids");
            if (!(obj2 instanceof List)) {
                arrayList = null;
            } else {
                Iterable iterable = (Iterable) obj2;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(C0DZ4.LJIILL(it.next()));
                }
            }
            Object obj3 = map3.get("ultimate_buy_ab");
            if (obj3 != null) {
                numValueOf = Integer.valueOf(ExtensionsKt.asInt(obj3, 0));
            } else {
                numValueOf = null;
            }
            Object obj4 = map3.get("force_yata_sku");
            if (obj4 != null) {
                numValueOf2 = Integer.valueOf(ExtensionsKt.asInt(obj4, 0));
            } else {
                numValueOf2 = null;
            }
            Object obj5 = map3.get("biz_identifier");
            if (obj5 != null) {
                strLJIILL = C0DZ4.LJIILL(obj5);
            } else {
                strLJIILL = null;
            }
            Object obj6 = map3.get("track_extra");
            if (obj6 instanceof Map) {
                map4 = (Map) obj6;
            } else {
                map4 = null;
            }
            c332670CuE = new C332670CuE(strValueOf, boolValueOf, boolValueOf2, boolValueOf3, numValueOf5, arrayList, numValueOf, numValueOf2, strLJIILL, map4);
        } else {
            c332670CuE = null;
        }
        Object obj7 = map.get("btm_fields");
        if ((obj7 instanceof Map) && (map2 = (Map) obj7) != null) {
            c330710Cr4LJII = C0D0O.LJII(map2);
        }
        return new C332350Cti(numValueOf3, numValueOf4, c332670CuE, c330710Cr4LJII);
    }
}
