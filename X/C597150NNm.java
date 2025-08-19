package X;

import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597150NNm {
    public static final Map<String, Object> LIZ(ShopSlcProductItemV2 shopSlcProductItemV2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(shopSlcProductItemV2, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(shopSlcProductItemV2.d);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(shopSlcProductItemV2.a);
        linkedHashMap2.putAll(shopSlcProductItemV2.b);
        linkedHashMap2.putAll(shopSlcProductItemV2.c);
        linkedHashMap2.put("slice_item_states", linkedHashMap);
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", linkedHashMap2));
    }
}
