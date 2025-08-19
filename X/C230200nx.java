package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_anniex_black_enable")
/* renamed from: X.00nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C230200nx {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_anniex_black_enable", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
