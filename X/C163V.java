package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("collect_pagination_info_setting")
/* renamed from: X.163V, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163V {
    public static final C163V LIZ = new C163V();
    public static final C163U LIZIZ;

    static {
        C163U c163u = new C163U(8, 8, 8, 4);
        C163U c163u2 = (C163U) SettingsManager.getInstance().getValueSafely("collect_pagination_info_setting", C163U.class, c163u);
        if (c163u2 != null) {
            c163u = c163u2;
        }
        LIZIZ = c163u;
    }
}
