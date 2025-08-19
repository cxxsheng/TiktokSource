package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("groupon_diamond_strict_cache")
/* renamed from: X.00b0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C149900b0 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "groupon_diamond_strict_cache", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
