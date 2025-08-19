package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feedliveshare.setting.FeedShareDefaultPlaceHolderConfig;
import com.ss.android.ugc.aweme.feedliveshare.setting.FeedShareDefaultPlaceHolderSettings;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0b7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965520b7j {
    @JvmStatic
    public final synchronized FeedShareDefaultPlaceHolderSettings LIZ() {
        FeedShareDefaultPlaceHolderSettings feedShareDefaultPlaceHolderSettings;
        try {
            feedShareDefaultPlaceHolderSettings = (FeedShareDefaultPlaceHolderSettings) SettingsManager.getInstance().getValueSafely("rtv_play_remote_type_config", FeedShareDefaultPlaceHolderSettings.class, FeedShareDefaultPlaceHolderConfig.VALUE);
            if (feedShareDefaultPlaceHolderSettings == null) {
                feedShareDefaultPlaceHolderSettings = FeedShareDefaultPlaceHolderSettings.DEFAULT;
            }
        } finally {
            return feedShareDefaultPlaceHolderSettings;
        }
        return feedShareDefaultPlaceHolderSettings;
    }
}
