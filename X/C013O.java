package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("video_detail_page_exit_transition_animation")
/* renamed from: X.013O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013O {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C013N.LIZ && ABManager.getInstance().getIntValue(true, "video_detail_page_exit_transition_animation", 31744, 0) == 1) {
            z = true;
        }
        LIZ = z;
    }
}
