package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_ecom_search_goods_image_lynx_v2")
/* renamed from: X.0h3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193820h3x {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_ecom_search_goods_image_lynx_v2", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
