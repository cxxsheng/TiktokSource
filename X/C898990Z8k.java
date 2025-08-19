package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_request_dynamic_tab")
/* renamed from: X.0Z8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898990Z8k {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_request_dynamic_tab", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
