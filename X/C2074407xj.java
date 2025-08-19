package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_update_widget_settings")
/* renamed from: X.07xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2074407xj {
    public static final int LIZ;
    public static final int LIZIZ;

    static {
        C2074307xi c2074307xi = new C2074307xi(3, 2, 2, 10, 10);
        C2074307xi c2074307xi2 = (C2074307xi) SettingsManager.getInstance().getValueSafely("follow_update_widget_settings", C2074307xi.class, c2074307xi);
        if (c2074307xi2 != null) {
            c2074307xi = c2074307xi2;
        }
        LIZ = c2074307xi.LIZ();
        LIZIZ = c2074307xi.LIZIZ();
    }
}
