package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("video_detail_page_transition_animation")
/* renamed from: X.013N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013N {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "video_detail_page_transition_animation", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
