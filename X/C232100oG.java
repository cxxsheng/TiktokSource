package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("search_fast_slow_slide_tab_list")
/* renamed from: X.00oG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C232100oG {

    @Group(isDefault = true, value = "线上对照")
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        LIZ = listEmptyList;
        List<String> list = (List) ABManager.getInstance().getValueSafely(true, "search_fast_slow_slide_tab_list", 31744, List.class, listEmptyList);
        if (list != null) {
            listEmptyList = list;
        }
        LIZIZ = listEmptyList;
    }
}
