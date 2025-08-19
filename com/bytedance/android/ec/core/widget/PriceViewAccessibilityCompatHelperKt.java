package com.bytedance.android.ec.core.widget;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PriceViewAccessibilityCompatHelperKt {
    public static final boolean _isNotEmpty(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public static final String asDescription(PriceView priceView) {
        Intrinsics.checkNotNullParameter(priceView, "<this>");
        StringBuilder sb = new StringBuilder();
        if (_isNotEmpty(priceView.getPrefixText())) {
            sb.append(priceView.getPrefixText());
        }
        String price = formatPrice(priceView.getPriceIntegerText(), priceView.getPriceDecimalText());
        if (_isNotEmpty(price) && price != null) {
            sb.append(price);
        }
        String price2 = formatPrice(priceView.getMaxPriceIntegerText(), priceView.getMaxPriceDecimalText());
        if (_isNotEmpty(price2) && price2 != null) {
            sb.append(price2);
        }
        if (_isNotEmpty(priceView.getExtraText())) {
            sb.append((CharSequence) sb);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String formatPrice(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (_isNotEmpty(str)) {
            sb.append(str);
        }
        if (_isNotEmpty(str2)) {
            if (sb.length() == 0) {
                sb.append("0");
            }
            sb.append(str2);
        }
        if (sb.length() > 0) {
            sb.append("元");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
