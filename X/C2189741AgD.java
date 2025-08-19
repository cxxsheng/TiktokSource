package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("music_dsp_banner_config")
/* renamed from: X.1AgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189741AgD {
    public static final C2189751AgE LIZ = new C2189751AgE();

    public static C2189751AgE LIZ() {
        C2189751AgE c2189751AgE = (C2189751AgE) SettingsManager.getInstance().getValueSafely("music_dsp_banner_config", C2189751AgE.class, null);
        if (c2189751AgE == null) {
            return LIZ;
        }
        return c2189751AgE;
    }
}
