package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt__CollectionsKt;

@NoCache
@SettingsKey("teen_dialog_monitor_config")
/* renamed from: X.1IWQ, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWQ {

    @Group
    public static final C1IWP LIZ = new C1IWP(true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"DmtStatusViewDialog", "DmtLoadingDialog", "DoubleBallLoadingDialog", "com.lynx.tasm.behavior.KeyboardMonitor", "com.minigame.miniapp.dialog.NoLeakDialog", "com.minigame.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[当前为非Wi-Fi环境，请注意流量消耗]", "[未成年人模式, 海量知识, 控制时长, 亲子守护, 分龄定制", "[为呵护未成年人健康成长，抖音推出未成年人模式。", "[目前处于未成年人模式, 该功能不能在未成年人模式使用, 退出]", "[亲子守护, 北京微播视界科技有限公司", "[正在开启]", "[加载中...]", "[防沉迷提醒, 当前处于未成年人模式中", "[网络错误"}), true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.bytedance.android.ec.opt.prerender.PrerenderDialog", "com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.BaseEnterGroupDialogFragment", "com.minigame.miniapp.game.live.AbsGLiveBottomDialog", "com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog", "InviteFriendResponseDialog", "com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog", "com.bytedance.android.ec.core.gallery2.GalleryViewer", "com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryViewerCompat", "com.bytedance.android.xr.widget.XrPermissionDialog"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[设置无声进入抖音, 打开抖音设置首页，可设置无声进入抖音, 拒绝, 去设置]", "[如何找到常用小程序", "[最近使用过的小程序", "[在这里可以找回小游戏", "[游戏动态公开可见", "[当前为非WiFi环境 我要免流量", "[热门游戏推荐", "[精品小游戏推荐", "[每周排行榜", "[广告", "[边玩游戏边直播", "[私信给朋友", "[消息, 开启用户信息权限,游戏体验更佳", "[暂无广告，发布公开视频也可得奖励]"}));

    public static C1IWP LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1IWP c1iwp = LIZ;
        C1IWP c1iwp2 = (C1IWP) settingsManager.getValueSafely("teen_dialog_monitor_config", C1IWP.class, c1iwp);
        if (c1iwp2 != null) {
            return c1iwp2;
        }
        return c1iwp;
    }
}
