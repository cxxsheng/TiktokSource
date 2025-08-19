package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("show_grayed_share_to_daily_action")
/* renamed from: X.0eDV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084420eDV {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "show_grayed_share_to_daily_action", 31744, false);
    }
}
