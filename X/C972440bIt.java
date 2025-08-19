package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("groupon_net_error_view_plan")
/* renamed from: X.0bIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972440bIt {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "groupon_net_error_view_plan", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
