package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_mall_homepage_FPS_opt")
/* renamed from: X.0ND2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ND2 {
    public static final C0ND2 LIZ = new C0ND2();

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_mall_homepage_FPS_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
