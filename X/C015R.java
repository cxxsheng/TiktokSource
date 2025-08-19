package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("notice_auto_fold")
/* renamed from: X.015R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015R {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "notice_auto_fold", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
