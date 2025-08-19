package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("aweme_stats_request_id_all_scene_downgrade")
/* renamed from: X.015T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015T {
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("aweme_stats_request_id_all_scene_downgrade", false);
    }
}
