package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("sort_and_filter_dynamic_refresh")
/* renamed from: X.0gkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181590gkE {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "sort_and_filter_dynamic_refresh", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
