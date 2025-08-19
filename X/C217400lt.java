package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_play_session_opt")
/* renamed from: X.00lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C217400lt {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_feed_play_session_opt", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
