package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.openplatform.settings.H5Share;
import com.ss.android.ugc.aweme.openplatform.settings.NewShareConfig;
import com.ss.android.ugc.aweme.openplatform.settings.ShareConfigBean;
import com.ss.android.ugc.aweme.openplatform.settings.ShareDailyConfig;
import com.ss.android.ugc.aweme.openplatform.settings.StickerConfig;
import com.ss.android.ugc.aweme.openplatform.settings.TitleConfig;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("openplatform_share_config")
/* renamed from: X.0LEE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LEE {

    @Group
    public static final ShareConfigBean LIZ = new ShareConfigBean(new String[]{"awqcjhzz0qmqvi7i"}, new NewShareConfig(1, new StickerConfig(1, 1, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("1231970", "945714", "949088", "949086", "949087", "949085", "943416", "934324", "934322", "934326", "945708", "945710", "945712"), 1, 20, 0), new TitleConfig(1, 1000, 1, 1), new ArrayList(), 0), new H5Share(10, 30, 1, 20, 300, 1, "返回活动页"), new ShareDailyConfig(1, 5, 1, 1, "settings", "查看详情", CollectionsKt__CollectionsKt.mutableListOf("microapp", "h5"), 0.4f, 0.9f, 1, 1, 0, 1, 1), 10, new C0LEH(1, "aweme://lynxview_popup/?channel=open_match_lynx&bundle=pages/talent_promotion/template.js&url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F1325%2Fgecko%2Fresource%2Fopen_match_lynx%2Fpages%2Ftalent_promotion%2Ftemplate.js&container_bg_color=ffffff&loading_bg_color=ffffff&mountSelfType=&title=%E5%85%A5%E9%A9%BB%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%8E%A8%E5%B9%BF%E8%AE%A1%E5%88%92", "投稿前请先完成入驻", 1), null, CollectionsKt__CollectionsKt.mutableListOf("aw7c4z4ej0o3efzd", "awalog7vmd2q8zym"), 1, 1, 1, new C0LCV(), CollectionsKt__CollectionsKt.mutableListOf("awli4y4n2of8jsz1", "awputikpi6ubuvj7"), new C0LDN(), new C0LEJ(), new C0LCW(), 1, new C544190LFu());

    public static C0LDN LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        C0LDN convertUriToRealPathConfig = shareConfigBean.getConvertUriToRealPathConfig();
        if (convertUriToRealPathConfig == null) {
            return new C0LDN();
        }
        return convertUriToRealPathConfig;
    }

    public static ShareConfigBean LIZJ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            return shareConfigBean2;
        }
        return shareConfigBean;
    }

    public static C0LCV LJIIIIZZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        C0LCV permissionConfig = shareConfigBean.getPermissionConfig();
        if (permissionConfig == null) {
            return new C0LCV();
        }
        return permissionConfig;
    }

    public static H5Share LIZLLL() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        H5Share h5Share = shareConfigBean.getH5Share();
        if (h5Share == null) {
            return new H5Share(10, 30, 1, 20, 300, 1, "返回活动页");
        }
        return h5Share;
    }

    public static C0LEH LJII() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        C0LEH openAnchorConfig = shareConfigBean.getOpenAnchorConfig();
        if (openAnchorConfig == null) {
            return new C0LEH(1, "aweme://lynxview_popup/?channel=open_match_lynx&bundle=pages/talent_promotion/template.js&url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F1325%2Fgecko%2Fresource%2Fopen_match_lynx%2Fpages%2Ftalent_promotion%2Ftemplate.js&container_bg_color=ffffff&loading_bg_color=ffffff&mountSelfType=&title=%E5%85%A5%E9%A9%BB%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%8E%A8%E5%B9%BF%E8%AE%A1%E5%88%92", "投稿前请先完成入驻", 1);
        }
        return openAnchorConfig;
    }

    public static ShareDailyConfig LJIIJ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        ShareDailyConfig shareDailyConfig = shareConfigBean.getShareDailyConfig();
        if (shareDailyConfig == null) {
            return new ShareDailyConfig(1, 5, 1, 1, "settings", "查看详情", CollectionsKt__CollectionsKt.mutableListOf("microapp", "h5"), 0.4f, 0.9f, 1, 1, 0, 1, 1);
        }
        return shareDailyConfig;
    }

    public static boolean LJIIJJI() {
        TitleConfig titleConfig;
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        NewShareConfig newShareConfig = shareConfigBean.getNewShareConfig();
        if (newShareConfig != null && newShareConfig.getOpen() == 1 && (titleConfig = shareConfigBean.getNewShareConfig().getTitleConfig()) != null && titleConfig.getOpen() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        StickerConfig stickerConfig;
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        NewShareConfig newShareConfig = shareConfigBean.getNewShareConfig();
        if (newShareConfig == null || newShareConfig.getOpen() != 1 || (stickerConfig = shareConfigBean.getNewShareConfig().getStickerConfig()) == null || stickerConfig.getOpen() != 1 || shareConfigBean.getNewShareConfig().getStickerConfig().getCustomOpen() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        StickerConfig stickerConfig;
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        NewShareConfig newShareConfig = shareConfigBean.getNewShareConfig();
        if (newShareConfig == null || newShareConfig.getOpen() != 1 || (stickerConfig = shareConfigBean.getNewShareConfig().getStickerConfig()) == null || stickerConfig.getOpen() != 1 || shareConfigBean.getNewShareConfig().getStickerConfig().getHashTagOpen() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        StickerConfig stickerConfig;
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        NewShareConfig newShareConfig = shareConfigBean.getNewShareConfig();
        if (newShareConfig == null || newShareConfig.getOpen() != 1 || (stickerConfig = shareConfigBean.getNewShareConfig().getStickerConfig()) == null || stickerConfig.getOpen() != 1 || shareConfigBean.getNewShareConfig().getStickerConfig().getMentionOpen() != 1) {
            return false;
        }
        return true;
    }

    public static NewShareConfig LJI() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        NewShareConfig newShareConfig = shareConfigBean.getNewShareConfig();
        if (newShareConfig == null) {
            return new NewShareConfig(1, new StickerConfig(1, 1, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("1231970", "945714", "949088", "949086", "949087", "949085", "943416", "934324", "934322", "934326", "945708", "945710", "945712"), 1, 20, 0), new TitleConfig(1, 1000, 1, 1), new ArrayList(), 0);
        }
        return newShareConfig;
    }

    public static boolean LJIIIZ() {
        StickerConfig stickerConfig;
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        NewShareConfig newShareConfig = shareConfigBean.getNewShareConfig();
        if (newShareConfig == null || newShareConfig.getOpen() != 1 || (stickerConfig = shareConfigBean.getNewShareConfig().getStickerConfig()) == null || stickerConfig.getOpen() != 1 || shareConfigBean.getNewShareConfig().getStickerConfig().getPoiOpen() != 1) {
            return false;
        }
        return true;
    }
}
