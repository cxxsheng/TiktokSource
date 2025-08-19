package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("photo_search_show_image_toast_config")
/* renamed from: X.0gHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164010gHs {
    public static final C1164020gHt LIZ;

    static {
        C1164020gHt c1164020gHt = (C1164020gHt) SettingsManager.getInstance().getValueSafely("photo_search_show_image_toast_config", C1164020gHt.class, null);
        if (c1164020gHt == null) {
            c1164020gHt = new C1164020gHt();
            c1164020gHt.LJIIIZ();
            c1164020gHt.LJIIIIZZ();
            c1164020gHt.LJI();
            c1164020gHt.LJFF();
            c1164020gHt.LJII();
        }
        LIZ = c1164020gHt;
    }
}
