package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.wavepublish.PublishProgressConfig;

@SettingsKey("publish_progress_config")
/* renamed from: X.0TZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753060TZd {
    public static PublishProgressConfig LIZ() {
        PublishProgressConfig publishProgressConfig = (PublishProgressConfig) SettingsManager.getInstance().getValueSafely("publish_progress_config", PublishProgressConfig.class, null);
        if (publishProgressConfig == null) {
            return new PublishProgressConfig(59, 1, 61, 36, 1, 1, 1, 1);
        }
        return publishProgressConfig;
    }
}
