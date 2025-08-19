package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("mall_turbo_setting")
/* renamed from: X.0ND0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ND0 {
    public static final C0ND0 LIZ = new C0ND0();

    @Group(isDefault = true, value = "单位ms")
    public static final C594420NCz LIZIZ = new C594420NCz(null, null);

    public static C594420NCz LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C594420NCz c594420NCz = LIZIZ;
        C594420NCz c594420NCz2 = (C594420NCz) settingsManager.getValueSafely("mall_turbo_setting", C594420NCz.class, c594420NCz);
        if (c594420NCz2 != null) {
            return c594420NCz2;
        }
        return c594420NCz;
    }
}
