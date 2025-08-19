package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_container_reverse")
/* renamed from: X.01VA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01VA {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_container_reverse", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
