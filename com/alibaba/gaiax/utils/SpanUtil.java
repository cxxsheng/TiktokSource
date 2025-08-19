package com.alibaba.gaiax.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.render.view.basic.GXText;
import com.alibaba.gaiax.render.view.basic.richtext.ImageInfo;
import com.alibaba.gaiax.render.view.basic.richtext.RangeInfo;
import com.alibaba.gaiax.render.view.basic.richtext.RichTextModel;
import com.alibaba.gaiax.render.view.basic.spannable.BitmapImageSpan;
import com.alibaba.gaiax.render.view.basic.spannable.ClickableNoStyleSpan;
import com.alibaba.gaiax.render.view.basic.spannable.ForegroundColorSpan;
import com.alibaba.gaiax.render.view.basic.spannable.ImagePlaceholderSpan;
import com.alibaba.gaiax.render.view.basic.spannable.NoStrikethroughSpan;
import com.alibaba.gaiax.render.view.basic.spannable.NoUnderlineSpan;
import com.alibaba.gaiax.render.view.basic.spannable.StrikethroughSpan;
import com.alibaba.gaiax.render.view.basic.spannable.SymbolOptSpan;
import com.alibaba.gaiax.render.view.basic.spannable.TagSpan;
import com.alibaba.gaiax.render.view.basic.spannable.TypefaceSpan;
import com.alibaba.gaiax.render.view.basic.spannable.UnderlineSpan;
import com.alibaba.gaiax.template.GXSize;
import com.alibaba.gaiax.template.GXStyleConvert;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes44.dex */
public final class SpanUtil {
    public static final SpanUtil INSTANCE = new SpanUtil();

    public static final class ImageCallback extends GXRegisterCenterApi.GXImageDownloadCallback {
        public final List<ImageInfo> images;
        public final int index;
        public final SpannableStringBuilder sb;
        public final GXText textView;

        @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXImageDownloadCallback
        public void onError() {
            if (!this.textView.containsTask(this)) {
                return;
            }
            int start = this.images.get(this.index).getStart() + this.index;
            int i = start + 1;
            Object[] spans = this.sb.getSpans(start, i, ImagePlaceholderSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "sb.getSpans(start, start…ceholderSpan::class.java)");
            for (Object obj : spans) {
                this.sb.removeSpan(obj);
            }
            this.sb.delete(start, i);
            this.textView.setText(this.sb, TextView.BufferType.NORMAL);
            this.textView.requestLayout();
        }

        @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXImageDownloadCallback
        public void onSuccess(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (!this.textView.containsTask(this)) {
                return;
            }
            ImageInfo imageInfo = this.images.get(this.index);
            int start = imageInfo.getStart() + this.index;
            int i = start + 1;
            Object[] spans = this.sb.getSpans(start, i, ImagePlaceholderSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "sb.getSpans(start, start…ceholderSpan::class.java)");
            for (Object obj : spans) {
                this.sb.removeSpan(obj);
            }
            this.sb.setSpan(SpanUtil.INSTANCE.makeImageSpan(imageInfo, bitmap, this.textView), start, i, 18);
            this.textView.setText(this.sb, TextView.BufferType.NORMAL);
            this.textView.requestLayout();
        }

        public ImageCallback(int i, SpannableStringBuilder sb, List<ImageInfo> images, GXText textView) {
            Intrinsics.checkNotNullParameter(sb, "sb");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(textView, "textView");
            this.index = i;
            this.sb = sb;
            this.images = images;
            this.textView = textView;
        }
    }

    public final BitmapImageSpan makeImageSpan(ImageInfo range, Bitmap bitmap, TextView textView) {
        int iDpToIntPx;
        int iDpToIntPx2;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Float width = range.getWidth();
        boolean z = false;
        if (width != null) {
            iDpToIntPx = GXSize.Companion.dpToIntPx(width.floatValue());
        } else {
            iDpToIntPx = 0;
        }
        Float height = range.getHeight();
        if (height != null) {
            iDpToIntPx2 = GXSize.Companion.dpToIntPx(height.floatValue());
        } else {
            iDpToIntPx2 = 0;
        }
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "textView.context");
        Float offset = range.getOffset();
        Float left_offset = range.getLeft_offset();
        Float right_offset = range.getRight_offset();
        Float corner_radius = range.getCorner_radius();
        if (iDpToIntPx2 == 0 || iDpToIntPx == 0) {
            z = true;
        }
        return new BitmapImageSpan(context, bitmap, iDpToIntPx, iDpToIntPx2, offset, left_offset, right_offset, corner_radius, z, BitmapImageSpan.Companion.getAnchorPoint(range.getAlign()));
    }

    public final void buildSpanForTextView(GXText textView, RichTextModel richTextModel, boolean z) {
        int iDpToIntPx;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(richTextModel, "richTextModel");
        textView.clearTask();
        float textSize = textView.getTextSize();
        String text = richTextModel.getText();
        if (text == null) {
            text = "";
        }
        List<RangeInfo> ranges = richTextModel.getRanges();
        List<ImageInfo> images = richTextModel.getImages();
        ArrayList arrayList = new ArrayList();
        for (Object obj : images) {
            if (((ImageInfo) obj).getStart() <= text.length()) {
                arrayList.add(obj);
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator<T>() { // from class: com.alibaba.gaiax.utils.SpanUtil$buildSpanForTextView$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ImageInfo) t2).getStart()), Integer.valueOf(((ImageInfo) t3).getStart()));
            }
        });
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        if (ranges.isEmpty() && listSortedWith.isEmpty()) {
            textView.setText(text, TextView.BufferType.NORMAL);
            return;
        }
        Iterator<T> it = ranges.iterator();
        while (it.hasNext()) {
            INSTANCE.addTextRange(spannableStringBuilder, (RangeInfo) it.next(), text, textSize, textView);
        }
        if (listSortedWith.isEmpty()) {
            textView.setText(spannableStringBuilder, TextView.BufferType.NORMAL);
            return;
        }
        Iterator it2 = CollectionsKt___CollectionsKt.reversed(listSortedWith).iterator();
        while (it2.hasNext()) {
            spannableStringBuilder.insert(((ImageInfo) it2.next()).getStart(), (CharSequence) "#");
        }
        int i = 0;
        for (Object obj2 : listSortedWith) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ImageInfo imageInfo = (ImageInfo) obj2;
            int start = imageInfo.getStart() + i;
            Float width = imageInfo.getWidth();
            if (width != null) {
                iDpToIntPx = GXSize.Companion.dpToIntPx(width.floatValue());
            } else {
                iDpToIntPx = 0;
            }
            spannableStringBuilder.setSpan(new ImagePlaceholderSpan(iDpToIntPx, imageInfo.getLeft_offset(), imageInfo.getRight_offset()), start, start + 1, 18);
            GXRegisterCenterApi.GXImageLoader imageLoader$GaiaX = GXRegisterCenter.Companion.getInstance().getImageLoader$GaiaX();
            if (imageLoader$GaiaX != null) {
                String strValueOf = String.valueOf(imageInfo.getUrl());
                ImageCallback imageCallback = new ImageCallback(i, spannableStringBuilder, listSortedWith, textView);
                textView.addTask(imageCallback);
                imageLoader$GaiaX.loadImage(strValueOf, imageCallback);
            }
            i = i2;
        }
        if (z || TextUtils.isEmpty(textView.getText())) {
            textView.setText(spannableStringBuilder, TextView.BufferType.NORMAL);
        }
    }

    private final void addTextRange(SpannableStringBuilder spannableStringBuilder, RangeInfo rangeInfo, String str, float f, GXText gXText) {
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        List list;
        Object noUnderlineSpan;
        Object noStrikethroughSpan;
        Integer start = rangeInfo.getStart();
        int i = 0;
        if (start != null) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(start.intValue(), str.length()), 0);
        } else {
            iCoerceAtLeast = 0;
        }
        Integer end = rangeInfo.getEnd();
        if (end != null) {
            iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(end.intValue(), str.length()), 0);
        } else {
            iCoerceAtLeast2 = 0;
        }
        if (iCoerceAtLeast > iCoerceAtLeast2) {
            return;
        }
        Float font_size = rangeInfo.getFont_size();
        List list2 = null;
        if (font_size != null && font_size.floatValue() > 0) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(GXSize.Companion.dpToIntPx(font_size.floatValue())), iCoerceAtLeast, iCoerceAtLeast2, 18);
        }
        String text_color = rangeInfo.getText_color();
        if (text_color != null) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(text_color)), iCoerceAtLeast, iCoerceAtLeast2, 18);
        }
        Boolean strike = rangeInfo.getStrike();
        if (strike != null) {
            if (strike.booleanValue()) {
                noStrikethroughSpan = new StrikethroughSpan();
            } else {
                noStrikethroughSpan = new NoStrikethroughSpan();
            }
            spannableStringBuilder.setSpan(noStrikethroughSpan, iCoerceAtLeast, iCoerceAtLeast2, 18);
        }
        Boolean underline = rangeInfo.getUnderline();
        if (underline != null) {
            if (underline.booleanValue()) {
                noUnderlineSpan = new UnderlineSpan();
            } else {
                noUnderlineSpan = new NoUnderlineSpan();
            }
            spannableStringBuilder.setSpan(noUnderlineSpan, iCoerceAtLeast, iCoerceAtLeast2, 18);
        }
        String font_weight = rangeInfo.getFont_weight();
        if (font_weight != null) {
            Typeface typefaceFontWeight = GXStyleConvert.Companion.getInstance().fontWeight(font_weight);
            if (typefaceFontWeight == null) {
                typefaceFontWeight = Typeface.DEFAULT;
            }
            Intrinsics.checkNotNullExpressionValue(typefaceFontWeight, "GXStyleConvert.instance.…t(it) ?: Typeface.DEFAULT");
            spannableStringBuilder.setSpan(new TypefaceSpan(typefaceFontWeight), iCoerceAtLeast, iCoerceAtLeast2, 18);
        }
        String schema = rangeInfo.getSchema();
        if (schema != null) {
            spannableStringBuilder.setSpan(new ClickableNoStyleSpan(schema), iCoerceAtLeast, iCoerceAtLeast2, 18);
        }
        String font_family = rangeInfo.getFont_family();
        if (font_family != null) {
            Typeface typefaceFontFamily = GXStyleConvert.Companion.getInstance().fontFamily(font_family);
            if (typefaceFontFamily == null) {
                typefaceFontFamily = Typeface.DEFAULT;
            }
            Intrinsics.checkNotNullExpressionValue(typefaceFontFamily, "GXStyleConvert.instance.…y(it) ?: Typeface.DEFAULT");
            spannableStringBuilder.setSpan(new TypefaceSpan(typefaceFontFamily), iCoerceAtLeast, iCoerceAtLeast2, 18);
        }
        if (rangeInfo.getTagInfo() != null && TagSpan.Companion.needBuildTagSpan(rangeInfo.getTagInfo())) {
            try {
                spannableStringBuilder.setSpan(new TagSpan(rangeInfo.getTagInfo()), iCoerceAtLeast, iCoerceAtLeast2, 18);
            } catch (IllegalArgumentException unused) {
            }
        }
        Boolean opt_symbol = rangeInfo.getOpt_symbol();
        if (opt_symbol != null && opt_symbol.booleanValue()) {
            String right_space_symbols = rangeInfo.getRight_space_symbols();
            if (right_space_symbols != null) {
                list = StringsKt___StringsKt.toList(right_space_symbols);
            } else {
                list = null;
            }
            String left_space_symbols = rangeInfo.getLeft_space_symbols();
            if (left_space_symbols != null) {
                list2 = StringsKt___StringsKt.toList(left_space_symbols);
            }
            ArrayList arrayList = new ArrayList();
            List list3 = StringsKt___StringsKt.toList(str);
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            for (Object obj : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                char cCharValue = ((Character) obj).charValue();
                if ((list != null && list.contains(Character.valueOf(cCharValue))) || (list2 != null && list2.contains(Character.valueOf(cCharValue)))) {
                    arrayList.add(Integer.valueOf(i2));
                    arrayList2.add(obj);
                }
                i2 = i3;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) next).intValue();
                Context context = gXText.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "textView.context");
                spannableStringBuilder.setSpan(new SymbolOptSpan(context, list2), iIntValue, iIntValue + 1, 18);
                i = i4;
            }
        }
    }
}
