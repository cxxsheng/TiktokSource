package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_search_list_lynx_re_render")
/* renamed from: X.01B0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01B0 {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_search_list_lynx_re_render", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
