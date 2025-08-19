package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("feed_cache_load_for_donation_exp")
/* renamed from: X.00e7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C169200e7 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_cache_load_for_donation_exp", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
