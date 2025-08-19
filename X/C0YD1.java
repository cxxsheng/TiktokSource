package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("ecom_search_btm_update_switch")
/* renamed from: X.0YD1, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YD1 {
    @JvmStatic
    public static final boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("ecom_search_btm_update_switch", 1) == 1) {
            return true;
        }
        return false;
    }
}
