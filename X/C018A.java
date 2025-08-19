package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_skylight_perf_opt")
/* renamed from: X.018A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018A {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_feed_skylight_perf_opt", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
