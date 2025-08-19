package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* renamed from: X.0ncM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445790ncM {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C1463560o51 c1463560o51, LiveMode liveMode, String str) {
        boolean z;
        if (liveMode == LiveMode.VIDEO && str != null && UserIdCompat.Companion.compareEqual(str, LivePluginProperties.LIVE_LAST_START_LIVE_UID.LIZ()) && C1445930nca.LIZ.getValue().booleanValue() && LivePluginProperties.LIVE_HAS_START_BROADCAST.LIZ().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (c1463560o51 != null && z) {
            return true;
        }
        return false;
    }
}
