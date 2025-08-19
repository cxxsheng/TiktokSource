package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1827270xXe {
    public int borderColorRes;
    public int borderPadding;
    public int borderWidth;
    public int containerHeight;
    public int containerWidth;
    public final Context context;
    public int dotColorRes;
    public int dotWidth;
    public boolean enableBorder;
    public boolean enableCellStyle;
    public boolean enableDotView;
    public boolean enableExpandBorder;
    public boolean enableNewStickerPanel;
    public boolean enableSelectBold;
    public boolean enableText;
    public int imageHeight;
    public int imageMarginLeft;
    public int imageMarginTop;
    public int imageWidth;
    public boolean isCircle;
    public boolean isMatchImageSize;
    public boolean isMultiStickerItem;
    public boolean isTextMarquee;
    public boolean isUseNewTextEllipse;
    public boolean lazyInitView;
    public int placeHolderRes;
    public int roundRadius;
    public int roundRadiusForIcon;
    public int textColorSelected;
    public int textDefaultColor;
    public int textMarginBottom;
    public int textMarginLeft;
    public int textMarginRight;
    public int textMarginTop;
    public int textSize;

    public final int getBorderColorRes() {
        return this.borderColorRes;
    }

    public final int getBorderPadding() {
        return this.borderPadding;
    }

    public final int getBorderWidth() {
        return this.borderWidth;
    }

    public final int getContainerHeight() {
        return this.containerHeight;
    }

    public final int getContainerWidth() {
        return this.containerWidth;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getDotColorRes() {
        return this.dotColorRes;
    }

    public final int getDotWidth() {
        return this.dotWidth;
    }

    public final boolean getEnableBorder() {
        return this.enableBorder;
    }

    public final boolean getEnableCellStyle() {
        return this.enableCellStyle;
    }

    public final boolean getEnableDotView() {
        return this.enableDotView;
    }

    public final boolean getEnableExpandBorder() {
        return this.enableExpandBorder;
    }

    public final boolean getEnableNewStickerPanel() {
        return this.enableNewStickerPanel;
    }

    public final boolean getEnableSelectBold() {
        return this.enableSelectBold;
    }

    public final boolean getEnableText() {
        return this.enableText;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final int getImageMarginLeft() {
        return this.imageMarginLeft;
    }

    public final int getImageMarginTop() {
        return this.imageMarginTop;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public final boolean getLazyInitView() {
        return this.lazyInitView;
    }

    public final int getPlaceHolderRes() {
        return this.placeHolderRes;
    }

    public final int getRoundRadius() {
        return this.roundRadius;
    }

    public final int getTextColorSelected() {
        return this.textColorSelected;
    }

    public final int getTextDefaultColor() {
        return this.textDefaultColor;
    }

    public final int getTextMarginBottom() {
        return this.textMarginBottom;
    }

    public final int getTextMarginLeft() {
        return this.textMarginLeft;
    }

    public final int getTextMarginRight() {
        return this.textMarginRight;
    }

    public final int getTextMarginTop() {
        return this.textMarginTop;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public final boolean isCircle() {
        return this.isCircle;
    }

    public final boolean isMatchImageSize() {
        return this.isMatchImageSize;
    }

    public final boolean isMultiStickerItem() {
        return this.isMultiStickerItem;
    }

    public final boolean isTextMarquee() {
        return this.isTextMarquee;
    }

    public final boolean isUseNewTextEllipse() {
        return this.isUseNewTextEllipse;
    }

    public final int getRoundRadiusForIcon() {
        int i = this.roundRadiusForIcon;
        if (i == -1) {
            return this.roundRadius;
        }
        return i;
    }

    public C1827820xYX build() {
        Context context = this.context;
        boolean z = this.isCircle;
        int i = this.roundRadius;
        int i2 = this.imageWidth;
        int i3 = this.imageHeight;
        int i4 = this.containerWidth;
        int i5 = this.containerHeight;
        int i6 = this.placeHolderRes;
        boolean z2 = this.enableText;
        int i7 = this.imageMarginTop;
        int i8 = this.imageMarginLeft;
        int i9 = this.textMarginTop;
        int i10 = this.textMarginBottom;
        int i11 = this.textMarginLeft;
        int i12 = this.textMarginRight;
        int i13 = this.textColorSelected;
        int i14 = this.textDefaultColor;
        boolean z3 = this.enableSelectBold;
        boolean z4 = this.isTextMarquee;
        boolean z5 = this.enableBorder;
        boolean z6 = this.isMultiStickerItem;
        return new C1827820xYX(context, z, i, i2, i3, i4, i5, i6, z2, i7, i8, i9, i10, i11, i12, i13, i14, z3, z4, z5, this.borderWidth, this.borderColorRes, this.dotColorRes, this.dotWidth, getRoundRadiusForIcon(), this.enableDotView, this.isMatchImageSize, this.lazyInitView, this.borderPadding, this.textSize, this.isUseNewTextEllipse, false, false, this.enableNewStickerPanel, this.enableExpandBorder, this.enableCellStyle, z6, false, null, false, Integer.MIN_VALUE, 225);
    }

    public final void setBorderColorRes(int i) {
        this.borderColorRes = i;
    }

    public final void setBorderPadding(int i) {
        this.borderPadding = i;
    }

    public final void setBorderWidth(int i) {
        this.borderWidth = i;
    }

    public final void setCircle(boolean z) {
        this.isCircle = z;
    }

    public final void setContainerHeight(int i) {
        this.containerHeight = i;
    }

    public final void setContainerWidth(int i) {
        this.containerWidth = i;
    }

    public final void setDotColorRes(int i) {
        this.dotColorRes = i;
    }

    public final void setDotWidth(int i) {
        this.dotWidth = i;
    }

    public final void setEnableBorder(boolean z) {
        this.enableBorder = z;
    }

    public final void setEnableCellStyle(boolean z) {
        this.enableCellStyle = z;
    }

    public final void setEnableDotView(boolean z) {
        this.enableDotView = z;
    }

    public final void setEnableExpandBorder(boolean z) {
        this.enableExpandBorder = z;
    }

    public final void setEnableNewStickerPanel(boolean z) {
        this.enableNewStickerPanel = z;
    }

    public final void setEnableSelectBold(boolean z) {
        this.enableSelectBold = z;
    }

    public final void setEnableText(boolean z) {
        this.enableText = z;
    }

    public final void setImageHeight(int i) {
        this.imageHeight = i;
    }

    public final void setImageMarginLeft(int i) {
        this.imageMarginLeft = i;
    }

    public final void setImageMarginTop(int i) {
        this.imageMarginTop = i;
    }

    public final void setImageWidth(int i) {
        this.imageWidth = i;
    }

    public final void setLazyInitView(boolean z) {
        this.lazyInitView = z;
    }

    public final void setMatchImageSize(boolean z) {
        this.isMatchImageSize = z;
    }

    public final void setMultiStickerItem(boolean z) {
        this.isMultiStickerItem = z;
    }

    public final void setPlaceHolderRes(int i) {
        this.placeHolderRes = i;
    }

    public final void setRoundRadius(int i) {
        this.roundRadius = i;
    }

    public final void setRoundRadiusForIcon(int i) {
        this.roundRadiusForIcon = i;
    }

    public final void setTextColorSelected(int i) {
        this.textColorSelected = i;
    }

    public final void setTextDefaultColor(int i) {
        this.textDefaultColor = i;
    }

    public final void setTextMarginBottom(int i) {
        this.textMarginBottom = i;
    }

    public final void setTextMarginLeft(int i) {
        this.textMarginLeft = i;
    }

    public final void setTextMarginRight(int i) {
        this.textMarginRight = i;
    }

    public final void setTextMarginTop(int i) {
        this.textMarginTop = i;
    }

    public final void setTextMarquee(boolean z) {
        this.isTextMarquee = z;
    }

    public final void setTextSize(int i) {
        this.textSize = i;
    }

    public final void setUseNewTextEllipse(boolean z) {
        this.isUseNewTextEllipse = z;
    }

    public C1827270xXe(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.roundRadiusForIcon = -1;
        this.enableText = true;
        this.imageMarginTop = 12;
        this.imageMarginLeft = 20;
        this.textMarginTop = 4;
        this.textColorSelected = R.color.__res_0x7f061c03;
        this.textDefaultColor = R.color.__res_0x7f061c3a;
        this.isTextMarquee = true;
        this.enableBorder = true;
        this.enableDotView = true;
        this.borderWidth = 2;
        this.borderColorRes = R.color.__res_0x7f061c03;
        this.dotColorRes = R.color.__res_0x7f061bfa;
        this.dotWidth = 2;
    }
}
