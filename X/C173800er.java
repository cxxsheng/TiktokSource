package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("layout_check_swipe")
/* renamed from: X.00er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C173800er {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "layout_check_swipe", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
