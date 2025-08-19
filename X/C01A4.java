package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("groupon_feed_new_fps_settings")
/* renamed from: X.01A4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01A4 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        if (SettingsManager.getInstance().getIntValue("groupon_feed_new_fps_settings", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (SettingsManager.getInstance().getIntValue("groupon_feed_new_fps_settings", 1) != 2) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
