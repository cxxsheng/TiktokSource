package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("feed_disaster_recovery_delete_old_keva_data")
/* renamed from: X.00c9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C157000c9 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_disaster_recovery_delete_old_keva_data", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
