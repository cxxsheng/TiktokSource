package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusConfig;
import kotlin.jvm.JvmStatic;

@SettingsKey("special_plus_conf")
/* renamed from: X.01I1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01I1 {
    @JvmStatic
    public static final SpecialPlusConfig LIZ() {
        try {
            return (SpecialPlusConfig) SettingsManager.getInstance().getValue("special_plus_conf", SpecialPlusConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe3.spe15", "gspeplu1con", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
