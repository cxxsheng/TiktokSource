package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_xiaomi_keyboard_height_config")
/* renamed from: X.0hfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216900hfB {
    public static final C1216890hfA LIZ;

    static {
        C1216890hfA c1216890hfA = new C1216890hfA();
        c1216890hfA.LIZLLL();
        c1216890hfA.LJ();
        c1216890hfA.LJFF();
        C1216890hfA c1216890hfA2 = (C1216890hfA) SettingsManager.getInstance().getValueSafely("im_xiaomi_keyboard_height_config", C1216890hfA.class, c1216890hfA);
        if (c1216890hfA2 != null) {
            c1216890hfA = c1216890hfA2;
        }
        LIZ = c1216890hfA;
    }
}
