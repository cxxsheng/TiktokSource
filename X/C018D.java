package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_cold_start_opt_user_portrait_live")
/* renamed from: X.018D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018D {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_feed_cold_start_opt_user_portrait_live", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
