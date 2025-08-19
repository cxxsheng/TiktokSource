package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("avtools_multi_aspect_ratio_optimize")
/* renamed from: X.0RD4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RD4 {

    @Group(isDefault = true, value = "default")
    public static final C0RD5 LIZ = new C0RD5(false, false, false);

    @JvmStatic
    public static final boolean LIZ() {
        return LIZJ().LIZ();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        return LIZJ().LIZLLL();
    }

    @JvmStatic
    public static final C0RD5 LIZJ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0RD5 c0rd5 = LIZ;
            C0RD5 c0rd52 = (C0RD5) settingsManager.getValueSafely("avtools_multi_aspect_ratio_optimize", C0RD5.class, c0rd5);
            if (c0rd52 != null) {
                return c0rd52;
            }
            return c0rd5;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.asp1.asp3", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return LIZ;
        }
    }
}
