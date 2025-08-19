package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.00FX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00FX {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_video_width_bitrate_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
