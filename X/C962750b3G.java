package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_ai_monitor_stuck_config")
/* renamed from: X.0b3G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962750b3G {
    public static final C962750b3G LIZ = new C962750b3G();
    public static final C961220b0n LIZIZ;

    static {
        C961220b0n c961220b0n = new C961220b0n(600L, 600L, 600L);
        C961220b0n c961220b0n2 = (C961220b0n) SettingsManager.getInstance().getValueSafely("search_ai_monitor_stuck_config", C961220b0n.class, c961220b0n);
        if (c961220b0n2 != null) {
            c961220b0n = c961220b0n2;
        }
        LIZIZ = c961220b0n;
    }
}
