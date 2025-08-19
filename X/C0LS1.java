package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_ai_type_writer_config")
/* renamed from: X.0LS1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LS1 {
    public static final C0LS1 LIZ = new C0LS1();
    public static final C547350LRy LIZIZ;

    static {
        C547350LRy c547350LRy = new C547350LRy(400, true, 3, 2.0E-6d, 10, 66, 45, 20, 35);
        C547350LRy c547350LRy2 = (C547350LRy) SettingsManager.getInstance().getValueSafely("search_ai_type_writer_config", C547350LRy.class, c547350LRy);
        if (c547350LRy2 != null) {
            c547350LRy = c547350LRy2;
        }
        LIZIZ = c547350LRy;
    }
}
