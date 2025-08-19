package com.bytedance.android.ec.model.order;

import com.bytedance.android.ec.model.PromotionBenefitLabel;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UltimateBuySingleSkuParams {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String[] LIZLLL;
    public final Long LJ;
    public final List<PromotionBenefitLabel> LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final Float LJIIJ;

    public UltimateBuySingleSkuParams() {
        throw null;
    }

    public final List<PromotionBenefitLabel> getBenefitLabels() {
        return this.LJFF;
    }

    public final Long getDefaultCount() {
        return this.LJ;
    }

    public final String[] getDefaultSpecIds() {
        return this.LIZLLL;
    }

    public final String getDetailUrl() {
        return this.LJI;
    }

    public final Boolean getDisableServerSpecsDefaultSelect() {
        return this.LJIIIZ;
    }

    public final String getEnterFrom() {
        return this.LJII;
    }

    public final String getEventSessionId() {
        return this.LJIIIIZZ;
    }

    public final String getLiveProductRawData() {
        return this.LIZ;
    }

    public final Float getMaskAlpha() {
        return this.LJIIJ;
    }

    public final String getPromotionId() {
        return this.LIZIZ;
    }

    public final int getSceneType() {
        return this.LIZJ;
    }

    public UltimateBuySingleSkuParams(String str, String promotionId, int i, String[] strArr, Long l, List list, String str2, String str3, String str4, Boolean bool, Float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i2 & 1) != 0 ? null : str;
        strArr = (i2 & 8) != 0 ? null : strArr;
        l = (i2 & 16) != 0 ? null : l;
        list = (i2 & 32) != 0 ? null : list;
        str2 = (i2 & 64) != 0 ? null : str2;
        str3 = (i2 & 128) != 0 ? null : str3;
        str4 = (i2 & 256) != 0 ? null : str4;
        bool = (i2 & 512) != 0 ? Boolean.FALSE : bool;
        f = (i2 & 1024) != 0 ? null : f;
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        this.LIZ = str;
        this.LIZIZ = promotionId;
        this.LIZJ = i;
        this.LIZLLL = strArr;
        this.LJ = l;
        this.LJFF = list;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = bool;
        this.LJIIJ = f;
    }
}
