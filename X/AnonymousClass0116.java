package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("comment_medium_shrink_3x_opt")
/* renamed from: X.0116, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0116 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "comment_medium_shrink_3x_opt", 31744, 0);
        if (intValue > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue != 3) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
