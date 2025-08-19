package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.settings.FeedFlashMobSettings$FlashMobFeedButtonStyleConfigModel;

@ABKey("flash_mob_feed_bottom_button_style")
/* renamed from: X.0kpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338840kpr {

    @Group("默认,对照组样式")
    public static final FeedFlashMobSettings$FlashMobFeedButtonStyleConfigModel LIZ = new FeedFlashMobSettings$FlashMobFeedButtonStyleConfigModel();

    public static FeedFlashMobSettings$FlashMobFeedButtonStyleConfigModel LIZ() {
        ABManager aBManager = ABManager.getInstance();
        FeedFlashMobSettings$FlashMobFeedButtonStyleConfigModel feedFlashMobSettings$FlashMobFeedButtonStyleConfigModel = LIZ;
        FeedFlashMobSettings$FlashMobFeedButtonStyleConfigModel feedFlashMobSettings$FlashMobFeedButtonStyleConfigModel2 = (FeedFlashMobSettings$FlashMobFeedButtonStyleConfigModel) aBManager.getValueSafely(true, "flash_mob_feed_bottom_button_style", 31744, FeedFlashMobSettings$FlashMobFeedButtonStyleConfigModel.class, feedFlashMobSettings$FlashMobFeedButtonStyleConfigModel);
        if (feedFlashMobSettings$FlashMobFeedButtonStyleConfigModel2 != null) {
            return feedFlashMobSettings$FlashMobFeedButtonStyleConfigModel2;
        }
        return feedFlashMobSettings$FlashMobFeedButtonStyleConfigModel;
    }
}
