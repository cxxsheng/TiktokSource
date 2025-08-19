package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("iron_man_landing_v2_display_optimize_android_ab")
/* renamed from: X.014a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3153014a {
    static {
        new C3153014a();
    }

    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("iron_man_landing_v2_display_optimize_android_ab", false);
    }
}
