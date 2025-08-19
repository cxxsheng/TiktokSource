package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("groupon_refresh_leave_timeout")
/* renamed from: X.01N4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01N4 {
    public static Long LIZ;

    public static long LIZ() {
        if (LIZ == null) {
            LIZ = Long.valueOf(ABManager.getInstance().getLongValue(true, "groupon_refresh_leave_timeout", 31744, -1L));
        }
        Long l = LIZ;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }
}
