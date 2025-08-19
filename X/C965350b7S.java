package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;

@SettingsKey("uninstall_prevent_settings_v2")
/* renamed from: X.0b7S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965350b7S {
    public static final C965350b7S LIZ = new C965350b7S();
    public static final C965340b7R LIZIZ;

    static {
        C965340b7R c965340b7R = new C965340b7R(0, 0, 0, 0, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), 4611686018427387903L, 4611686018427387903L, 4611686018427387903L, -1);
        C965340b7R c965340b7R2 = (C965340b7R) SettingsManager.getInstance().getValueSafely("uninstall_prevent_settings_v2", C965340b7R.class, c965340b7R);
        if (c965340b7R2 != null) {
            c965340b7R = c965340b7R2;
        }
        LIZIZ = c965340b7R;
    }
}
