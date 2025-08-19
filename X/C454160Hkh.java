package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("lock_opt_user_push")
/* renamed from: X.0Hkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454160Hkh {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        if (!C1IIL.LJFF()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "lock_opt_user_push", 31744, false);
        }
        LIZ = booleanValue;
    }
}
