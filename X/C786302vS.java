package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("recommend_card_refactor_enable")
/* renamed from: X.02vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C786302vS {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "recommend_card_refactor_enable", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
