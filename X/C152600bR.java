package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("check_feed_adapter_data_error")
/* renamed from: X.00bR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C152600bR {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "check_feed_adapter_data_error", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
