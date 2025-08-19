package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("search_result_report_thread_opt")
/* renamed from: X.01K3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01K3 {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "search_result_report_thread_opt", 31744, 0);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
