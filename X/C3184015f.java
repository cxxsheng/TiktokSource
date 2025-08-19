package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_default_open_hd_video_switch_v2")
/* renamed from: X.015f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3184015f {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("enable_default_open_hd_video_switch_v2", false);
    }
}
