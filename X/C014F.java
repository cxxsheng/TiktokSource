package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.Map;

@ABKey("ec_search_history_block_list")
/* renamed from: X.014F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014F {

    @Group(isDefault = true, value = "默认Block列表")
    public static final Map<String, Integer> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ecom_search_order_center_inout_both_same_style_search", 1);
        LIZ = linkedHashMap;
    }
}
