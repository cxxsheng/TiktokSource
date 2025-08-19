package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Iqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400071Iqg {

    @SerializedName("anchor_cp_intro_background")
    public final String LIZ;

    @SerializedName("anchor_cp_explain_backgroud")
    public final String LIZIZ;

    @SerializedName("anchor_cp_center_url")
    public final String LIZJ;

    @SerializedName("anchor_cp_mine_url")
    public final String LIZLLL;

    @SerializedName("anchor_cp_manager_url")
    public final String LJ;

    @SerializedName("anchor_cp_promote_half_page")
    public final String LJFF;

    @SerializedName("anchor_cp_promote_prorocol_text")
    public final String LJI;

    @SerializedName("anchor_cp_promote_service_url")
    public final String LJII;

    @SerializedName("anchor_cp_promote_protocol_scheme")
    public final String LJIIIIZZ;

    @SerializedName("anchor_cp_coupon_entrance_url")
    public final String LJIIIZ;

    @SerializedName("anchor_cp_props_promote_protocol")
    public final String LJIIJ;

    @SerializedName("anchor_cp_props_list")
    public final String LJIIJJI;

    @SerializedName("anchor_game_promoter_center")
    public final String LJIIL;

    @SerializedName("anchor_game_promote_page")
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2400071Iqg)) {
            return false;
        }
        C2400071Iqg c2400071Iqg = (C2400071Iqg) obj;
        return Intrinsics.areEqual(this.LIZ, c2400071Iqg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2400071Iqg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2400071Iqg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2400071Iqg.LIZLLL) && Intrinsics.areEqual(this.LJ, c2400071Iqg.LJ) && Intrinsics.areEqual(this.LJFF, c2400071Iqg.LJFF) && Intrinsics.areEqual(this.LJI, c2400071Iqg.LJI) && Intrinsics.areEqual(this.LJII, c2400071Iqg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2400071Iqg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2400071Iqg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2400071Iqg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2400071Iqg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2400071Iqg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2400071Iqg.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31;
        String str = this.LJIIL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIILIIL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return O.C("GamePromoteResConfig(anchorIntroBackground=", this.LIZ, ", anchorExplainBackground=", this.LIZIZ, ", promoteCenterUrl=", this.LIZJ, ", currentPromoteUrl=", this.LIZLLL, ", promoteManagerUrl=", this.LJ, ", anchorPromoteHalfPage=", this.LJFF, ", protocolTxt=", this.LJI, ", contractServiceUrl=", this.LJII, ", protocolScheme=", this.LJIIIIZZ, ", couponEntranceUrl=", this.LJIIIZ, ", anchorPropProtocol=", this.LJIIJ, ", anchorPropList=", this.LJIIJJI, ", anchorGamePromoterCenter=", this.LJIIL, ", anchorGamePromotePage=", this.LJIILIIL, ')');
    }

    public final String LIZ() {
        return this.LJIILIIL;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2400071Iqg() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_game_union_intro_dialog.png");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/anchor_cp_explain_backgroud.png");
        this(strRelease, StringBuilderCache.release(sb2), "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/promotion_center/index.html", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/introduction_list/index.html", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/promotion_manage/index.html", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/h5/links_mounted_douyin/template/pages/game_promote.html", "尊敬的用户，你正在开通游戏推广，ARP协议是“Address Resolution Protocol”（地址解析协议）的缩写。在局域网中，网络中实际传输的是“帧”，帧里面是有目标主机的MAC地址的。在以太网中，一个主机要和另一个主机进行直接通信，必须要知道目标主机的MAC地址。但这个目标MAC地址是如何获得的呢？它就是通过地址解析协议获得的。所谓“地址解析”就是主机在发送帧前将目标IP地址转换成目标MAC地址的过程。ARP协议的基本功能就是通过目标设备的IP地址，查询目标设备的MAC地址，以保证通信的顺利进行。", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/protocol_page/index.html", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/anchor_certify_popup/index.html", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/coupon_list/index.html", "https://tosv.byted.org/obj/gecko-internal/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/props_promote_certify_popup/index.html", "https://tosv.byted.org/obj/gecko-internal/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/props_list_popup/index.html", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/vertical_game_operation_h5_douyin/template/pages/expert_center.html", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/h5/game_mount_douyin/pages/game_promote/index.html?_pia_=1");
    }

    public C2400071Iqg(String anchorIntroBackground, String anchorExplainBackground, String promoteCenterUrl, String currentPromoteUrl, String promoteManagerUrl, String anchorPromoteHalfPage, String protocolTxt, String contractServiceUrl, String protocolScheme, String couponEntranceUrl, String anchorPropProtocol, String anchorPropList, String str, String str2) {
        Intrinsics.checkNotNullParameter(anchorIntroBackground, "anchorIntroBackground");
        Intrinsics.checkNotNullParameter(anchorExplainBackground, "anchorExplainBackground");
        Intrinsics.checkNotNullParameter(promoteCenterUrl, "promoteCenterUrl");
        Intrinsics.checkNotNullParameter(currentPromoteUrl, "currentPromoteUrl");
        Intrinsics.checkNotNullParameter(promoteManagerUrl, "promoteManagerUrl");
        Intrinsics.checkNotNullParameter(anchorPromoteHalfPage, "anchorPromoteHalfPage");
        Intrinsics.checkNotNullParameter(protocolTxt, "protocolTxt");
        Intrinsics.checkNotNullParameter(contractServiceUrl, "contractServiceUrl");
        Intrinsics.checkNotNullParameter(protocolScheme, "protocolScheme");
        Intrinsics.checkNotNullParameter(couponEntranceUrl, "couponEntranceUrl");
        Intrinsics.checkNotNullParameter(anchorPropProtocol, "anchorPropProtocol");
        Intrinsics.checkNotNullParameter(anchorPropList, "anchorPropList");
        this.LIZ = anchorIntroBackground;
        this.LIZIZ = anchorExplainBackground;
        this.LIZJ = promoteCenterUrl;
        this.LIZLLL = currentPromoteUrl;
        this.LJ = promoteManagerUrl;
        this.LJFF = anchorPromoteHalfPage;
        this.LJI = protocolTxt;
        this.LJII = contractServiceUrl;
        this.LJIIIIZZ = protocolScheme;
        this.LJIIIZ = couponEntranceUrl;
        this.LJIIJ = anchorPropProtocol;
        this.LJIIJJI = anchorPropList;
        this.LJIIL = str;
        this.LJIILIIL = str2;
    }
}
