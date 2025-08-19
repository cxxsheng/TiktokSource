package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_biz_priority_in_deep_mode")
/* renamed from: X.00na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C227900na {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_ai_biz_priority_in_deep_mode", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
