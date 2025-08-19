package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("teen_help_desk_config")
/* renamed from: X.0Ueb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781620Ueb {

    @Group
    public static final C781630Uec LIZ = new C781630Uec(false, null);

    public static C781630Uec LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C781630Uec c781630Uec = LIZ;
            C781630Uec c781630Uec2 = (C781630Uec) settingsManager.getValueSafely("teen_help_desk_config", C781630Uec.class, c781630Uec);
            if (c781630Uec2 != null) {
                return c781630Uec2;
            }
            return c781630Uec;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.hos.set1.hel5", "g", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
