package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_anniex_auto_play_fix")
/* renamed from: X.013S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013S {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_anniex_auto_play_fix", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
