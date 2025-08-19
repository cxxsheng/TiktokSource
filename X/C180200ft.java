package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("delete_location_time_limit")
/* renamed from: X.00ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C180200ft {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "delete_location_time_limit", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
