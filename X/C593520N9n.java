package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_mall_cms_support_skin_theme")
/* renamed from: X.0N9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593520N9n {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_mall_cms_support_skin_theme", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
