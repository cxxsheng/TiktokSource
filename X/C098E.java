package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_long_video_detail_panel_expand")
/* renamed from: X.098E, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C098E {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_long_video_detail_panel_expand", 31744, 0) == 2 || ABManager.getInstance().getIntValue(true, "enable_long_video_detail_panel_expand", 31744, 0) == 3) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_long_video_detail_panel_expand", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
