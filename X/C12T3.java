package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("hamlet_res_cache")
/* renamed from: X.12T3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12T3 {

    @Group(isDefault = true, value = "默认")
    public static final C12T1 LIZ = new C12T1();

    public static C12T1 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C12T1 c12t1 = LIZ;
        C12T1 c12t12 = (C12T1) settingsManager.getValueSafely("hamlet_res_cache", C12T1.class, c12t1);
        if (c12t12 != null) {
            return c12t12;
        }
        return c12t1;
    }
}
