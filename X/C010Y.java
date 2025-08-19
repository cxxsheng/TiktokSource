package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("task_page_preload")
/* renamed from: X.010Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010Y {

    @Group
    public static final C358101Km LIZ = new C358101Km(null, null);

    public static C358101Km LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C358101Km c358101Km = LIZ;
            C358101Km c358101Km2 = (C358101Km) settingsManager.getValueSafely("task_page_preload", C358101Km.class, c358101Km);
            if (c358101Km2 != null) {
                return c358101Km2;
            }
            return c358101Km;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.tas51", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
