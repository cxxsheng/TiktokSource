package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("search_ai_feed_entrance_list")
/* renamed from: X.00j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C200100j6 {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        LIZ = listEmptyList;
        LIZIZ = (List) ABManager.getInstance().getValueSafely(true, "search_ai_feed_entrance_list", 31744, List.class, listEmptyList);
    }
}
