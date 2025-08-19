package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("lynx_list_scroll_async_bind")
/* renamed from: X.015L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015L {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "lynx_list_scroll_async_bind", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
