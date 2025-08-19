package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0W7R, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W7R {
    public static volatile C0W7R LIZIZ;
    public final Keva LIZ;

    public C0W7R() {
        try {
            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "PoiPreferences", 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.poi46", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("SharedPreferencesAnnotatedManager getSP failed ", th.getMessage()));
        }
    }
}
