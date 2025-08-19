package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_share_to_story_clip_default_duration_in_edit_page")
/* renamed from: X.0L8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542420L8z {
    public static long LIZ() {
        return SettingsManager.getInstance().getIntValue("enable_share_to_story_clip_default_duration_in_edit_page", 0);
    }
}
