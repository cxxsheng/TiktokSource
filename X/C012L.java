package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("groupon_pre_request")
/* renamed from: X.012L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012L {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "groupon_pre_request", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
