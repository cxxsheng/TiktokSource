package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("friend_request_bubble_opt")
/* renamed from: X.119X, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C119X {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "friend_request_bubble_opt", 31744, false)) {
            return true;
        }
        return false;
    }
}
