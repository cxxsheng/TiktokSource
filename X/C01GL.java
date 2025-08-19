package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("album_with_camera_settings")
/* renamed from: X.01GL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GL {
    public static boolean LIZ() {
        C01GK c01gk = (C01GK) SettingsManager.getInstance().getValueSafely("album_with_camera_settings", C01GK.class, null);
        if (c01gk != null && c01gk.LIZ() == 1) {
            return true;
        }
        return false;
    }
}
