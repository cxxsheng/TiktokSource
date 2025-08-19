package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("network_monitor_config")
/* renamed from: X.0UdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780970UdY {
    static {
        new C780970UdY();
    }

    @JvmStatic
    public static final C980350bVe LIZ() {
        C980350bVe c980350bVe;
        try {
            c980350bVe = (C980350bVe) SettingsManager.getInstance().getValue("network_monitor_config", C980350bVe.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.DetectorParamSettings", "gpar2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (c980350bVe == null) {
            return new C980350bVe(new String[]{"114.114.114.114:80", "aweme-eagle-hl.snssdk.com:443", "www.baidu.com:443"});
        }
        return c980350bVe;
    }
}
