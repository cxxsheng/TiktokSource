package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("default_following_follower_permission")
/* renamed from: X.00oU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C233500oU {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "default_following_follower_permission", 31744, false);
    }
}
