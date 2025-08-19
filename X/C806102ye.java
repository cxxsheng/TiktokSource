package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_mate_recommend_when_video")
/* renamed from: X.02ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C806102ye {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_mate_recommend_when_video", 31744, true) && C19362310iI.LIZIZ.LJIIIIZZ()) {
            return true;
        }
        return false;
    }
}
