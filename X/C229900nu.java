package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_search_video_progress_pass_gid")
/* renamed from: X.00nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C229900nu {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "nearby_search_video_progress_pass_gid", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
