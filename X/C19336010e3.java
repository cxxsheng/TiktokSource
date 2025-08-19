package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_recommend_card_cross_page_dedup_user")
/* renamed from: X.10e3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19336010e3 {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_recommend_card_cross_page_dedup_user", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
