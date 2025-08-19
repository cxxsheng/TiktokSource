package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SKUOptional {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;
    public final String[] LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final boolean LJI;
    public final List<PromotionBenefitLabel> LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final JSONObject LJIIJ;
    public final JSONObject LJIIJJI;
    public final JSONObject LJIIL;
    public final JSONObject LJIILIIL;
    public final JSONObject LJIILJJIL;
    public final Integer LJIILL;
    public final JSONObject LJIILLIIL;
    public final JSONObject LJIIZILJ;
    public final JSONObject LJIJ;
    public final int LJIJI;
    public final String LJIJJ;
    public final int LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final String LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final String LJJIII;
    public final String LJJIIJ;
    public final String LJJIIJZLJL;
    public final String LJJIIZ;
    public final boolean LJJIIZI;
    public final String LJJIJ;
    public final String LJJIJIIJI;
    public final String LJJIJIIJIL;
    public final String LJJIJIL;
    public final String LJJIJL;
    public final String LJJIJLIJ;
    public final JSONObject LJJIL;
    public final JSONObject LJJIZ;
    public final int LJJJ;
    public final BuyNowPreloadParams LJJJI;
    public final String LJJJIL;
    public final String LJJJJ;
    public final String LJJJJI;
    public final String LJJJJIZL;
    public final String LJJJJJ;
    public final String LJJJJJL;
    public final boolean LJJJJL;
    public final String LJJJJLI;
    public final String LJJJJLL;
    public final Integer LJJJJZ;
    public final String LJJJJZI;
    public final Integer LJJJLIIL;
    public final String LJJJLL;

    public static final class Companion {
    }

    public SKUOptional() {
        throw null;
    }

    public final String toString() {
        return "SKUOptional(addShopCart=" + this.LIZ + ", defaultSelectedSpecId=" + Arrays.toString(this.LIZIZ) + ", defaultSelectedSkuId=" + this.LIZJ + ", defaultBuyCount=" + this.LIZLLL + ", hotSaleSkuId=" + this.LJ + ", hotSaleType=" + this.LJFF + ", scrollToDouInstallment=" + this.LJI + ", benefitLabels=" + this.LJII + ", showSoldOutNotice=" + this.LJIIIIZZ + ", selectCarId=" + this.LJIIIZ + ", eventParams=" + this.LJIIJ + ", logData=" + this.LJIIJJI + ", entranceInfo=" + this.LJIIL + ", detailEventAdditions=" + this.LJIILIIL + ", transmissibleFeedJson=" + this.LJIILJJIL + ", eventPrefixType=" + this.LJIILL + ", transmissibleLiveJson=" + this.LJIILLIIL + ", skuLogExtra=" + this.LJIIZILJ + ", liveEventParams=" + this.LJIJ + ", sceneType=" + this.LJIJI + ", enterMethod=" + this.LJIJJ + ", addToastType=" + this.LJIJJLI + ", enterFrom=" + this.LJIL + ", productId=" + this.LJJ + ", authorId=" + this.LJJI + ", secAuthorId=" + this.LJJIFFI + ", marketChannel=" + this.LJJII + ", promotionSource=" + this.LJJIII + ", roomId=" + this.LJJIIJ + ", shopId=" + this.LJJIIJZLJL + ", itemId=" + this.LJJIIZ + ", isGroupingBuy=" + this.LJJIIZI + ", spellGroupId=" + this.LJJIJ + ", detailUrl=" + this.LJJIJIIJI + ", orderUrl=" + this.LJJIJIIJIL + ", combinationId=" + this.LJJIJIL + ", receiveAddressId=" + this.LJJIJL + ", extraParams=" + this.LJJIJLIJ + ", addCartExtra=" + this.LJJIL + ", addCartEntranceInfo=" + this.LJJIZ + ", applyCoupon=" + this.LJJJ + ", buyNowPreloadParams=" + this.LJJJI + ", activityId=" + this.LJJJIL + ", newSourceId=" + this.LJJJJ + ", creativeId=" + this.LJJJJI + ", logExtra=" + this.LJJJJIZL + ", adExtraData=" + this.LJJJJJ + ", groupId=" + this.LJJJJJL + ", usePrerenderSku=" + this.LJJJJL + ", skuPrerenderId=" + this.LJJJJLI + ", channelId=" + this.LJJJJLL + ", channelType=" + this.LJJJJZ + ", cpsTrack=" + this.LJJJJZI + ", forceYataSku=" + this.LJJJLIIL + ", bizIdentifier=" + this.LJJJLL + ')';
    }

    public final String getActivityId() {
        return this.LJJJIL;
    }

    public final String getAdExtraData() {
        return this.LJJJJJ;
    }

    public final JSONObject getAddCartEntranceInfo() {
        return this.LJJIZ;
    }

    public final JSONObject getAddCartExtra() {
        return this.LJJIL;
    }

    public final boolean getAddShopCart() {
        return this.LIZ;
    }

    public final int getAddToastType() {
        return this.LJIJJLI;
    }

    public final int getApplyCoupon() {
        return this.LJJJ;
    }

    public final String getAuthorId() {
        return this.LJJI;
    }

    public final List<PromotionBenefitLabel> getBenefitLabels() {
        return this.LJII;
    }

    public final BuyNowPreloadParams getBuyNowPreloadParams() {
        return this.LJJJI;
    }

    public final String getChannelId() {
        return this.LJJJJLL;
    }

    public final Integer getChannelType() {
        return this.LJJJJZ;
    }

    public final String getCombinationId() {
        return this.LJJIJIL;
    }

    public final String getCreativeId() {
        return this.LJJJJI;
    }

    public final long getDefaultBuyCount() {
        return this.LIZLLL;
    }

    public final String getDefaultSelectedSkuId() {
        return this.LIZJ;
    }

    public final String[] getDefaultSelectedSpecId() {
        return this.LIZIZ;
    }

    public final JSONObject getDetailEventAdditions() {
        return this.LJIILIIL;
    }

    public final String getDetailUrl() {
        return this.LJJIJIIJI;
    }

    public final String getEnterFrom() {
        return this.LJIL;
    }

    public final String getEnterMethod() {
        return this.LJIJJ;
    }

    public final JSONObject getEntranceInfo() {
        return this.LJIIL;
    }

    public final JSONObject getEventParams() {
        return this.LJIIJ;
    }

    public final Integer getEventPrefixType() {
        return this.LJIILL;
    }

    public final String getExtraParams() {
        return this.LJJIJLIJ;
    }

    public final String getGroupId() {
        return this.LJJJJJL;
    }

    public final String getHotSaleSkuId() {
        return this.LJ;
    }

    public final Integer getHotSaleType() {
        return this.LJFF;
    }

    public final String getItemId() {
        return this.LJJIIZ;
    }

    public final JSONObject getLiveEventParams() {
        return this.LJIJ;
    }

    public final JSONObject getLogData() {
        return this.LJIIJJI;
    }

    public final String getLogExtra() {
        return this.LJJJJIZL;
    }

    public final String getMarketChannel() {
        return this.LJJII;
    }

    public final String getNewSourceId() {
        return this.LJJJJ;
    }

    public final String getOrderUrl() {
        return this.LJJIJIIJIL;
    }

    public final String getProductId() {
        return this.LJJ;
    }

    public final String getPromotionSource() {
        return this.LJJIII;
    }

    public final String getReceiveAddressId() {
        return this.LJJIJL;
    }

    public final String getRoomId() {
        return this.LJJIIJ;
    }

    public final int getSceneType() {
        return this.LJIJI;
    }

    public final boolean getScrollToDouInstallment() {
        return this.LJI;
    }

    public final String getSecAuthorId() {
        return this.LJJIFFI;
    }

    public final String getSelectCarId() {
        return this.LJIIIZ;
    }

    public final String getShopId() {
        return this.LJJIIJZLJL;
    }

    public final boolean getShowSoldOutNotice() {
        return this.LJIIIIZZ;
    }

    public final JSONObject getSkuLogExtra() {
        return this.LJIIZILJ;
    }

    public final String getSkuPrerenderId() {
        return this.LJJJJLI;
    }

    public final String getSpellGroupId() {
        return this.LJJIJ;
    }

    public final JSONObject getTransmissibleFeedJson() {
        return this.LJIILJJIL;
    }

    public final JSONObject getTransmissibleLiveJson() {
        return this.LJIILLIIL;
    }

    public final boolean getUsePrerenderSku() {
        return this.LJJJJL;
    }

    public final boolean isGroupingBuy() {
        return this.LJJIIZI;
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iIntValue;
        int i2;
        int iHashCode4;
        int i3;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iIntValue2;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int i4;
        int iHashCode21;
        int iHashCode22;
        int iHashCode23;
        int iHashCode24;
        int iHashCode25;
        int iHashCode26;
        int iHashCode27;
        int iHashCode28;
        int iHashCode29;
        int iHashCode30;
        int iHashCode31;
        int iHashCode32;
        int iHashCode33;
        int iHashCode34;
        int iHashCode35;
        int iHashCode36;
        int iIntValue3;
        int iHashCode37;
        int iHashCode38;
        int i5 = 1231;
        if (this.LIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i6 = i * 31;
        String[] strArr = this.LIZIZ;
        int iHashCode39 = 0;
        if (strArr != null) {
            iHashCode = Arrays.hashCode(strArr);
        } else {
            iHashCode = 0;
        }
        int i7 = (i6 + iHashCode) * 31;
        String str = this.LIZJ;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        long j = this.LIZLLL;
        int i8 = (((i7 + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LJ;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i9 = (i8 + iHashCode3) * 31;
        Integer num = this.LJFF;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i10 = (i9 + iIntValue) * 31;
        if (this.LJI) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i11 = (i10 + i2) * 31;
        List<PromotionBenefitLabel> list = this.LJII;
        if (list != null) {
            iHashCode4 = list.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i12 = (i11 + iHashCode4) * 31;
        if (this.LJIIIIZZ) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i13 = (i12 + i3) * 31;
        String str3 = this.LJIIIZ;
        if (str3 != null) {
            iHashCode5 = str3.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i14 = (i13 + iHashCode5) * 31;
        JSONObject jSONObject = this.LJIIJ;
        if (jSONObject != null) {
            iHashCode6 = jSONObject.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i15 = (i14 + iHashCode6) * 31;
        JSONObject jSONObject2 = this.LJIIJJI;
        if (jSONObject2 != null) {
            iHashCode7 = jSONObject2.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i16 = (i15 + iHashCode7) * 31;
        JSONObject jSONObject3 = this.LJIIL;
        if (jSONObject3 != null) {
            iHashCode8 = jSONObject3.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i17 = (i16 + iHashCode8) * 31;
        JSONObject jSONObject4 = this.LJIILIIL;
        if (jSONObject4 != null) {
            iHashCode9 = jSONObject4.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i18 = (i17 + iHashCode9) * 31;
        JSONObject jSONObject5 = this.LJIILJJIL;
        if (jSONObject5 != null) {
            iHashCode10 = jSONObject5.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i19 = (i18 + iHashCode10) * 31;
        Integer num2 = this.LJIILL;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i20 = (i19 + iIntValue2) * 31;
        JSONObject jSONObject6 = this.LJIILLIIL;
        if (jSONObject6 != null) {
            iHashCode11 = jSONObject6.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i21 = (i20 + iHashCode11) * 31;
        JSONObject jSONObject7 = this.LJIIZILJ;
        if (jSONObject7 != null) {
            iHashCode12 = jSONObject7.hashCode();
        } else {
            iHashCode12 = 0;
        }
        int i22 = (i21 + iHashCode12) * 31;
        JSONObject jSONObject8 = this.LJIJ;
        if (jSONObject8 != null) {
            iHashCode13 = jSONObject8.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int iHashCode40 = (((((((i22 + iHashCode13) * 31) + this.LJIJI) * 31) + this.LJIJJ.hashCode()) * 31) + this.LJIJJLI) * 31;
        String str4 = this.LJIL;
        if (str4 != null) {
            iHashCode14 = str4.hashCode();
        } else {
            iHashCode14 = 0;
        }
        int i23 = (iHashCode40 + iHashCode14) * 31;
        String str5 = this.LJJ;
        if (str5 != null) {
            iHashCode15 = str5.hashCode();
        } else {
            iHashCode15 = 0;
        }
        int iHashCode41 = (((((i23 + iHashCode15) * 31) + this.LJJI.hashCode()) * 31) + this.LJJIFFI.hashCode()) * 31;
        String str6 = this.LJJII;
        if (str6 != null) {
            iHashCode16 = str6.hashCode();
        } else {
            iHashCode16 = 0;
        }
        int i24 = (iHashCode41 + iHashCode16) * 31;
        String str7 = this.LJJIII;
        if (str7 != null) {
            iHashCode17 = str7.hashCode();
        } else {
            iHashCode17 = 0;
        }
        int i25 = (i24 + iHashCode17) * 31;
        String str8 = this.LJJIIJ;
        if (str8 != null) {
            iHashCode18 = str8.hashCode();
        } else {
            iHashCode18 = 0;
        }
        int i26 = (i25 + iHashCode18) * 31;
        String str9 = this.LJJIIJZLJL;
        if (str9 != null) {
            iHashCode19 = str9.hashCode();
        } else {
            iHashCode19 = 0;
        }
        int i27 = (i26 + iHashCode19) * 31;
        String str10 = this.LJJIIZ;
        if (str10 != null) {
            iHashCode20 = str10.hashCode();
        } else {
            iHashCode20 = 0;
        }
        int i28 = (i27 + iHashCode20) * 31;
        if (this.LJJIIZI) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int i29 = (i28 + i4) * 31;
        String str11 = this.LJJIJ;
        if (str11 != null) {
            iHashCode21 = str11.hashCode();
        } else {
            iHashCode21 = 0;
        }
        int i30 = (i29 + iHashCode21) * 31;
        String str12 = this.LJJIJIIJI;
        if (str12 != null) {
            iHashCode22 = str12.hashCode();
        } else {
            iHashCode22 = 0;
        }
        int i31 = (i30 + iHashCode22) * 31;
        String str13 = this.LJJIJIIJIL;
        if (str13 != null) {
            iHashCode23 = str13.hashCode();
        } else {
            iHashCode23 = 0;
        }
        int i32 = (i31 + iHashCode23) * 31;
        String str14 = this.LJJIJIL;
        if (str14 != null) {
            iHashCode24 = str14.hashCode();
        } else {
            iHashCode24 = 0;
        }
        int i33 = (i32 + iHashCode24) * 31;
        String str15 = this.LJJIJL;
        if (str15 != null) {
            iHashCode25 = str15.hashCode();
        } else {
            iHashCode25 = 0;
        }
        int i34 = (i33 + iHashCode25) * 31;
        String str16 = this.LJJIJLIJ;
        if (str16 != null) {
            iHashCode26 = str16.hashCode();
        } else {
            iHashCode26 = 0;
        }
        int i35 = (i34 + iHashCode26) * 31;
        JSONObject jSONObject9 = this.LJJIL;
        if (jSONObject9 != null) {
            iHashCode27 = jSONObject9.hashCode();
        } else {
            iHashCode27 = 0;
        }
        int i36 = (i35 + iHashCode27) * 31;
        JSONObject jSONObject10 = this.LJJIZ;
        if (jSONObject10 != null) {
            iHashCode28 = jSONObject10.hashCode();
        } else {
            iHashCode28 = 0;
        }
        int i37 = (((i36 + iHashCode28) * 31) + this.LJJJ) * 31;
        BuyNowPreloadParams buyNowPreloadParams = this.LJJJI;
        if (buyNowPreloadParams != null) {
            iHashCode29 = buyNowPreloadParams.hashCode();
        } else {
            iHashCode29 = 0;
        }
        int i38 = (i37 + iHashCode29) * 31;
        String str17 = this.LJJJIL;
        if (str17 != null) {
            iHashCode30 = str17.hashCode();
        } else {
            iHashCode30 = 0;
        }
        int i39 = (i38 + iHashCode30) * 31;
        String str18 = this.LJJJJ;
        if (str18 != null) {
            iHashCode31 = str18.hashCode();
        } else {
            iHashCode31 = 0;
        }
        int i40 = (i39 + iHashCode31) * 31;
        String str19 = this.LJJJJI;
        if (str19 != null) {
            iHashCode32 = str19.hashCode();
        } else {
            iHashCode32 = 0;
        }
        int i41 = (i40 + iHashCode32) * 31;
        String str20 = this.LJJJJIZL;
        if (str20 != null) {
            iHashCode33 = str20.hashCode();
        } else {
            iHashCode33 = 0;
        }
        int i42 = (i41 + iHashCode33) * 31;
        String str21 = this.LJJJJJ;
        if (str21 != null) {
            iHashCode34 = str21.hashCode();
        } else {
            iHashCode34 = 0;
        }
        int i43 = (i42 + iHashCode34) * 31;
        String str22 = this.LJJJJJL;
        if (str22 != null) {
            iHashCode35 = str22.hashCode();
        } else {
            iHashCode35 = 0;
        }
        int i44 = (i43 + iHashCode35) * 31;
        if (!this.LJJJJL) {
            i5 = 1237;
        }
        int iHashCode42 = (((i44 + i5) * 31) + this.LJJJJLI.hashCode()) * 31;
        String str23 = this.LJJJJLL;
        if (str23 != null) {
            iHashCode36 = str23.hashCode();
        } else {
            iHashCode36 = 0;
        }
        int i45 = (iHashCode42 + iHashCode36) * 31;
        Integer num3 = this.LJJJJZ;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        int i46 = (i45 + iIntValue3) * 31;
        String str24 = this.LJJJJZI;
        if (str24 != null) {
            iHashCode37 = str24.hashCode();
        } else {
            iHashCode37 = 0;
        }
        int i47 = (i46 + iHashCode37) * 31;
        String str25 = this.LJJJLL;
        if (str25 != null) {
            iHashCode38 = str25.hashCode();
        } else {
            iHashCode38 = 0;
        }
        int i48 = (i47 + iHashCode38) * 31;
        Integer num4 = this.LJJJLIIL;
        if (num4 != null) {
            iHashCode39 = num4.hashCode();
        }
        return i48 + iHashCode39;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(SKUOptional.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.common.api.abilities.SKUOptional");
        SKUOptional sKUOptional = (SKUOptional) obj;
        if (this.LIZ != sKUOptional.LIZ) {
            return false;
        }
        String[] strArr = this.LIZIZ;
        if (strArr != null) {
            String[] strArr2 = sKUOptional.LIZIZ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (sKUOptional.LIZIZ != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZJ, sKUOptional.LIZJ) && this.LIZLLL == sKUOptional.LIZLLL && Intrinsics.areEqual(this.LJ, sKUOptional.LJ) && Intrinsics.areEqual(this.LJFF, sKUOptional.LJFF) && this.LJI == sKUOptional.LJI && Intrinsics.areEqual(this.LJII, sKUOptional.LJII) && this.LJIIIIZZ == sKUOptional.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, sKUOptional.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, sKUOptional.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, sKUOptional.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, sKUOptional.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, sKUOptional.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, sKUOptional.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, sKUOptional.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, sKUOptional.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, sKUOptional.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, sKUOptional.LJIJ) && this.LJIJI == sKUOptional.LJIJI && Intrinsics.areEqual(this.LJIJJ, sKUOptional.LJIJJ) && this.LJIJJLI == sKUOptional.LJIJJLI && Intrinsics.areEqual(this.LJIL, sKUOptional.LJIL) && Intrinsics.areEqual(this.LJJ, sKUOptional.LJJ) && Intrinsics.areEqual(this.LJJI, sKUOptional.LJJI) && Intrinsics.areEqual(this.LJJIFFI, sKUOptional.LJJIFFI) && Intrinsics.areEqual(this.LJJII, sKUOptional.LJJII) && Intrinsics.areEqual(this.LJJIII, sKUOptional.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, sKUOptional.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, sKUOptional.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, sKUOptional.LJJIIZ) && this.LJJIIZI == sKUOptional.LJJIIZI && Intrinsics.areEqual(this.LJJIJ, sKUOptional.LJJIJ) && Intrinsics.areEqual(this.LJJIJIIJI, sKUOptional.LJJIJIIJI) && Intrinsics.areEqual(this.LJJIJIIJIL, sKUOptional.LJJIJIIJIL) && Intrinsics.areEqual(this.LJJIJIL, sKUOptional.LJJIJIL) && Intrinsics.areEqual(this.LJJIJL, sKUOptional.LJJIJL) && Intrinsics.areEqual(this.LJJIJLIJ, sKUOptional.LJJIJLIJ) && Intrinsics.areEqual(this.LJJIL, sKUOptional.LJJIL) && Intrinsics.areEqual(this.LJJIZ, sKUOptional.LJJIZ) && this.LJJJ == sKUOptional.LJJJ && Intrinsics.areEqual(this.LJJJI, sKUOptional.LJJJI) && Intrinsics.areEqual(this.LJJJIL, sKUOptional.LJJJIL) && Intrinsics.areEqual(this.LJJJJ, sKUOptional.LJJJJ) && Intrinsics.areEqual(this.LJJJJI, sKUOptional.LJJJJI) && Intrinsics.areEqual(this.LJJJJIZL, sKUOptional.LJJJJIZL) && Intrinsics.areEqual(this.LJJJJJ, sKUOptional.LJJJJJ) && Intrinsics.areEqual(this.LJJJJJL, sKUOptional.LJJJJJL) && this.LJJJJL == sKUOptional.LJJJJL && Intrinsics.areEqual(this.LJJJJLI, sKUOptional.LJJJJLI) && Intrinsics.areEqual(this.LJJJJLL, sKUOptional.LJJJJLL) && Intrinsics.areEqual(this.LJJJJZ, sKUOptional.LJJJJZ) && Intrinsics.areEqual(this.LJJJJZI, sKUOptional.LJJJJZI) && Intrinsics.areEqual(this.LJJJLIIL, sKUOptional.LJJJLIIL) && Intrinsics.areEqual(this.LJJJLL, sKUOptional.LJJJLL)) {
            return true;
        }
        return false;
    }

    public SKUOptional(boolean z, String[] strArr, String str, long j, String str2, Integer num, boolean z2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5, JSONObject jSONObject6, int i, String enterMethod, int i2, String str4, String str5, String authorId, String secAuthorId, String str6, String str7, String str8, String str9, String str10, boolean z3, String str11, String str12, String str13, JSONObject jSONObject7, int i3, BuyNowPreloadParams buyNowPreloadParams, String str14, String str15, String str16, String str17, String str18, String str19, String skuPrerenderId, String str20, Integer num2, String str21, Integer num3, String str22) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(skuPrerenderId, "skuPrerenderId");
        this.LIZ = z;
        this.LIZIZ = strArr;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = z2;
        this.LJII = null;
        this.LJIIIIZZ = false;
        this.LJIIIZ = str3;
        this.LJIIJ = jSONObject;
        this.LJIIJJI = jSONObject2;
        this.LJIIL = jSONObject3;
        this.LJIILIIL = jSONObject4;
        this.LJIILJJIL = jSONObject5;
        this.LJIILL = null;
        this.LJIILLIIL = jSONObject6;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = i;
        this.LJIJJ = enterMethod;
        this.LJIJJLI = i2;
        this.LJIL = str4;
        this.LJJ = str5;
        this.LJJI = authorId;
        this.LJJIFFI = secAuthorId;
        this.LJJII = str6;
        this.LJJIII = str7;
        this.LJJIIJ = str8;
        this.LJJIIJZLJL = str9;
        this.LJJIIZ = str10;
        this.LJJIIZI = z3;
        this.LJJIJ = str11;
        this.LJJIJIIJI = null;
        this.LJJIJIIJIL = str12;
        this.LJJIJIL = null;
        this.LJJIJL = str13;
        this.LJJIJLIJ = null;
        this.LJJIL = jSONObject7;
        this.LJJIZ = null;
        this.LJJJ = i3;
        this.LJJJI = buyNowPreloadParams;
        this.LJJJIL = str14;
        this.LJJJJ = str15;
        this.LJJJJI = str16;
        this.LJJJJIZL = str17;
        this.LJJJJJ = str18;
        this.LJJJJJL = str19;
        this.LJJJJL = true;
        this.LJJJJLI = skuPrerenderId;
        this.LJJJJLL = str20;
        this.LJJJJZ = num2;
        this.LJJJJZI = str21;
        this.LJJJLIIL = num3;
        this.LJJJLL = str22;
    }
}
