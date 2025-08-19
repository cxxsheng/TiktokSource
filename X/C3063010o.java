package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("red_packet_feedback_enhance")
/* renamed from: X.010o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3063010o {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "red_packet_feedback_enhance", 31744, 0) != 0) {
            return true;
        }
        return false;
    }
}
