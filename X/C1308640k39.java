package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("teen_mode_share_enable")
/* renamed from: X.0k39, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308640k39 {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "teen_mode_share_enable", 31744, 1);

    public static boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
