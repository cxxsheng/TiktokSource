package com.bytedance.android.ec.core.vmsdk;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VmSdkResourceConfig {

    @SerializedName("ecom_vmsdk_verify_base")
    public final String LIZ;

    @SerializedName("ecom_vmsdk_verify_live_check")
    public final String LIZIZ;

    @SerializedName("ecom_vmsdk_verify_ec_room_enter_check")
    public final String LIZJ;

    @SerializedName("ecom_vmsdk_verify_goods_detail_check")
    public final String LIZLLL;

    @SerializedName("ecom_short_video")
    public final String LJ;

    @SerializedName("ecom_enter_mall")
    public final String LJFF;

    @SerializedName("ecom_shop_page")
    public final String LJI;

    @SerializedName("ecom_window_page")
    public final String LJII;

    @SerializedName("ecom_vmsdk_verify_live_api_request_check")
    public final String LJIIIIZZ;

    @SerializedName("ecom_vmsdk_verify_live_room_controller")
    public final String LJIIIZ;

    @SerializedName("ecom_vmsdk_live_splicing_params")
    public final String LJIIJ;

    @SerializedName("ecom_vmsdk_verify_buynow_check")
    public final String LJIIJJI;

    @SerializedName("ecom_native_mall_video")
    public final String LJIIL;

    @SerializedName("ecom_native_cart_page")
    public final String LJIILIIL;

    @SerializedName("ecom_native_mall_live")
    public final String LJIILJJIL;

    @SerializedName("ecom_native_mall_channel")
    public final String LJIILL;

    @SerializedName("ecom_native_mall_oneoff")
    public final String LJIILLIIL;

    @SerializedName("ecom_native_mall_product")
    public final String LJIIZILJ;

    @SerializedName("ecom_native_mall_search")
    public final String LJIJ;

    @SerializedName("ecom_native_mall_tool")
    public final String LJIJI;

    @SerializedName("ecom_vmsdk_verify_live_api_monitor_check")
    public final String LJIJJ;

    @SerializedName("ecom_immersive_goods_feed")
    public final String LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VmSdkResourceConfig)) {
            return false;
        }
        VmSdkResourceConfig vmSdkResourceConfig = (VmSdkResourceConfig) obj;
        return Intrinsics.areEqual(this.LIZ, vmSdkResourceConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, vmSdkResourceConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, vmSdkResourceConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, vmSdkResourceConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, vmSdkResourceConfig.LJ) && Intrinsics.areEqual(this.LJFF, vmSdkResourceConfig.LJFF) && Intrinsics.areEqual(this.LJI, vmSdkResourceConfig.LJI) && Intrinsics.areEqual(this.LJII, vmSdkResourceConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, vmSdkResourceConfig.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, vmSdkResourceConfig.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, vmSdkResourceConfig.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, vmSdkResourceConfig.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, vmSdkResourceConfig.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, vmSdkResourceConfig.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, vmSdkResourceConfig.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, vmSdkResourceConfig.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, vmSdkResourceConfig.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, vmSdkResourceConfig.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, vmSdkResourceConfig.LJIJ) && Intrinsics.areEqual(this.LJIJI, vmSdkResourceConfig.LJIJI) && Intrinsics.areEqual(this.LJIJJ, vmSdkResourceConfig.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, vmSdkResourceConfig.LJIJJLI);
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.LJIJJ;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.LJIJJLI;
        return iHashCode21 + (str22 != null ? str22.hashCode() : 0);
    }

    public final String toString() {
        return O.C("VmSdkResourceConfig(ecomVmsdkVerifyBase=", this.LIZ, ", ecomVmsdkVerifyLiveCheck=", this.LIZIZ, ", ecomVmsdkVerifyECRoomEnterCheck=", this.LIZJ, ", ecomVmsdkVerifyGoodsDetailCheck=", this.LIZLLL, ", ecomVmsdkVerifyVideo=", this.LJ, ", ecomEnterMall=", this.LJFF, ", ecomShopPage=", this.LJI, ", ecomWindowPage=", this.LJII, ", ecomVmsdkVerifyLiveApiRequestCheck=", this.LJIIIIZZ, ", ecomVmsdkVerifyLiveRoomController=", this.LJIIIZ, ", comVmsdkLiveSplicingParams=", this.LJIIJ, ", ecomVmsdkBuyNowCheck=", this.LJIIJJI, ", ecomVmsdkNativeMallVideo=", this.LJIIL, ", ecomVmsdkNativeCartPage=", this.LJIILIIL, ", ecomVmsdkNativeMallLive=", this.LJIILJJIL, ", ecomVmsdkNativeMallChannel=", this.LJIILL, ", ecomVmsdkNativeMallOneoff=", this.LJIILLIIL, ", ecomVmsdkNativeMallProduct=", this.LJIIZILJ, ", ecomVmsdknativeMallSearch=", this.LJIJ, ", ecomVmsdkNativeMallTool=", this.LJIJI, ", ecomVmsdkVerifyLiveApiMonitorCheck=", this.LJIJJ, ", ecom_immersive_goods_feed=", this.LJIJJLI, ')');
    }

    public final String LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJIILIIL;
    }

    public final String LIZJ() {
        return this.LJIILL;
    }

    public final String LIZLLL() {
        return this.LJIILJJIL;
    }

    public final String LJ() {
        return this.LJIILLIIL;
    }

    public final String LJFF() {
        return this.LJIIZILJ;
    }

    public final String LJI() {
        return this.LJIJI;
    }

    public final String LJII() {
        return this.LJIIL;
    }

    public final String LJIIIIZZ() {
        return this.LIZ;
    }

    public final String LJIIIZ() {
        return this.LJIJJ;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public final String LJIIJJI() {
        return this.LJIJ;
    }

    public final String LJIIL() {
        return this.LJII;
    }

    public final String LJIILIIL() {
        return this.LJIJJLI;
    }

    public final String getEcomEnterMall() {
        return this.LJFF;
    }

    public final String getEcomVmsdkVerifyECRoomEnterCheck() {
        return this.LIZJ;
    }

    public final String getEcomVmsdkVerifyGoodsDetailCheck() {
        return this.LIZLLL;
    }

    public final String getEcomVmsdkVerifyLiveApiRequestCheck() {
        return this.LJIIIIZZ;
    }

    public final String getEcomVmsdkVerifyLiveRoomController() {
        return this.LJIIIZ;
    }

    public final String getEcomVmsdkVerifyVideo() {
        return this.LJ;
    }

    public VmSdkResourceConfig() {
        this("https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/init.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/live_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk_live_enter_check/index.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/goods_detail_page_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/video_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_enter_mall/index.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/shop_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/window_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/ecom_vmsdk_verify_live_api_request_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/ecom_vmsdk_verify_live_room_controller.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_live_splicing_params/index.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/buynow_yata_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_video.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/cart_check.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_live.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_channel.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_oneoff.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_product.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_search.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_native_schema_check/ecom_native_mall_tool.js", "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk/ecom_live_api_monitor.js", "https://tosv.byted.org/obj/gecko-internal/10997/gecko/resource/ecom_short_video_track_event/ecom_immersive_goods_feed.js");
    }

    public VmSdkResourceConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = str11;
        this.LJIIJJI = str12;
        this.LJIIL = str13;
        this.LJIILIIL = str14;
        this.LJIILJJIL = str15;
        this.LJIILL = str16;
        this.LJIILLIIL = str17;
        this.LJIIZILJ = str18;
        this.LJIJ = str19;
        this.LJIJI = str20;
        this.LJIJJ = str21;
        this.LJIJJLI = str22;
    }
}
