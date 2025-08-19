package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("unread_count_opt")
/* renamed from: X.0yaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867430yaQ {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "unread_count_opt", 31744, 0) != 0) {
            return true;
        }
        return false;
    }
}
