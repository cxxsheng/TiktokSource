package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_im_default_pin")
/* renamed from: X.00mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C222600mj {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flow_im_default_pin", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
