package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("danmaku_play_listener_refactor")
/* renamed from: X.00nB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C225400nB {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "danmaku_play_listener_refactor", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
