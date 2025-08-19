package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("recommend_user_debug_mode")
/* renamed from: X.01BC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BC {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "recommend_user_debug_mode", 31744, false);
    }
}
