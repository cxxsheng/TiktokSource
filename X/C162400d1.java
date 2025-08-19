package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("profile_empty_post_task_style")
/* renamed from: X.00d1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C162400d1 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "profile_empty_post_task_style", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
