package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("avtools_cut_same_resolution_config")
/* renamed from: X.01B7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01B7 {

    @Group(english = "default", isDefault = true, value = "default")
    public static final C749510TLm LIZ = new C749510TLm(0, "", "", 25000000, 25000000, "", "");

    @JvmStatic
    public static final C749510TLm LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C749510TLm c749510TLm = LIZ;
            C749510TLm c749510TLm2 = (C749510TLm) settingsManager.getValueSafely("avtools_cut_same_resolution_config", C749510TLm.class, c749510TLm);
            if (c749510TLm2 != null) {
                return c749510TLm2;
            }
            return c749510TLm;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.cut1.cut15", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return LIZ;
        }
    }
}
