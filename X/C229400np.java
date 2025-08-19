package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AIGC_home_page_on_boarding")
/* renamed from: X.00np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C229400np {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "AIGC_home_page_on_boarding", 31744, 1) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
