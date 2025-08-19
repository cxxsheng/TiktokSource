package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_search_reorder_tab")
/* renamed from: X.01Ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C331501Ag {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_search_reorder_tab", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
