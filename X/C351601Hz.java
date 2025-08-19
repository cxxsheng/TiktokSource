package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("vcd_v2_config_info")
/* renamed from: X.01Hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C351601Hz {
    @JvmStatic
    public static final C808100VgD LIZ() {
        try {
            return (C808100VgD) SettingsManager.getInstance().getValue("vcd_v2_config_info", C808100VgD.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.vc.vcd4", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
