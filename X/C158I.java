package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_red_point_manager_settings")
/* renamed from: X.158I, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C158I {
    public static final C158J LIZ;

    static {
        C158J c158j = new C158J(30, 300);
        C158J c158j2 = (C158J) SettingsManager.getInstance().getValueSafely("follow_red_point_manager_settings", C158J.class, c158j);
        if (c158j2 != null) {
            c158j = c158j2;
        }
        LIZ = c158j;
    }
}
