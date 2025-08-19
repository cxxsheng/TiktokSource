package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("skylight_auto_refresh_duration")
/* renamed from: X.00k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C206200k5 {
    public static final long LIZ;

    static {
        long longValue;
        new C206200k5();
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null) {
            longValue = aBManager.getLongValue(true, "skylight_auto_refresh_duration", 31744, 300L);
        } else {
            longValue = 300;
        }
        LIZ = longValue;
    }
}
