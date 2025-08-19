package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_challenge_interactive_stickers_offline")
/* renamed from: X.00nX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C227600nX {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_challenge_interactive_stickers_offline", 31744, 0) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
