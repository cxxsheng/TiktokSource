package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("challenge_use_format_in_live")
/* renamed from: X.015M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015M {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "challenge_use_format_in_live", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
