package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_player_release_fix")
/* renamed from: X.012O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012O {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_player_release_fix", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
