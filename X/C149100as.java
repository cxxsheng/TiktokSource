package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_dynamic_load_replace")
/* renamed from: X.00as, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C149100as {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_dynamic_load_replace", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
