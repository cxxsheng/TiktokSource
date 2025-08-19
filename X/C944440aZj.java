package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_live_prestream_track_config")
/* renamed from: X.0aZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944440aZj {
    @JvmStatic
    public static final C944450aZk LIZ() {
        C944450aZk c944450aZk = (C944450aZk) SettingsManager.getInstance().getValueSafely("enable_live_prestream_track_config", C944450aZk.class, null);
        if (c944450aZk == null) {
            return new C944450aZk();
        }
        return c944450aZk;
    }
}
