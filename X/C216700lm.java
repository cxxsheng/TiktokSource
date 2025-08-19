package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("friends_tab_yellow_num_avatar_icon_enable")
/* renamed from: X.00lm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C216700lm {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "friends_tab_yellow_num_avatar_icon_enable", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
