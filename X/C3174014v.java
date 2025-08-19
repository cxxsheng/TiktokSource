package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("profile_mate_entrance_guide_order_debug")
/* renamed from: X.014v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3174014v {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "profile_mate_entrance_guide_order_debug", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
