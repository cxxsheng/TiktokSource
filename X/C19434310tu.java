package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("profile_ulike_invitation_exp")
/* renamed from: X.10tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19434310tu {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "profile_ulike_invitation_exp", 31744, 0);
        if (intValue == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (intValue == 0) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
