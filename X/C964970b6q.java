package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@ABKey("bdp_api_joinChatGroup")
/* renamed from: X.0b6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964970b6q {

    @Group("小程序支持群聊实验")
    public static final C964980b6r LIZ = new C964980b6r();

    public static boolean LIZ(String curAppId) {
        Intrinsics.checkNotNullParameter(curAppId, "curAppId");
        try {
            C964980b6r c964980b6r = (C964980b6r) ABManager.getInstance().getValueSafely(true, "bdp_api_joinChatGroup", 31744, C964980b6r.class, LIZ);
            if (c964980b6r != null) {
                int iLIZIZ = c964980b6r.LIZIZ();
                if (c964980b6r.LIZ().contains(curAppId) && iLIZIZ == 0) {
                    return false;
                }
                return true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.ab.ex.bdp103", "isenajocha3gr", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }
}
