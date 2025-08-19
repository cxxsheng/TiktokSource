package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("format_url_config")
/* renamed from: X.1E0C, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E0C {
    public static final C1E0B LIZ;

    @JvmStatic
    public static final C1E0B LIZ() {
        C1E0B c1e0b = (C1E0B) SettingsManager.getInstance().getValueSafely("format_url_config", C1E0B.class, null);
        if (c1e0b == null) {
            return LIZ;
        }
        return c1e0b;
    }

    static {
        C1E0B c1e0b = new C1E0B();
        c1e0b.LJIILL();
        c1e0b.LJIIL();
        c1e0b.LJIIJ();
        c1e0b.LJIIJJI();
        c1e0b.LJIILLIIL();
        c1e0b.LJIJ();
        c1e0b.LJIILIIL();
        c1e0b.LJIILJJIL();
        c1e0b.LJIJI();
        c1e0b.LJIIZILJ();
        LIZ = c1e0b;
    }
}
