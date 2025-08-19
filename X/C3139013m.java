package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_enable_request_prefetch_list")
/* renamed from: X.013m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3139013m {

    @Group(isDefault = true, value = "默认值")
    public static final List<String> LIZ = new ArrayList();

    @JvmStatic
    public static final boolean LIZ(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        List list = (List) ABManager.getInstance().getValueSafely(true, "search_enable_request_prefetch_list", 31744, List.class, LIZ);
        if (list != null) {
            return list.contains(tabType);
        }
        return false;
    }
}
