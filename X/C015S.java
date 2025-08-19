package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("simplayer_feedback")
/* renamed from: X.015S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015S {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "simplayer_feedback", 31744, false)) {
            return true;
        }
        return false;
    }
}
