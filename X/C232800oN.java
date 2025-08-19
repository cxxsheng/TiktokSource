package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("iesec_choose_media_permission")
/* renamed from: X.00oN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C232800oN {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "iesec_choose_media_permission", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
