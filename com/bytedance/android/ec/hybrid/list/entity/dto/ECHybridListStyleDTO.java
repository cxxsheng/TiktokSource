package com.bytedance.android.ec.hybrid.list.entity.dto;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECHybridListStyleDTO implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("background_color_dark")
    public String backgroundColorDark;

    @SerializedName("background_img")
    public String backgroundImg;

    @SerializedName("background_img_dark")
    public String backgroundImgDark;

    @SerializedName("item_gap_h")
    public double itemGapH;

    @SerializedName("item_gap_v")
    public double itemGapV;

    @SerializedName("margin_bottom")
    public double marginBottom;

    @SerializedName("margin_left")
    public double marginLeft;

    @SerializedName("margin_right")
    public double marginRight;

    @SerializedName("margin_top")
    public double marginTop;

    @SerializedName("use_nrpx")
    public boolean useNrpx;

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundColorDark() {
        return this.backgroundColorDark;
    }

    public final String getBackgroundImg() {
        return this.backgroundImg;
    }

    public final String getBackgroundImgDark() {
        return this.backgroundImgDark;
    }

    public final double getItemGapH() {
        return this.itemGapH;
    }

    public final double getItemGapV() {
        return this.itemGapV;
    }

    public final double getMarginBottom() {
        return this.marginBottom;
    }

    public final double getMarginLeft() {
        return this.marginLeft;
    }

    public final double getMarginRight() {
        return this.marginRight;
    }

    public final double getMarginTop() {
        return this.marginTop;
    }

    public final boolean getUseNrpx() {
        return this.useNrpx;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setBackgroundColorDark(String str) {
        this.backgroundColorDark = str;
    }

    public final void setBackgroundImg(String str) {
        this.backgroundImg = str;
    }

    public final void setBackgroundImgDark(String str) {
        this.backgroundImgDark = str;
    }

    public final void setItemGapH(double d) {
        this.itemGapH = d;
    }

    public final void setItemGapV(double d) {
        this.itemGapV = d;
    }

    public final void setMarginBottom(double d) {
        this.marginBottom = d;
    }

    public final void setMarginLeft(double d) {
        this.marginLeft = d;
    }

    public final void setMarginRight(double d) {
        this.marginRight = d;
    }

    public final void setMarginTop(double d) {
        this.marginTop = d;
    }

    public final void setUseNrpx(boolean z) {
        this.useNrpx = z;
    }

    public static final class Companion {
        public final ECHybridListStyleVO transform2VO(ECHybridListStyleDTO eCHybridListStyleDTO) {
            if (eCHybridListStyleDTO == null) {
                return null;
            }
            ECHybridListStyleVO eCHybridListStyleVO = new ECHybridListStyleVO();
            eCHybridListStyleVO.setBackgroundColor(eCHybridListStyleDTO.getBackgroundColor());
            eCHybridListStyleVO.setBackgroundImageUri(eCHybridListStyleDTO.getBackgroundImg());
            eCHybridListStyleVO.k = eCHybridListStyleDTO.getBackgroundColorDark();
            eCHybridListStyleVO.j = eCHybridListStyleDTO.getBackgroundImgDark();
            eCHybridListStyleVO.setMarginLeft(Double.valueOf(eCHybridListStyleDTO.getMarginLeft()));
            eCHybridListStyleVO.setMarginTop(Double.valueOf(eCHybridListStyleDTO.getMarginTop()));
            eCHybridListStyleVO.setMarginRight(Double.valueOf(eCHybridListStyleDTO.getMarginRight()));
            eCHybridListStyleVO.setMarginBottom(Double.valueOf(eCHybridListStyleDTO.getMarginBottom()));
            eCHybridListStyleVO.setItemGapH(Double.valueOf(eCHybridListStyleDTO.getItemGapH()));
            eCHybridListStyleVO.setItemGapV(Double.valueOf(eCHybridListStyleDTO.getItemGapV()));
            eCHybridListStyleVO.g = eCHybridListStyleDTO.getUseNrpx();
            return eCHybridListStyleVO;
        }
    }
}
