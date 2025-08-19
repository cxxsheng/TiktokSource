package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mix_video_profile_request_opt")
/* renamed from: X.00ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C160500ci {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mix_video_profile_request_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
