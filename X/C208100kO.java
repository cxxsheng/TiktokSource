package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("ecom_search_client_intelligence_load_more_opt")
/* renamed from: X.00kO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C208100kO {
    @JvmStatic
    public static final boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("ecom_search_client_intelligence_load_more_opt", 1) == 1) {
            return true;
        }
        return false;
    }
}
