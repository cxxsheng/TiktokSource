package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.NetworkService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.network.INetwork;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818230VwY {
    @JvmStatic
    public static final INetwork LIZ() {
        try {
            INetwork iNetworkLJI = NetworkService.LJI();
            if (iNetworkLJI != null) {
                return iNetworkLJI;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.net52", "g", "java/lang/Exception", ProfileManager.VERSION);
        }
        throw new IllegalStateException("SPI未获取到INetwork实例");
    }
}
