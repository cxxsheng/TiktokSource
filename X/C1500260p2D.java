package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("global_life_service_gecko_cost_management")
/* renamed from: X.0p2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500260p2D {
    public static final C1500270p2E LIZ;

    static {
        C1500270p2E c1500270p2E = new C1500270p2E(null);
        C1500270p2E c1500270p2E2 = (C1500270p2E) SettingsManager.getInstance().getValueSafely("global_life_service_gecko_cost_management", C1500270p2E.class, c1500270p2E);
        if (c1500270p2E2 != null) {
            c1500270p2E = c1500270p2E2;
        }
        LIZ = c1500270p2E;
    }
}
