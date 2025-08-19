package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("lock_opt_appreport")
/* renamed from: X.00ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C197500ig {
    public static final boolean LIZ;

    static {
        new C197500ig();
        LIZ = ABManager.getInstance().getBooleanValue(true, "lock_opt_appreport", 31744, false);
    }
}
