package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_manual_refresh_by_cache_v4")
/* renamed from: X.01A9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01A9 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "follow_feed_manual_refresh_by_cache_v4", 31744, 0);
        if (intValue != 1 && intValue != 2) {
            z = false;
        } else {
            z = true;
        }
        LIZ = z;
        if (intValue != 1) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
