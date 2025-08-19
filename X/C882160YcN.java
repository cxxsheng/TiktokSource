package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("is_simplified_product_bg")
/* renamed from: X.0YcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882160YcN {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "is_simplified_product_bg", 31744, false)) {
            return true;
        }
        return false;
    }
}
