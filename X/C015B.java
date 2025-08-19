package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

@ABKey("search_lynx_error_code_blacklist")
/* renamed from: X.015B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015B {

    @Group(isDefault = true, value = "动态化错误上报code黑名单")
    public static final List<Integer> LIZ;
    public static final List<Integer> LIZIZ;

    static {
        List<Integer> list;
        List<Integer> listListOf = CollectionsKt__CollectionsJVMKt.listOf(201);
        LIZ = listListOf;
        List list2 = (List) ABManager.getInstance().getValueSafely(true, "search_lynx_recycled_black_list", 31744, List.class, C015C.LIZ);
        if (list2 != null && (list = CollectionsKt___CollectionsKt.toList(list2)) != null) {
            listListOf = list;
        }
        LIZIZ = listListOf;
    }
}
