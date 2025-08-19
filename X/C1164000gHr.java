package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("photo_search_show_image_toast_activity_config")
/* renamed from: X.0gHr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164000gHr {
    public static final C1164030gHu LIZ;

    static {
        C1164030gHu c1164030gHu = (C1164030gHu) SettingsManager.getInstance().getValueSafely("photo_search_show_image_toast_activity_config", C1164030gHu.class, null);
        if (c1164030gHu == null) {
            c1164030gHu = new C1164030gHu();
        }
        LIZ = c1164030gHu;
    }
}
