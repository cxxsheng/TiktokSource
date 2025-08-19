package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("auth_service_settings")
/* renamed from: X.0b7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965530b7k {
    public static C1532360prz LIZ() {
        try {
            return (C1532360prz) SettingsManager.getInstance().getValueSafely("auth_service_settings", C1532360prz.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.set1.aut55", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
