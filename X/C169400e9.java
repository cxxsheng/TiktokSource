package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("offline_active_cache_disable_old_dash_expire_check")
/* renamed from: X.00e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C169400e9 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "offline_active_cache_disable_old_dash_expire_check", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
