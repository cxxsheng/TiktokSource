package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ai_search_share_screen_shot_debug")
/* renamed from: X.018k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3267018k {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ai_search_share_screen_shot_debug", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
