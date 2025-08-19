package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("avtools_classics_mv_resolution_config")
/* renamed from: X.0154, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0154 {

    @Group(english = "default", isDefault = true, value = "default")
    public static final C749490TLk LIZ = new C749490TLk(false, "", "");

    @JvmStatic
    public static final C749490TLk LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C749490TLk c749490TLk = LIZ;
            C749490TLk c749490TLk2 = (C749490TLk) settingsManager.getValueSafely("avtools_classics_mv_resolution_config", C749490TLk.class, c749490TLk);
            if (c749490TLk2 != null) {
                return c749490TLk2;
            }
            return c749490TLk;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.cla18.cla19", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return LIZ;
        }
    }
}
