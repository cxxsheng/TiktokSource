package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.android.ec.model.ECUrlModel;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShareOptional {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;
    public final Long LIZIZ;
    public final ECUrlModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;

    public ShareOptional() {
        this(false, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareOptional)) {
            return false;
        }
        ShareOptional shareOptional = (ShareOptional) obj;
        return this.LIZ == shareOptional.LIZ && Intrinsics.areEqual(this.LIZIZ, shareOptional.LIZIZ) && Intrinsics.areEqual(this.LIZJ, shareOptional.LIZJ) && Intrinsics.areEqual(this.LIZLLL, shareOptional.LIZLLL) && Intrinsics.areEqual(this.LJ, shareOptional.LJ) && Intrinsics.areEqual(this.LJFF, shareOptional.LJFF) && Intrinsics.areEqual(this.LJI, shareOptional.LJI) && Intrinsics.areEqual(this.LJII, shareOptional.LJII) && this.LJIIIIZZ == shareOptional.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, shareOptional.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, shareOptional.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, shareOptional.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, shareOptional.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, shareOptional.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, shareOptional.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, shareOptional.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, shareOptional.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, shareOptional.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, shareOptional.LJIJ) && Intrinsics.areEqual(this.LJIJI, shareOptional.LJIJI);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Long l = this.LIZIZ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILJJIL;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILL;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIILLIIL;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIIZILJ;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJIJ;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.LJIJI;
        return iHashCode17 + (str16 != null ? str16.hashCode() : 0);
    }

    public final String toString() {
        return "ShareOptional(millionDiscount=" + this.LIZ + ", saleCount=" + this.LIZIZ + ", brand=" + this.LIZJ + ", isFromInflowFeed=" + this.LIZLLL + ", itemId=" + this.LJ + ", roomId=" + this.LJFF + ", marketChannel=" + this.LJI + ", shopGuideId=" + this.LJII + ", isShopGuide=" + this.LJIIIIZZ + ", carrierSource=" + this.LJIIIZ + ", enterMethod=" + this.LJIIJ + ", metaParamWithoutSceneId=" + this.LJIIJJI + ", buttonLocation=" + this.LJIIL + ", authorId=" + this.LJIILIIL + ", secAuthorId=" + this.LJIILJJIL + ", requestAdditions=" + this.LJIILL + ", shareToken=" + this.LJIILLIIL + ", sharePanelTitle=" + this.LJIIZILJ + ", rulePageUrl=" + this.LJIJ + ", shareExtraInfo=" + this.LJIJI + ')';
    }

    public final String getAuthorId() {
        return this.LJIILIIL;
    }

    public final ECUrlModel getBrand() {
        return this.LIZJ;
    }

    public final String getButtonLocation() {
        return this.LJIIL;
    }

    public final String getCarrierSource() {
        return this.LJIIIZ;
    }

    public final String getEnterMethod() {
        return this.LJIIJ;
    }

    public final String getItemId() {
        return this.LJ;
    }

    public final String getMarketChannel() {
        return this.LJI;
    }

    public final String getMetaParamWithoutSceneId() {
        return this.LJIIJJI;
    }

    public final boolean getMillionDiscount() {
        return this.LIZ;
    }

    public final String getRequestAdditions() {
        return this.LJIILL;
    }

    public final String getRoomId() {
        return this.LJFF;
    }

    public final String getRulePageUrl() {
        return this.LJIJ;
    }

    public final Long getSaleCount() {
        return this.LIZIZ;
    }

    public final String getSecAuthorId() {
        return this.LJIILJJIL;
    }

    public final String getShareExtraInfo() {
        return this.LJIJI;
    }

    public final String getSharePanelTitle() {
        return this.LJIIZILJ;
    }

    public final String getShareToken() {
        return this.LJIILLIIL;
    }

    public final String getShopGuideId() {
        return this.LJII;
    }

    public final String isFromInflowFeed() {
        return this.LIZLLL;
    }

    public final boolean isShopGuide() {
        return this.LJIIIIZZ;
    }

    public static final class Companion {
        public final ShareOptional buildInFeed(ECUrlModel eCUrlModel, String str, long j, String isFromInflowFeed) {
            Intrinsics.checkNotNullParameter(isFromInflowFeed, "isFromInflowFeed");
            return new ShareOptional(false, Long.valueOf(j), eCUrlModel, isFromInflowFeed, null, null, str, null, false, null, null, null, null, null, null, null, null, null, null, null, 1048497, null);
        }

        public static ShareOptional buildPDPShare$default(Companion companion, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, String str7, String str8, String metaParamWithoutSceneId, String buttonLocation, String str9, String str10, String str11, String str12, String str13, int i, Object obj) {
            String str14 = str12;
            String str15 = str11;
            String str16 = str10;
            String str17 = str8;
            String str18 = str7;
            boolean z3 = z2;
            boolean z4 = z;
            String str19 = str6;
            String str20 = str5;
            String str21 = str4;
            String str22 = str3;
            String str23 = str9;
            String str24 = str2;
            String str25 = str;
            String str26 = null;
            if ((i & 1) != 0) {
                str25 = null;
            }
            if ((i & 2) != 0) {
                str24 = null;
            }
            if ((i & 4) != 0) {
                str22 = null;
            }
            if ((i & 8) != 0) {
                str21 = null;
            }
            if ((i & 16) != 0) {
                str20 = null;
            }
            if ((i & 32) != 0) {
                str19 = null;
            }
            if ((i & 64) != 0) {
                z4 = false;
            }
            if ((i & 128) != 0) {
                z3 = false;
            }
            if ((i & 256) != 0) {
                str18 = null;
            }
            if ((i & 512) != 0) {
                str17 = null;
            }
            if ((i & 4096) != 0) {
                str23 = null;
            }
            if ((i & 8192) != 0) {
                str16 = null;
            }
            if ((i & 16384) != 0) {
                str15 = null;
            }
            if ((32768 & i) != 0) {
                str14 = null;
            }
            if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
                str26 = str13;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(metaParamWithoutSceneId, "metaParamWithoutSceneId");
            Intrinsics.checkNotNullParameter(buttonLocation, "buttonLocation");
            return new ShareOptional(z4, null, null, null, str25, str24, str19, str20, z3, str21, str17, metaParamWithoutSceneId, buttonLocation, str22, str18, str23, str16, str15, str14, str26, 14, null);
        }
    }

    public ShareOptional(boolean z, Long l, ECUrlModel eCUrlModel, String str, String str2, String str3, String str4, String str5, boolean z2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str17 = str2;
        String str18 = str;
        ECUrlModel eCUrlModel2 = eCUrlModel;
        Long l2 = l;
        String str19 = str9;
        String str20 = str8;
        String str21 = str6;
        String str22 = str5;
        String str23 = str4;
        String str24 = str7;
        String str25 = str3;
        String str26 = str16;
        String str27 = str15;
        String str28 = str14;
        String str29 = str10;
        String str30 = str13;
        String str31 = str12;
        String str32 = str11;
        boolean z3 = (i & 1) != 0 ? false : z;
        l2 = (i & 2) != 0 ? null : l2;
        eCUrlModel2 = (i & 4) != 0 ? null : eCUrlModel2;
        str18 = (i & 8) != 0 ? null : str18;
        str17 = (i & 16) != 0 ? null : str17;
        str25 = (i & 32) != 0 ? null : str25;
        str23 = (i & 64) != 0 ? null : str23;
        str22 = (i & 128) != 0 ? null : str22;
        boolean z4 = (i & 256) == 0 ? z2 : false;
        str21 = (i & 512) != 0 ? null : str21;
        str24 = (i & 1024) != 0 ? null : str24;
        str20 = (i & 2048) != 0 ? null : str20;
        str19 = (i & 4096) != 0 ? null : str19;
        str29 = (i & 8192) != 0 ? null : str29;
        str32 = (i & 16384) != 0 ? null : str32;
        str31 = (32768 & i) != 0 ? null : str31;
        str30 = (65536 & i) != 0 ? null : str30;
        str28 = (131072 & i) != 0 ? null : str28;
        str27 = (262144 & i) != 0 ? null : str27;
        str26 = (i & 524288) != 0 ? null : str26;
        this.LIZ = z3;
        this.LIZIZ = l2;
        this.LIZJ = eCUrlModel2;
        this.LIZLLL = str18;
        this.LJ = str17;
        this.LJFF = str25;
        this.LJI = str23;
        this.LJII = str22;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = str21;
        this.LJIIJ = str24;
        this.LJIIJJI = str20;
        this.LJIIL = str19;
        this.LJIILIIL = str29;
        this.LJIILJJIL = str32;
        this.LJIILL = str31;
        this.LJIILLIIL = str30;
        this.LJIIZILJ = str28;
        this.LJIJ = str27;
        this.LJIJI = str26;
    }
}
