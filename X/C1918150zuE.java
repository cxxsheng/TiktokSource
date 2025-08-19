package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("life_gd_preset_lynx_height_delivery_settings")
/* renamed from: X.0zuE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918150zuE {
    public static final C1918150zuE LIZ = new C1918150zuE();
    public static final C1918120zuB LIZIZ;

    static {
        C1918120zuB c1918120zuB = new C1918120zuB(1, null, null);
        C1918120zuB c1918120zuB2 = (C1918120zuB) SettingsManager.getInstance().getValueSafely("life_gd_preset_lynx_height_delivery_settings", C1918120zuB.class, c1918120zuB);
        if (c1918120zuB2 != null) {
            c1918120zuB = c1918120zuB2;
        }
        LIZIZ = c1918120zuB;
    }
}
