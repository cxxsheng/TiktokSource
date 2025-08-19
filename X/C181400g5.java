package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("poi_fps_opt_gcblock")
/* renamed from: X.00g5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C181400g5 {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "poi_fps_opt_gcblock", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
