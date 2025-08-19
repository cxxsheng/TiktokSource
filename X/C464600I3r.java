package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("optimize_launch_log_v2")
/* renamed from: X.0I3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464600I3r {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "optimize_launch_log_v2", 31744, 0);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ != 0) {
            return true;
        }
        return false;
    }
}
