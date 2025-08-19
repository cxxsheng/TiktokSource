package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("mall_main_config")
/* renamed from: X.0N5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592460N5l {
    public static final C592460N5l LIZ = new C592460N5l();
    public static final C592320N4x LIZIZ = (C592320N4x) SettingsManager.getInstance().getValueSafely("mall_main_config", C592320N4x.class, null);

    public static C592320N4x LIZ() {
        C592320N4x c592320N4x = LIZIZ;
        if (c592320N4x == null) {
            return new C592320N4x(10485760, 86400L, 6.5f, 1, 160.0d, 0.42f, true, true, null, null, null, null, 200L, null, Boolean.TRUE, Boolean.TRUE, 0, true, 0, 150, false, Boolean.FALSE, null, false, false, null, null, null, null);
        }
        return c592320N4x;
    }
}
