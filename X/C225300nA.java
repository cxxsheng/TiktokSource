package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("danmaku_empty_track_opt")
/* renamed from: X.00nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C225300nA {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "danmaku_empty_track_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
