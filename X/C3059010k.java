package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("share_reflow_add_report")
/* renamed from: X.010k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3059010k {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "share_reflow_add_report", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
