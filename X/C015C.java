package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

@ABKey("search_lynx_recycled_black_list")
/* renamed from: X.015C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015C {

    @Group(isDefault = true)
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        List<String> list;
        new C015C();
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        LIZ = listEmptyList;
        List list2 = (List) ABManager.getInstance().getValueSafely(true, "search_lynx_recycled_black_list", 31744, List.class, listEmptyList);
        if (list2 != null && (list = CollectionsKt___CollectionsKt.toList(list2)) != null) {
            listEmptyList = list;
        }
        LIZIZ = listEmptyList;
    }
}
