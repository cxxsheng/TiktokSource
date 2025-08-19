package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_prefetch_gs_from_result")
/* renamed from: X.013Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013Q {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_prefetch_gs_from_result", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
