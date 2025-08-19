package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_frame_rate_opt")
/* renamed from: X.012c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3103012c {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_feed_frame_rate_opt", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
