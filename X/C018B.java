package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("storage_intensive_opt_ab")
/* renamed from: X.018B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018B {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "storage_intensive_opt_ab", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
