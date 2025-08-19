package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mall_snapboost")
/* renamed from: X.00bA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C150900bA {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mall_snapboost", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
