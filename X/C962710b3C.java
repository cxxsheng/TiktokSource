package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("sec_user_token_chase")
/* renamed from: X.0b3C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962710b3C {

    @Group
    public static final C960140az3 LIZ = new C960140az3(10, false);

    public static C960140az3 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C960140az3 c960140az3 = LIZ;
        C960140az3 c960140az32 = (C960140az3) settingsManager.getValueSafely("sec_user_token_chase", C960140az3.class, c960140az3);
        if (c960140az32 != null) {
            return c960140az32;
        }
        return c960140az3;
    }
}
