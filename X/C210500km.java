package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_update_placeholder")
/* renamed from: X.00km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C210500km {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_update_placeholder", 31744, 0) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
