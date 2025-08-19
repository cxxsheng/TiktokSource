package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

@ABKey("search_dynamic_popup_anchor_in_schema")
/* renamed from: X.019j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3292019j {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        List<String> list;
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("lynxview_popup");
        LIZ = listMutableListOf;
        List list2 = (List) ABManager.getInstance().getValueSafely(true, "search_dynamic_popup_anchor_in_schema", 31744, List.class, listMutableListOf);
        if (list2 != null && (list = CollectionsKt___CollectionsKt.toList(list2)) != null) {
            listMutableListOf = list;
        }
        LIZIZ = listMutableListOf;
    }
}
