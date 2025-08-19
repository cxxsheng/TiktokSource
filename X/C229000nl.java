package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ai_search_share_screen_shot_bugfix")
/* renamed from: X.00nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C229000nl {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ai_search_share_screen_shot_bugfix", 31744, 1) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
