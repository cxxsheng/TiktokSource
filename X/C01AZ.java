package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_list_request_advance_time")
/* renamed from: X.01AZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AZ {
    public static final long LIZ;

    static {
        long longValue = ABManager.getInstance().getLongValue(true, "follow_list_request_advance_time", 31744, 5L);
        if (longValue > 0) {
            boolean z = C01AY.LIZ;
        }
        LIZ = longValue;
    }
}
