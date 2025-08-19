package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_video_play_event_opt")
/* renamed from: X.00kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C211200kt {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_video_play_event_opt", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
