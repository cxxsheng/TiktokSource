package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("xr_security_terminal")
/* renamed from: X.014Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014Q {

    @Group(isDefault = true, value = "默认关闭")
    public static final C01F2 LIZ;
    public static final C01F2 LIZIZ;

    static {
        C01F2 c01f2 = new C01F2(false, false, false);
        LIZ = c01f2;
        try {
            C01F2 c01f22 = (C01F2) SettingsManager.getInstance().getValueSafely("xr_security_terminal", C01F2.class, c01f2);
            if (c01f22 != null) {
                c01f2 = c01f22;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ab.XrSecurityTerminalSetting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c01f2 = LIZ;
        }
        LIZIZ = c01f2;
    }
}
