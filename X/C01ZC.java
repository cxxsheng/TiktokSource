package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* renamed from: X.01ZC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZC {
    @JvmStatic
    public static final String LIZIZ() {
        try {
            return C01Z8.LIZIZ.LIZ.getEPlatformSettings().getJumpRedirectUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.epl.es", "gred1ur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "https://api.amemv.com/insights/product/page?forbidden=true";
        }
    }

    @JvmStatic
    public static final String LIZ() {
        try {
            return C01Z8.LIZIZ.LIZ.getEPlatformSettings().getBlockHint();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.epl.es", "gblhin", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112bee);
        }
    }
}
