package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_synthetic_fps_set")
/* renamed from: X.0TRK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRK {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("enable_synthetic_fps_set", true);
    }
}
