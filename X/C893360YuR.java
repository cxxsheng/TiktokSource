package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_lynx_card_template_downgrade_enable")
/* renamed from: X.0YuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893360YuR {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "search_lynx_card_template_downgrade_enable", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
