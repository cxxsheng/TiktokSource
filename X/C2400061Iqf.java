package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Iqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400061Iqf {

    @SerializedName("anchor_cp_intro_background")
    public final String LIZ;

    @SerializedName("anchor_cp_explain_backgroud")
    public final String LIZIZ;

    @SerializedName("anchor_cp_center_url")
    public final String LIZJ;

    @SerializedName("anchor_cp_mine_url")
    public final String LIZLLL;

    @SerializedName("anchor_cp_mine_url_v2")
    public final String LJ;

    @SerializedName("anchor_cp_manager_url")
    public final String LJFF;

    @SerializedName("anchor_cp_promote_half_page")
    public final String LJI;

    @SerializedName("anchor_cp_promote_prorocol_text")
    public final String LJII;

    @SerializedName("anchor_cp_promote_service_url")
    public final String LJIIIIZZ;

    @SerializedName("anchor_cp_promote_protocol_scheme")
    public final String LJIIIZ;

    @SerializedName("anchor_cp_coupon_entrance_url")
    public final String LJIIJ;

    @SerializedName("anchor_cp_props_promote_protocol")
    public final String LJIIJJI;

    @SerializedName("anchor_cp_props_list")
    public final String LJIIL;

    public C2400061Iqf() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2400061Iqf)) {
            return false;
        }
        C2400061Iqf c2400061Iqf = (C2400061Iqf) obj;
        return Intrinsics.areEqual(this.LIZ, c2400061Iqf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2400061Iqf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2400061Iqf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2400061Iqf.LIZLLL) && Intrinsics.areEqual(this.LJ, c2400061Iqf.LJ) && Intrinsics.areEqual(this.LJFF, c2400061Iqf.LJFF) && Intrinsics.areEqual(this.LJI, c2400061Iqf.LJI) && Intrinsics.areEqual(this.LJII, c2400061Iqf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2400061Iqf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2400061Iqf.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2400061Iqf.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2400061Iqf.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2400061Iqf.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIIL;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        return O.C("GamePromoteResConfig(anchorIntroBackground=", this.LIZ, ", anchorExplainBackground=", this.LIZIZ, ", promoteCenterUrl=", this.LIZJ, ", currentPromoteUrl=", this.LIZLLL, ", currentPromoteUrlV2=", this.LJ, ", promoteManagerUrl=", this.LJFF, ", anchorPromoteHalfPage=", this.LJI, ", protocolTxt=", this.LJII, ", contractServiceUrl=", this.LJIIIIZZ, ", protocolScheme=", this.LJIIIZ, ", couponEntranceUrl=", this.LJIIJ, ", anchorPropProtocol=", this.LJIIJJI, ", anchorPropList=", this.LJIIL, ')');
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C2400061Iqf(String str, String str2, String str3, String str4, String str5, String str6, String anchorPromoteHalfPage, String str7, String str8, String str9, String str10, String str11, String str12) {
        Intrinsics.checkNotNullParameter(anchorPromoteHalfPage, "anchorPromoteHalfPage");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = anchorPromoteHalfPage;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
        this.LJIIJ = str10;
        this.LJIIJJI = str11;
        this.LJIIL = str12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2400061Iqf(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            String str14 = C19704211wL.LIZ;
            sb.append(C19704211wL.LIZIZ);
            sb.append("/obj/live-android/ttlive_game_union_intro_dialog.png");
            str = StringBuilderCache.release(sb);
        }
        if ((i & 2) != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            String str15 = C19704211wL.LIZ;
            sb2.append(C19704211wL.LIZIZ);
            sb2.append("/obj/live-android/anchor_cp_explain_backgroud.png");
            str2 = StringBuilderCache.release(sb2);
        }
        this(str, str2, (i & 4) != 0 ? "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/promotion_center/index.html" : str3, (i & 8) != 0 ? "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/introduction_list/index.html" : str4, (i & 16) != 0 ? "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/h5/introduction_list_douyin/template/pages/index.html" : str5, (i & 32) != 0 ? "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/promotion_manage/index.html" : str6, (i & 64) != 0 ? "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/links_mounted_douyin/template/pages/game_promote.html" : str7, (i & 128) != 0 ? "尊敬的用户，你正在开通游戏推广，ARP协议是“Address Resolution Protocol”（地址解析协议）的缩写。在局域网中，网络中实际传输的是“帧”，帧里面是有目标主机的MAC地址的。在以太网中，一个主机要和另一个主机进行直接通信，必须要知道目标主机的MAC地址。但这个目标MAC地址是如何获得的呢？它就是通过地址解析协议获得的。所谓“地址解析”就是主机在发送帧前将目标IP地址转换成目标MAC地址的过程。ARP协议的基本功能就是通过目标设备的IP地址，查询目标设备的MAC地址，以保证通信的顺利进行。" : str8, (i & 256) != 0 ? "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/protocol_page/index.html" : str9, (i & 512) != 0 ? "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/anchor_certify_popup/index.html" : str10, (i & 1024) != 0 ? "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/coupon_list/index.html" : str11, (i & 2048) != 0 ? "https://tosv.byted.org/obj/gecko-internal/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/props_promote_certify_popup/index.html" : str12, (i & 4096) != 0 ? "https://tosv.byted.org/obj/gecko-internal/webcast/mono/h5/douyin_h5_vertical/template/pages/game_operation/props_list_popup/index.html" : str13);
    }
}
