package com.bytedance.android.ec.core.widget.price;

import X.C0CS4;
import X.C321000CbP;
import X.C321050CbU;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PriceBuilder {
    public static final C0CS4 Companion = new Object() { // from class: X.0CS4
    };
    public boolean autoResize;
    public float basePriceTextSize;
    public boolean hasComma;
    public boolean hideYuanSymbol;
    public int maxWidth;
    public float prefixAlignOffset;
    public int prefixMarginRight;
    public String prefixText;
    public boolean prefixTextBold;
    public int prefixTextColor;
    public float prefixTextSizeRatio;
    public boolean priceBold;
    public float priceDecimalTextSizeRatio;
    public Long priceInFen;
    public Long priceInFenMax;
    public String priceInString;
    public C321050CbU priceShadow;
    public int priceTextColor;
    public int priceType;
    public Typeface priceTypeface;
    public boolean showStrikeThrough;
    public C321000CbP strikeRange;
    public int strikeThroughColor;
    public float strikeThroughThickness;
    public float suffixAlignOffset;
    public String suffixText;
    public boolean suffixTextBold;
    public int suffixTextColor;
    public Drawable suffixTextIcon;
    public int suffixTextMarginLeft;
    public float suffixTextSizeRatio;
    public final TextView textView;
    public boolean twoDecimalPlaces;
    public boolean yuanSymbolBold;
    public int yuanSymbolMarginRight;
    public float yuanSymbolTextSizeRatio;

    public final boolean getAutoResize() {
        return this.autoResize;
    }

    public final float getBasePriceTextSize() {
        return this.basePriceTextSize;
    }

    public final boolean getHasComma() {
        return this.hasComma;
    }

    public final boolean getHideYuanSymbol() {
        return this.hideYuanSymbol;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final float getPrefixAlignOffset() {
        return this.prefixAlignOffset;
    }

    public final int getPrefixMarginRight() {
        return this.prefixMarginRight;
    }

    public final String getPrefixText() {
        return this.prefixText;
    }

    public final boolean getPrefixTextBold() {
        return this.prefixTextBold;
    }

    public final int getPrefixTextColor() {
        return this.prefixTextColor;
    }

    public final float getPrefixTextSizeRatio() {
        return this.prefixTextSizeRatio;
    }

    public final boolean getPriceBold() {
        return this.priceBold;
    }

    public final float getPriceDecimalTextSizeRatio() {
        return this.priceDecimalTextSizeRatio;
    }

    public final Long getPriceInFen() {
        return this.priceInFen;
    }

    public final Long getPriceInFenMax() {
        return this.priceInFenMax;
    }

    public final String getPriceInString() {
        return this.priceInString;
    }

    public final C321050CbU getPriceShadow() {
        return this.priceShadow;
    }

    public final int getPriceTextColor() {
        return this.priceTextColor;
    }

    public final int getPriceType() {
        return this.priceType;
    }

    public final Typeface getPriceTypeface() {
        return this.priceTypeface;
    }

    public final boolean getShowStrikeThrough() {
        return this.showStrikeThrough;
    }

    public final C321000CbP getStrikeRange() {
        return this.strikeRange;
    }

    public final int getStrikeThroughColor() {
        return this.strikeThroughColor;
    }

    public final float getStrikeThroughThickness() {
        return this.strikeThroughThickness;
    }

    public final float getSuffixAlignOffset() {
        return this.suffixAlignOffset;
    }

    public final String getSuffixText() {
        return this.suffixText;
    }

    public final boolean getSuffixTextBold() {
        return this.suffixTextBold;
    }

    public final int getSuffixTextColor() {
        return this.suffixTextColor;
    }

    public final Drawable getSuffixTextIcon() {
        return this.suffixTextIcon;
    }

    public final int getSuffixTextMarginLeft() {
        return this.suffixTextMarginLeft;
    }

    public final float getSuffixTextSizeRatio() {
        return this.suffixTextSizeRatio;
    }

    public final TextView getTextView() {
        return this.textView;
    }

    public final boolean getTwoDecimalPlaces() {
        return this.twoDecimalPlaces;
    }

    public final boolean getYuanSymbolBold() {
        return this.yuanSymbolBold;
    }

    public final int getYuanSymbolMarginRight() {
        return this.yuanSymbolMarginRight;
    }

    public final float getYuanSymbolTextSizeRatio() {
        return this.yuanSymbolTextSizeRatio;
    }

    private final Context getContext() {
        Context context = this.textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final Spanned build() {
        Spanned price = PriceFormatter.formatPrice(this);
        this.textView.setText(price);
        this.textView.setContentDescription(generateContentDescription());
        this.textView.requestLayout();
        return price;
    }

    private final String generateContentDescription() {
        int i;
        Long l = this.priceInFen;
        if (l != null && l.longValue() > 0) {
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(this.prefixText)) {
                Context context = getContext();
                if (this.showStrikeThrough) {
                    i = R.string.__res_0x7f1182d3;
                } else {
                    i = R.string.__res_0x7f118277;
                }
                sb.append(context.getString(i));
            } else {
                sb.append(this.prefixText);
            }
            long j = 100;
            sb.append(l.longValue() / j);
            sb.append(".");
            sb.append(l.longValue() % j);
            Long l2 = this.priceInFenMax;
            if (l2 != null) {
                Intrinsics.checkNotNull(l2);
                if (l2.longValue() > 0) {
                    sb.append("至");
                    Long l3 = this.priceInFenMax;
                    Intrinsics.checkNotNull(l3);
                    sb.append(l3.longValue() / j);
                    sb.append(".");
                    Long l4 = this.priceInFenMax;
                    Intrinsics.checkNotNull(l4);
                    sb.append(l4.longValue() % j);
                }
            }
            sb.append(getContext().getString(R.string.__res_0x7f118276));
            if (!TextUtils.isEmpty(this.suffixText)) {
                sb.append(this.suffixText);
            }
            return sb.toString();
        }
        return null;
    }

    public final void setAutoResize(boolean z) {
        this.autoResize = z;
    }

    public final void setBasePriceTextSize(float f) {
        this.basePriceTextSize = f;
    }

    public final void setHasComma(boolean z) {
        this.hasComma = z;
    }

    public final void setHideYuanSymbol(boolean z) {
        this.hideYuanSymbol = z;
    }

    public final void setMaxWidth(int i) {
        this.maxWidth = i;
    }

    public final void setPrefixAlignOffset(float f) {
        this.prefixAlignOffset = f;
    }

    public final void setPrefixMarginRight(int i) {
        this.prefixMarginRight = i;
    }

    public final void setPrefixText(String str) {
        this.prefixText = str;
    }

    public final void setPrefixTextBold(boolean z) {
        this.prefixTextBold = z;
    }

    public final void setPrefixTextColor(int i) {
        this.prefixTextColor = i;
    }

    public final void setPrefixTextSizeRatio(float f) {
        this.prefixTextSizeRatio = f;
    }

    public final void setPriceBold(boolean z) {
        this.priceBold = z;
    }

    public final void setPriceDecimalTextSizeRatio(float f) {
        this.priceDecimalTextSizeRatio = f;
    }

    public final void setPriceInFen(Long l) {
        this.priceInFen = l;
    }

    public final void setPriceInFenMax(Long l) {
        this.priceInFenMax = l;
    }

    public final void setPriceInString(String str) {
        this.priceInString = str;
    }

    public final void setPriceShadow(C321050CbU c321050CbU) {
        this.priceShadow = c321050CbU;
    }

    public final void setPriceTextColor(int i) {
        this.priceTextColor = i;
    }

    public final void setPriceType(int i) {
        this.priceType = i;
    }

    public final void setPriceTypeface(Typeface typeface) {
        this.priceTypeface = typeface;
    }

    public final void setShowStrikeThrough(boolean z) {
        this.showStrikeThrough = z;
    }

    public final void setStrikeRange(C321000CbP c321000CbP) {
        this.strikeRange = c321000CbP;
    }

    public final void setStrikeThroughColor(int i) {
        this.strikeThroughColor = i;
    }

    public final void setStrikeThroughThickness(float f) {
        this.strikeThroughThickness = f;
    }

    public final void setSuffixAlignOffset(float f) {
        this.suffixAlignOffset = f;
    }

    public final void setSuffixText(String str) {
        this.suffixText = str;
    }

    public final void setSuffixTextBold(boolean z) {
        this.suffixTextBold = z;
    }

    public final void setSuffixTextColor(int i) {
        this.suffixTextColor = i;
    }

    public final void setSuffixTextIcon(Drawable drawable) {
        this.suffixTextIcon = drawable;
    }

    public final void setSuffixTextMarginLeft(int i) {
        this.suffixTextMarginLeft = i;
    }

    public final void setSuffixTextSizeRatio(float f) {
        this.suffixTextSizeRatio = f;
    }

    public final void setTwoDecimalPlaces(boolean z) {
        this.twoDecimalPlaces = z;
    }

    public final void setYuanSymbolBold(boolean z) {
        this.yuanSymbolBold = z;
    }

    public final void setYuanSymbolMarginRight(int i) {
        this.yuanSymbolMarginRight = i;
    }

    public final void setYuanSymbolTextSizeRatio(float f) {
        this.yuanSymbolTextSizeRatio = f;
    }

    public PriceBuilder(TextView textView, float f, Long l, String str, int i, float f2, boolean z, boolean z2, float f3, boolean z3, int i2, boolean z4, int i3, float f4, String str2, boolean z5, float f5, int i4, int i5, float f6, String str3, boolean z6, float f7, int i6, int i7, float f8, Drawable drawable, Long l2, C321050CbU c321050CbU, boolean z7, int i8, boolean z8, boolean z9, Typeface typeface, int i9) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.textView = textView;
        this.basePriceTextSize = f;
        this.priceInFen = l;
        this.priceInString = str;
        this.priceTextColor = i;
        this.priceDecimalTextSizeRatio = f2;
        this.priceBold = z;
        this.hideYuanSymbol = z2;
        this.yuanSymbolTextSizeRatio = f3;
        this.yuanSymbolBold = z3;
        this.yuanSymbolMarginRight = i2;
        this.showStrikeThrough = z4;
        this.strikeThroughColor = i3;
        this.strikeThroughThickness = f4;
        this.prefixText = str2;
        this.prefixTextBold = z5;
        this.prefixTextSizeRatio = f5;
        this.prefixTextColor = i4;
        this.prefixMarginRight = i5;
        this.prefixAlignOffset = f6;
        this.suffixText = str3;
        this.suffixTextBold = z6;
        this.suffixTextSizeRatio = f7;
        this.suffixTextMarginLeft = i6;
        this.suffixTextColor = i7;
        this.suffixAlignOffset = f8;
        this.suffixTextIcon = drawable;
        this.priceInFenMax = l2;
        this.priceShadow = c321050CbU;
        this.autoResize = z7;
        this.maxWidth = i8;
        this.hasComma = z8;
        this.twoDecimalPlaces = z9;
        this.priceTypeface = typeface;
        this.priceType = i9;
    }
}
