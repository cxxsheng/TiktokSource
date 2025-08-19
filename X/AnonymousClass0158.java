package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

@SettingsKey("force_seclink_sync_firstjump")
/* renamed from: X.0158, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0158 {

    @Group
    public static final C345901Fu LIZ = new C345901Fu(false, 1000, new ArrayList());

    public static C345901Fu LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C345901Fu c345901Fu = LIZ;
            C345901Fu c345901Fu2 = (C345901Fu) settingsManager.getValueSafely("force_seclink_sync_firstjump", C345901Fu.class, c345901Fu);
            if (c345901Fu2 != null) {
                return c345901Fu2;
            }
            return c345901Fu;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec1.set1.sec41", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
