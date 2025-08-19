package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_video_creation_using_player_cache")
/* renamed from: X.1CXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236231CXq {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_video_creation_using_player_cache", 31744, 3) == 2 || ABManager.getInstance().getIntValue(true, "enable_video_creation_using_player_cache", 31744, 3) == 3) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_video_creation_using_player_cache", 31744, 3) == 3) {
            return true;
        }
        return false;
    }
}
