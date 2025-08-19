package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("ec_mall_stay_duration")
/* renamed from: X.0NE2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NE2 {
    static {
        new C0NE2();
    }

    @JvmStatic
    public static final long LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        if (settingsManager == null) {
            return 30000L;
        }
        return settingsManager.getLongValue("ec_mall_stay_duration", 30000L);
    }
}
