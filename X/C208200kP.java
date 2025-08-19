package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("profile_mate_entrance_guide_style")
/* renamed from: X.00kP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C208200kP {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "profile_mate_entrance_guide_style", 31744, 0) == 0) {
            return true;
        }
        return false;
    }
}
