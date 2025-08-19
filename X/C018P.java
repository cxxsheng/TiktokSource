package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_ec_prefetch_hotlist")
/* renamed from: X.018P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018P {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_ec_prefetch_hotlist", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
