package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.MonitorSdkBulletConfig;

@SettingsKey("monitor_sdk_bullet_config")
/* renamed from: X.01Hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C350601Hp {

    @Group("monitor_sdk_bullet_config")
    public static MonitorSdkBulletConfig LIZ;

    public static MonitorSdkBulletConfig LIZ() {
        MonitorSdkBulletConfig monitorSdkBulletConfig = LIZ;
        if (monitorSdkBulletConfig != null) {
            return monitorSdkBulletConfig;
        }
        try {
            LIZ = (MonitorSdkBulletConfig) SettingsManager.getInstance().getValue("monitor_sdk_bullet_config", MonitorSdkBulletConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.mon33", "gint1con", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return LIZ;
    }
}
