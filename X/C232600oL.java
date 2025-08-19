package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_mall_layout_inflate_opt")
/* renamed from: X.00oL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C232600oL {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_mall_layout_inflate_opt", 31744, 0) > 0) {
            return true;
        }
        return false;
    }
}
