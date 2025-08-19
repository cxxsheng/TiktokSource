package com.android.ttcjpaysdk.base.ktextension;

import android.text.TextPaint;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class TextViewExtKt {
    public static final float measureTextWidth(TextView textView) {
        String string;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        TextPaint paint = textView.getPaint();
        CharSequence text = textView.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        return paint.measureText(string);
    }

    public static final void setTextSizeInDip(TextView textView, float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(1, f);
    }

    public static final void showText(TextView textView, String text) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        if (!StringsKt__StringsKt.isBlank(text)) {
            str = text;
        } else {
            str = "";
        }
        textView.setText(str);
        if (!StringsKt__StringsKt.isBlank(text)) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public static final void showColorText(TextView textView, String text, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        showText(textView, text);
        textView.setTextColor(i);
    }
}
