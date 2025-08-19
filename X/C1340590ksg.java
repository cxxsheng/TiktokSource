package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0ksg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1340590ksg implements C0SIU {
    public final Aweme LIZ(String str) {
        return AwemeService.LJIJI().getAwemeById(str);
    }

    public final Aweme LIZJ(Aweme aweme) {
        return AwemeService.LJIJI().LLIIIZ(aweme);
    }

    public final Aweme LIZIZ(String str, String str2) {
        try {
            return DetailApi.LIZIZ(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ini2.avs5", "qaw", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
