package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("openplatform_card_config")
/* renamed from: X.0Vhh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809020Vhh {

    @Group
    public static final C809030Vhi LIZ = new C809030Vhi();

    public static C809030Vhi LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C809030Vhi c809030Vhi = LIZ;
        C809030Vhi c809030Vhi2 = (C809030Vhi) settingsManager.getValueSafely("openplatform_card_config", C809030Vhi.class, c809030Vhi);
        if (c809030Vhi2 != null) {
            return c809030Vhi2;
        }
        return c809030Vhi;
    }
}
