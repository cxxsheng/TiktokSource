package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_notice_btn_strategy")
/* renamed from: X.00oV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C233600oV {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "follow_notice_btn_strategy", 31744, 0) > 0) {
            return true;
        }
        return false;
    }
}
