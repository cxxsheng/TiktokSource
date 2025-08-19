package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_general_async_bind_manager_cache_prebind_on_scroll")
/* renamed from: X.00o2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C230700o2 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_general_async_bind_manager_cache_prebind_on_scroll", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
