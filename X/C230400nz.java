package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_search_intermediate_card_status_enable")
/* renamed from: X.00nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C230400nz {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_search_intermediate_card_status_enable", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
