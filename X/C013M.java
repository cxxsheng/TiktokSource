package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_saas_jump_type")
/* renamed from: X.013M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013M {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_saas_jump_type", 31744, 0) < 1) {
            z = false;
        }
        LIZ = z;
    }
}
