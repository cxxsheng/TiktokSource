package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("skylight_unread_enable")
/* renamed from: X.00n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C224900n6 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "skylight_unread_enable", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
