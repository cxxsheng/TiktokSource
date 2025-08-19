package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ec_saas_search_result_id_setting")
/* renamed from: X.01BD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BD {
    public static boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("ec_saas_search_result_id_setting", 1) == 1) {
            return true;
        }
        return false;
    }
}
