package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("yellow_point_on_demond")
/* renamed from: X.00by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C155900by {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "yellow_point_on_demond", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
