package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("feed_launch_opt_other")
/* renamed from: X.0117, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0117 {
    public static final boolean LIZ;

    static {
        new AnonymousClass0117();
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_launch_opt_other", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
