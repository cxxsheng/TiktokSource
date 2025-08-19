package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ec_shopping_blender_prefetch_settings")
/* renamed from: X.02GU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GU {

    @Group(isDefault = true)
    public static final C02GV LIZ;

    static {
        C02GV c02gv = (C02GV) SettingsManager.getInstance().getValueSafely("ec_shopping_blender_prefetch_settings", C02GV.class, LIZ);
        if (c02gv == null) {
            c02gv = new C02GV(false);
        }
        LIZ = c02gv;
    }
}
