package com.bytedance.android.ec.core.widget.price;

import X.C321000CbP;
import X.C321050CbU;
import X.C837600Wmh;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Locale;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class PriceFormatter {
    public static final PriceFormatter INSTANCE = new PriceFormatter();

    private final String retrievePriceIntegerText(String str) {
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
            return str;
        }
        String strSubstring = str.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final boolean isRange(Long... lArr) {
        if (ArraysKt___ArraysKt.filterNotNull(lArr).size() >= 2) {
            Long l = lArr[0];
            if (l != null) {
                long jLongValue = l.longValue();
                Long l2 = lArr[1];
                if (l2 != null) {
                    if (jLongValue < l2.longValue()) {
                        return true;
                    }
                    return false;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        return false;
    }

    private final String retrievePriceDecimalText(String str) {
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
            String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0005  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long convertPriceFromStringToLong(java.lang.String r7) {
        /*
            r5 = 0
            if (r7 == 0) goto L5
            goto L8
        L5:
            r0 = 0
            goto L22
        L8:
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L5
            java.math.BigDecimal r2 = new java.math.BigDecimal     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L2a
            java.math.BigDecimal r1 = new java.math.BigDecimal     // Catch: java.lang.Throwable -> L2a
            r0 = 100
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2a
            java.math.BigDecimal r0 = r2.multiply(r1)     // Catch: java.lang.Throwable -> L2a
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L2a
        L22:
            java.lang.Long r1 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L2a
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2a
            goto L3d
        L2a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.w.pri23.pri24"
            java.lang.String r0 = "con1pri1fstrtlon"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L3d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L44
            r1 = 0
        L44:
            java.lang.Long r1 = (java.lang.Long) r1
            if (r1 == 0) goto L4d
            long r5 = r1.longValue()
            return r5
        L4d:
            java.lang.String r0 = "price is illegal, it is "
            java.lang.String r0 = O.O.C(r0, r7)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.widget.price.PriceFormatter.convertPriceFromStringToLong(java.lang.String):long");
    }

    @JvmStatic
    public static final Spanned formatPrice(PriceBuilder priceBuilder) {
        boolean z;
        String strConvertPriceFromLongToString;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        Long priceInFen = priceBuilder.getPriceInFen();
        if (priceInFen != null) {
            long jLongValue = priceInFen.longValue();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String prefixText = priceBuilder.getPrefixText();
            if (prefixText != null && prefixText.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                SpannableString spannableString = new SpannableString(priceBuilder.getPrefixText());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(priceBuilder.getPrefixTextColor()), 0, spannableString.length(), 17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new RelativeSizeSpan(priceBuilder.getPrefixTextSizeRatio()), 0, spannableString.length(), 17);
                if (priceBuilder.getPrefixTextBold()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, spannableString.length(), 17);
                }
                if (priceBuilder.getPrefixAlignOffset() > 0.0f) {
                    final float prefixAlignOffset = priceBuilder.getPrefixAlignOffset();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new MetricAffectingSpan(prefixAlignOffset) { // from class: X.0XCx
                        public final float a;

                        {
                            this.a = prefixAlignOffset;
                        }

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                            textPaint.baselineShift += (int) ((textPaint.ascent() + textPaint.descent()) * this.a);
                        }

                        @Override // android.text.style.MetricAffectingSpan
                        public final void updateMeasureState(TextPaint textPaint) {
                            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                            textPaint.baselineShift += (int) ((textPaint.ascent() + textPaint.descent()) * this.a);
                        }
                    }, 0, spannableString.length(), 17);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                SpannableString spannableString2 = new SpannableString(" ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new C837600Wmh(priceBuilder.getPrefixMarginRight()), 0, spannableString2.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString2);
            }
            int length = spannableStringBuilder.length();
            if (!priceBuilder.getHideYuanSymbol()) {
                SpannableString spannableString3 = new SpannableString("¥");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new ForegroundColorSpan(priceBuilder.getPriceTextColor()), 0, spannableString3.length(), 17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new RelativeSizeSpan(priceBuilder.getYuanSymbolTextSizeRatio()), 0, spannableString3.length(), 17);
                if (priceBuilder.getYuanSymbolBold()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new StyleSpan(1), 0, spannableString3.length(), 17);
                }
                spannableStringBuilder.append((CharSequence) spannableString3);
                SpannableString spannableString4 = new SpannableString(" ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString4, new C837600Wmh(priceBuilder.getYuanSymbolMarginRight()), 0, spannableString4.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString4);
            }
            String priceInString = priceBuilder.getPriceInString();
            if (priceInString == null || (strConvertPriceFromLongToString = StringUtilsKt.takeIfNotEmpty(priceInString)) == null) {
                strConvertPriceFromLongToString = INSTANCE.convertPriceFromLongToString(jLongValue, priceBuilder.getTwoDecimalPlaces(), priceBuilder.getPriceInFenMax(), priceBuilder.getPriceType());
            }
            PriceFormatter priceFormatter = INSTANCE;
            String strRetrievePriceIntegerText = priceFormatter.retrievePriceIntegerText(strConvertPriceFromLongToString);
            if (priceBuilder.getHasComma() && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strRetrievePriceIntegerText)) != null) {
                strRetrievePriceIntegerText = String.format("%,d", Arrays.copyOf(new Object[]{longOrNull}, 1));
                Intrinsics.checkNotNullExpressionValue(strRetrievePriceIntegerText, "format(...)");
            }
            String strRetrievePriceDecimalText = priceFormatter.retrievePriceDecimalText(strConvertPriceFromLongToString);
            SpannableString spannableString5 = new SpannableString(strRetrievePriceIntegerText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString5, new ForegroundColorSpan(priceBuilder.getPriceTextColor()), 0, spannableString5.length(), 17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString5, new RelativeSizeSpan(1.0f), 0, spannableString5.length(), 17);
            final C321050CbU priceShadow = priceBuilder.getPriceShadow();
            if (priceShadow != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString5, new CharacterStyle(priceShadow) { // from class: X.0DcQ
                    public final C321050CbU LIZ;

                    {
                        Intrinsics.checkNotNullParameter(priceShadow, "shadow");
                        this.LIZ = priceShadow;
                    }

                    @Override // android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        if (textPaint != null) {
                            C321050CbU c321050CbU = this.LIZ;
                            textPaint.setShadowLayer(c321050CbU.LIZ, c321050CbU.LIZIZ, c321050CbU.LIZJ, c321050CbU.LIZLLL);
                        }
                    }
                }, 0, spannableString5.length(), 17);
            }
            if (priceBuilder.getPriceBold()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString5, new StyleSpan(1), 0, spannableString5.length(), 17);
            }
            Typeface priceTypeface = priceBuilder.getPriceTypeface();
            if (priceTypeface != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString5, new PriceTypefaceSpan(priceTypeface, priceBuilder.getPriceBold()), 0, spannableString5.length(), 17);
            }
            spannableStringBuilder.append((CharSequence) spannableString5);
            if (strRetrievePriceDecimalText.length() > 0) {
                SpannableString spannableString6 = new SpannableString(strRetrievePriceDecimalText);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString6, new ForegroundColorSpan(priceBuilder.getPriceTextColor()), 0, spannableString6.length(), 17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString6, new RelativeSizeSpan(priceBuilder.getPriceDecimalTextSizeRatio()), 0, spannableString6.length(), 17);
                if (priceBuilder.getPriceBold()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString6, new StyleSpan(1), 0, spannableString6.length(), 17);
                }
                Typeface priceTypeface2 = priceBuilder.getPriceTypeface();
                if (priceTypeface2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString6, new PriceTypefaceSpan(priceTypeface2, priceBuilder.getPriceBold()), 0, spannableString6.length(), 17);
                }
                spannableStringBuilder.append((CharSequence) spannableString6);
                final C321050CbU priceShadow2 = priceBuilder.getPriceShadow();
                if (priceShadow2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString6, new CharacterStyle(priceShadow2) { // from class: X.0DcQ
                        public final C321050CbU LIZ;

                        {
                            Intrinsics.checkNotNullParameter(priceShadow2, "shadow");
                            this.LIZ = priceShadow2;
                        }

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            if (textPaint != null) {
                                C321050CbU c321050CbU = this.LIZ;
                                textPaint.setShadowLayer(c321050CbU.LIZ, c321050CbU.LIZIZ, c321050CbU.LIZJ, c321050CbU.LIZLLL);
                            }
                        }
                    }, 0, spannableString6.length(), 17);
                }
            }
            priceBuilder.setStrikeRange(new C321000CbP(length, spannableStringBuilder.length()));
            String suffixText = priceBuilder.getSuffixText();
            if (suffixText != null && suffixText.length() > 0) {
                Drawable suffixTextIcon = priceBuilder.getSuffixTextIcon();
                if (suffixTextIcon != null) {
                    SpannableString spannableString7 = new SpannableString(" ");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString7, new C837600Wmh(ECDensityUtil.INSTANCE.getDp(2)), 0, spannableString7.length(), 17);
                    spannableStringBuilder.append((CharSequence) spannableString7);
                    suffixTextIcon.setBounds(0, 0, suffixTextIcon.getIntrinsicWidth(), suffixTextIcon.getIntrinsicHeight());
                    SpannableString spannableString8 = new SpannableString(" ");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString8, new ImageSpan(suffixTextIcon, 1), 0, spannableString8.length(), 17);
                    spannableStringBuilder.append((CharSequence) spannableString8);
                }
                SpannableString spannableString9 = new SpannableString(" ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString9, new C837600Wmh(priceBuilder.getSuffixTextMarginLeft()), 0, spannableString9.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString9);
                SpannableString spannableString10 = new SpannableString(priceBuilder.getSuffixText());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString10, new ForegroundColorSpan(priceBuilder.getSuffixTextColor()), 0, spannableString10.length(), 17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString10, new RelativeSizeSpan(priceBuilder.getSuffixTextSizeRatio()), 0, spannableString10.length(), 17);
                if (priceBuilder.getSuffixTextBold()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString10, new StyleSpan(1), 0, spannableString10.length(), 17);
                }
                if (priceBuilder.getSuffixAlignOffset() > 0.0f) {
                    final float f = 0.15f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString10, new MetricAffectingSpan(f) { // from class: X.0XCx
                        public final float a;

                        {
                            this.a = f;
                        }

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                            textPaint.baselineShift += (int) ((textPaint.ascent() + textPaint.descent()) * this.a);
                        }

                        @Override // android.text.style.MetricAffectingSpan
                        public final void updateMeasureState(TextPaint textPaint) {
                            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                            textPaint.baselineShift += (int) ((textPaint.ascent() + textPaint.descent()) * this.a);
                        }
                    }, 0, spannableString10.length(), 17);
                }
                spannableStringBuilder.append((CharSequence) spannableString10);
            }
            return spannableStringBuilder;
        }
        return new SpannableString("");
    }

    public final String toPrice(long j, boolean z) {
        if (z) {
            String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            String str2 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        String str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    private final String convertPriceFromLongToString(long j, boolean z, Long l, int i) {
        if ((isRange(Long.valueOf(j), l) || i != 0) && l != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(toPrice(j, z));
            sb.append('-');
            sb.append(toPrice(l.longValue(), z));
            return StringBuilderCache.release(sb);
        }
        return toPrice(j, z);
    }
}
