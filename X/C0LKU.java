package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_vmoji_settings")
/* renamed from: X.0LKU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LKU {

    @Group
    public static final C1741430vJC LIZ = new C1741430vJC();

    public static C1741430vJC LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1741430vJC c1741430vJC = LIZ;
        C1741430vJC c1741430vJC2 = (C1741430vJC) settingsManager.getValueSafely("im_vmoji_settings", C1741430vJC.class, c1741430vJC);
        if (c1741430vJC2 != null) {
            return c1741430vJC2;
        }
        return c1741430vJC;
    }
}
