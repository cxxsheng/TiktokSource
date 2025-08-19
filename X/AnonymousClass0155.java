package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("avtools_record_sticker_gray")
/* renamed from: X.0155, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0155 {

    @Group(isDefault = true, value = "default")
    public static final C01FX LIZ = new C01FX(false, "", 3);

    @JvmStatic
    public static final C01FX LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C01FX c01fx = LIZ;
            C01FX c01fx2 = (C01FX) settingsManager.getValueSafely("avtools_record_sticker_gray", C01FX.class, c01fx);
            if (c01fx2 != null) {
                return c01fx2;
            }
            return c01fx;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.gre1.rec74", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return LIZ;
        }
    }
}
