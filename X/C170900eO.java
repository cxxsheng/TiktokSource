package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_skylight_not_expand_with_push")
/* renamed from: X.00eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C170900eO {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_skylight_not_expand_with_push", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
