package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("aweme_lite_mall_use_video_h265")
/* renamed from: X.015P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015P {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "aweme_lite_mall_use_video_h265", 31744, false)) {
            return true;
        }
        return false;
    }
}
