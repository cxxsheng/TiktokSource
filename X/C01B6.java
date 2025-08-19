package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("friend_tab_add_recommend")
/* renamed from: X.01B6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01B6 {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "friend_tab_add_recommend", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
