package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_deepqa_enable_x2c")
/* renamed from: X.00am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C148500am {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_deepqa_enable_x2c", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
