package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IWP, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWP {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("dialog_name_white_list")
    public final List<String> LIZIZ;

    @SerializedName("dialog_content_white_list")
    public final List<String> LIZJ;

    @SerializedName("open_black_intercept")
    public final boolean LIZLLL;

    @SerializedName("dialog_name_black_list")
    public final List<String> LJ;

    @SerializedName("dialog_content_black_list")
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IWP)) {
            return false;
        }
        C1IWP c1iwp = (C1IWP) obj;
        return this.LIZ == c1iwp.LIZ && Intrinsics.areEqual(this.LIZIZ, c1iwp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1iwp.LIZJ) && this.LIZLLL == c1iwp.LIZLLL && Intrinsics.areEqual(this.LJ, c1iwp.LJ) && Intrinsics.areEqual(this.LJFF, c1iwp.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<String> list3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJFF;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogMonitorConfig(isEnable=");
        sb.append(this.LIZ);
        sb.append(", dialogNameWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(", dialogContentWhiteList=");
        sb.append(this.LIZJ);
        sb.append(", openBlackIntercept=");
        sb.append(this.LIZLLL);
        sb.append(", dialogNameBlackList=");
        sb.append(this.LJ);
        sb.append(", dialogContentBlackList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJFF;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public C1IWP() {
        this(true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"DmtStatusViewDialog", "DmtLoadingDialog", "DoubleBallLoadingDialog", "com.lynx.tasm.behavior.KeyboardMonitor", "com.minigame.miniapp.dialog.NoLeakDialog", "com.minigame.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[当前为非Wi-Fi环境，请注意流量消耗]", "[未成年人模式, 海量知识, 控制时长, 亲子守护, 分龄定制", "[为呵护未成年人健康成长，抖音推出未成年人模式。", "[目前处于未成年人模式, 该功能不能在未成年人模式使用, 退出]", "[亲子守护, 北京微播视界科技有限公司", "[正在开启]", "[加载中...]", "[防沉迷提醒, 当前处于未成年人模式中", "[网络错误"}), true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.bytedance.android.ec.opt.prerender.PrerenderDialog", "com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.BaseEnterGroupDialogFragment", "com.minigame.miniapp.game.live.AbsGLiveBottomDialog", "com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog", "InviteFriendResponseDialog", "com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog", "com.bytedance.android.ec.core.gallery2.GalleryViewer", "com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryViewerCompat", "com.bytedance.android.xr.widget.XrPermissionDialog"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[设置无声进入抖音, 打开抖音设置首页，可设置无声进入抖音, 拒绝, 去设置]", "[如何找到常用小程序", "[最近使用过的小程序", "[在这里可以找回小游戏", "[游戏动态公开可见", "[当前为非WiFi环境 我要免流量", "[热门游戏推荐", "[精品小游戏推荐", "[每周排行榜", "[广告", "[边玩游戏边直播", "[私信给朋友", "[消息, 开启用户信息权限,游戏体验更佳", "[暂无广告，发布公开视频也可得奖励]"}));
    }

    public C1IWP(boolean z, List<String> list, List<String> list2, boolean z2, List<String> list3, List<String> list4) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = z2;
        this.LJ = list3;
        this.LJFF = list4;
    }
}
