package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_ec_prefetch_gswords")
/* renamed from: X.018O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018O {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_ec_prefetch_gswords", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
