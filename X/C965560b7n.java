package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("webcast_redirect")
/* renamed from: X.0b7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965560b7n {

    @Group(isDefault = true)
    public static final C965570b7o LIZ = new C965570b7o();

    public static C965570b7o LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C965570b7o c965570b7o = LIZ;
            C965570b7o c965570b7o2 = (C965570b7o) settingsManager.getValueSafely("webcast_redirect", C965570b7o.class, c965570b7o);
            if (c965570b7o2 != null) {
                return c965570b7o2;
            }
            return c965570b7o;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.set1.web89", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
