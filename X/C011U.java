package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_gs_touch_prefetch")
/* renamed from: X.011U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011U {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_gs_touch_prefetch", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
