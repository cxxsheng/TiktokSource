package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("live_vs_center_deeplink")
/* renamed from: X.019Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019Y {

    @Group(isDefault = true, value = "节目中心默认配置")
    public static final C01JA LIZ = new C01JA();

    @JvmStatic
    public static final C01JA LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C01JA c01ja = LIZ;
            C01JA c01ja2 = (C01JA) settingsManager.getValueSafely("live_vs_center_deeplink", C01JA.class, c01ja);
            if (c01ja2 != null) {
                return c01ja2;
            }
            return c01ja;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ex.qrc14", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
