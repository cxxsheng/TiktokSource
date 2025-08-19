package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.15ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20588915ae {
    public static C20589115ag LIZ(HashMap map) {
        Object obj;
        Long lValueOf;
        Object obj2;
        Long lValueOf2;
        Object obj3;
        String str;
        Object obj4;
        Long lValueOf3;
        Object obj5;
        Long lValueOf4;
        Object obj6;
        List list;
        Object obj7;
        List list2;
        Object obj8;
        String str2;
        Object obj9;
        String str3;
        Object obj10;
        List list3;
        Object obj11;
        String str4;
        Integer num;
        Integer num2;
        String str5;
        String str6;
        if (map != null) {
            obj = map.get("order_id");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str6 = (String) obj) != null) {
            lValueOf = Long.valueOf(Long.parseLong(str6));
        } else {
            lValueOf = null;
        }
        if (map != null) {
            obj2 = map.get("product_id");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof String) && (str5 = (String) obj2) != null) {
            lValueOf2 = Long.valueOf(Long.parseLong(str5));
        } else {
            lValueOf2 = null;
        }
        if (map != null) {
            obj3 = map.get(MiPushMessage.KEY_CONTENT);
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        if (map != null) {
            obj4 = map.get("content_count");
        } else {
            obj4 = null;
        }
        if ((obj4 instanceof Integer) && (num2 = (Integer) obj4) != null) {
            lValueOf3 = Long.valueOf(num2.intValue());
        } else {
            lValueOf3 = null;
        }
        if (map != null) {
            obj5 = map.get("rank_good");
        } else {
            obj5 = null;
        }
        if ((obj5 instanceof Integer) && (num = (Integer) obj5) != null) {
            lValueOf4 = Long.valueOf(num.intValue());
        } else {
            lValueOf4 = null;
        }
        if (map != null) {
            obj6 = map.get("photos");
        } else {
            obj6 = null;
        }
        if (obj6 instanceof List) {
            list = (List) obj6;
        } else {
            list = null;
        }
        if (map != null) {
            obj7 = map.get("videos");
        } else {
            obj7 = null;
        }
        if (obj7 instanceof List) {
            list2 = (List) obj7;
        } else {
            list2 = null;
        }
        if (map != null) {
            obj8 = map.get("product_price");
        } else {
            obj8 = null;
        }
        if (obj8 instanceof String) {
            str2 = (String) obj8;
        } else {
            str2 = null;
        }
        if (map != null) {
            obj9 = map.get("product_sales");
        } else {
            obj9 = null;
        }
        if (obj9 instanceof String) {
            str3 = (String) obj9;
        } else {
            str3 = null;
        }
        if (map != null) {
            obj10 = map.get("product_images");
        } else {
            obj10 = null;
        }
        if (obj10 instanceof List) {
            list3 = (List) obj10;
        } else {
            list3 = null;
        }
        if (map != null) {
            obj11 = map.get("product_title");
        } else {
            obj11 = null;
        }
        if (obj11 instanceof String) {
            str4 = (String) obj11;
        } else {
            str4 = null;
        }
        return new C20589115ag(lValueOf, lValueOf2, str, lValueOf3, lValueOf4, list, list2, str2, str3, list3, str4);
    }
}
