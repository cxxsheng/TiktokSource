package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("desktop_app_icon_config_for_imc")
/* renamed from: X.0eVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095780eVp {

    @Group(isDefault = true)
    public static final C1113440eyJ[] LIZ = new C1113440eyJ[0];

    public static C1113440eyJ[] LIZ() {
        C1113440eyJ[] c1113440eyJArr;
        C1113440eyJ[] c1113440eyJArr2 = LIZ;
        try {
            c1113440eyJArr = (C1113440eyJ[]) SettingsManager.getInstance().getValueSafely("desktop_app_icon_config_for_imc", C1113440eyJ[].class, c1113440eyJArr2);
        } catch (Throwable unused) {
        }
        if (c1113440eyJArr != null) {
            return c1113440eyJArr;
        }
        return c1113440eyJArr2;
    }
}
