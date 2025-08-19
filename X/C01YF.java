package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("trade_large_screen_compat")
/* renamed from: X.01YF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YF {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "trade_large_screen_compat", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
