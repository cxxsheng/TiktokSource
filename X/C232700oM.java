package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_community_share_detail_url_opt")
/* renamed from: X.00oM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C232700oM {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_community_share_detail_url_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
