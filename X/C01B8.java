package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("personal_homepage_find_friends_adjust")
/* renamed from: X.01B8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01B8 {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "personal_homepage_find_friends_adjust", 31744, false);
    }
}
