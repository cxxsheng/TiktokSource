package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_search_multi_chunk_opt")
/* renamed from: X.015H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015H {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_search_multi_chunk_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
