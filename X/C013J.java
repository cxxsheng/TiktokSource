package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("challenge_detail_refactor")
/* renamed from: X.013J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013J {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "challenge_detail_refactor", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
