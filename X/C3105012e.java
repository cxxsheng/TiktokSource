package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("aweme_onbind_opt")
/* renamed from: X.012e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3105012e {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "aweme_onbind_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
