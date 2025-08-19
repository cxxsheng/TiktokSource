package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("publish_video_sync_xigua_step_2")
/* renamed from: X.0T9W, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T9W {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "publish_video_sync_xigua_step_2", 31744, 2) == 1 || ABManager.getInstance().getIntValue(true, "publish_video_sync_xigua_step_2", 31744, 2) == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        C0TIK currentUser;
        if (!LIZ()) {
            return false;
        }
        C0TIK currentUser2 = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        if ((currentUser2 == null || currentUser2.LIZIZ() != 1) && ((currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser()) == null || !currentUser.LIZJ())) {
            return false;
        }
        return true;
    }
}
