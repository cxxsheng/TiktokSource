package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("feed_video_client_show_enable")
/* renamed from: X.00gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C183400gP {
    public static final boolean LIZ;

    public static boolean LIZ() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_video_client_show_enable", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
