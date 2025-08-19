package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("preload_gather_mode")
/* renamed from: X.00oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC234500oe {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "preload_gather_mode", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
