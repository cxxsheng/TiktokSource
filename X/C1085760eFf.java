package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_xigua_share")
/* renamed from: X.0eFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085760eFf {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_xigua_share", 31744, true)) {
            return true;
        }
        return false;
    }
}
