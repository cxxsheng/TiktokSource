package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("use_new_bpea_check")
/* renamed from: X.017v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3252017v {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "use_new_bpea_check", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
