package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("search_ai_preload_template_schema_config")
/* renamed from: X.00j3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C199800j3 {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        LIZ = listEmptyList;
        List<String> listEmptyList2 = (List) ABManager.getInstance().getValueSafely(true, "search_ai_preload_template_schema_config", 31744, List.class, listEmptyList);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZIZ = listEmptyList2;
    }
}
