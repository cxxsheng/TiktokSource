package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("familiar_tab_read_all_unread_aweme")
/* renamed from: X.0cej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024420cej {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "familiar_tab_read_all_unread_aweme", 31744, 0) == 1 || ABManager.getInstance().getIntValue(true, "familiar_tab_read_all_unread_aweme", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
