package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("add_friends_fans_notice_isolate_enable")
/* renamed from: X.108M, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C108M {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "add_friends_fans_notice_isolate_enable", 31744, false) && C108K.LIZ.LIZ()) {
            return true;
        }
        return false;
    }
}
