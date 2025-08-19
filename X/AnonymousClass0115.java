package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_remove_reverse")
/* renamed from: X.0115, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0115 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_remove_reverse", 31744, 0) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
