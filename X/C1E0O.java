package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("format_live_common_config")
/* renamed from: X.1E0O, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E0O {
    public static final C1E0N LIZ;

    static {
        C1E0N c1e0n = new C1E0N();
        c1e0n.LJIIIIZZ();
        c1e0n.LJIIIZ();
        c1e0n.LJIIJ();
        c1e0n.LJIIJJI();
        c1e0n.LJII();
        c1e0n.LJIIL();
        LIZ = c1e0n;
    }

    @JvmStatic
    public static final C1E0N LIZ() {
        C1E0N c1e0n = (C1E0N) SettingsManager.getInstance().getValueSafely("format_live_common_config", C1E0N.class, null);
        if (c1e0n == null) {
            return LIZ;
        }
        return c1e0n;
    }
}
