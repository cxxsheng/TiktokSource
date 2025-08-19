package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("groupon_net_retry_plan")
/* renamed from: X.00at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C149200at {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "groupon_net_retry_plan", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
