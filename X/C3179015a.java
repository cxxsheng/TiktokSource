package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("im_groupowner_invite_aidouble2group")
/* renamed from: X.015a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3179015a {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "im_groupowner_invite_aidouble2group", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
