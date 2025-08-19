package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("sysoptimizer_boot_finish_work_opt_ab")
/* renamed from: X.01En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C342601En {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "sysoptimizer_boot_finish_work_opt_ab", 31744, 0);

    @JvmStatic
    public static final boolean LIZ(int i, boolean z) {
        if ((i & LIZ) > 0 && C709802j7.LIZIZ()) {
            return z;
        }
        if (!z) {
            return true;
        }
        return false;
    }
}
