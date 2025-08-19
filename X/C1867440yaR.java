package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("msg_tab_unread_count_refactor_exp")
/* renamed from: X.0yaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867440yaR {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "msg_tab_unread_count_refactor_exp", 31744, 0) != 0) {
            return true;
        }
        return false;
    }
}
