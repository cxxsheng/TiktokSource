package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

@SettingsKey("lynx_sec_loadurl")
/* renamed from: X.01AK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AK {
    public static final C01AK LIZ = new C01AK();

    @Group
    public static final C5773026u LIZIZ = new C5773026u(false, false, false, new ArrayList(), false);

    public static C5773026u LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C5773026u c5773026u = LIZIZ;
            C5773026u c5773026u2 = (C5773026u) settingsManager.getValueSafely("lynx_sec_loadurl", C5773026u.class, c5773026u);
            if (c5773026u2 != null) {
                return c5773026u2;
            }
            return c5773026u;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.set1.lyn89", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZIZ;
        }
    }
}
