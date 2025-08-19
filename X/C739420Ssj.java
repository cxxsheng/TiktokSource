package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.flashmob.FeedInteractStickerScaleLimitConfig;

@SettingsKey("studio_feed_interact_sticker_scale_limit")
/* renamed from: X.0Ssj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739420Ssj {

    @Group("默认")
    public static final FeedInteractStickerScaleLimitConfig LIZ = new FeedInteractStickerScaleLimitConfig();

    public static FeedInteractStickerScaleLimitConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FeedInteractStickerScaleLimitConfig feedInteractStickerScaleLimitConfig = LIZ;
        FeedInteractStickerScaleLimitConfig feedInteractStickerScaleLimitConfig2 = (FeedInteractStickerScaleLimitConfig) settingsManager.getValueSafely("studio_feed_interact_sticker_scale_limit", FeedInteractStickerScaleLimitConfig.class, feedInteractStickerScaleLimitConfig);
        if (feedInteractStickerScaleLimitConfig2 != null) {
            return feedInteractStickerScaleLimitConfig2;
        }
        return feedInteractStickerScaleLimitConfig;
    }
}
