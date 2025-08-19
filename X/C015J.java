package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_experience_enable_flow_request")
/* renamed from: X.015J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015J {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "search_experience_enable_flow_request", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
