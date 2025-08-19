package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("profile_my_header_live_status")
/* renamed from: X.00kK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C207700kK {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "profile_my_header_live_status", 31744, false)) {
            return true;
        }
        return false;
    }
}
