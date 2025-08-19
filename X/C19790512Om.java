package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("luna_download_notification_config")
/* renamed from: X.12Om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19790512Om {
    public static final C19790612On LIZ;

    @Group(isDefault = true)
    public static final C19790612On LIZIZ;

    static {
        C19790612On c19790612On = new C19790612On();
        LIZ = c19790612On;
        LIZIZ = c19790612On;
    }

    public static C19790612On LIZ() {
        C19790612On c19790612On = (C19790612On) SettingsManager.getInstance().getValueSafely("luna_download_notification_config", C19790612On.class, LIZIZ);
        if (c19790612On == null) {
            return LIZ;
        }
        return c19790612On;
    }
}
