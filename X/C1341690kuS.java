package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("profile_like_transfer_to_favorite")
/* renamed from: X.0kuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341690kuS {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "profile_like_transfer_to_favorite", 31744, 0);
        if (intValue > 0 && intValue == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue != 2) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
