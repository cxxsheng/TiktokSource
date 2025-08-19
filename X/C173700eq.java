package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("layout_check_root")
/* renamed from: X.00eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C173700eq {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "layout_check_root", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
