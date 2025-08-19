package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("pz_config_binson_opt")
/* renamed from: X.00mJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C220000mJ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pz_config_binson_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
