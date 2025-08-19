package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05DQ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05DQ {
    public static void LIZ(final TextView textView, String linkText, final int i, final Function1 clickActionOnLinkText, Function1 function1, int i2) {
        final float fApplyDimension;
        final Function1 function12 = function1;
        if ((i2 & 2) != 0) {
            fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = 0.0f;
        }
        if ((i2 & 16) != 0) {
            function12 = null;
        }
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(clickActionOnLinkText, "clickActionOnLinkText");
        CharSequence text = textView.getText();
        SpannableString spannableString = new SpannableString(text);
        Intrinsics.checkNotNull(text);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, linkText, 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            int length = linkText.length() + iIndexOf$default;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0534
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    clickActionOnLinkText.invoke(widget);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                    ds.setColor(i);
                }
            }, iIndexOf$default, length, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ReplacementSpan(fApplyDimension, i) { // from class: X.048i
                public final float a;
                public final int b;
                public final Rect c = new Rect();

                {
                    this.a = fApplyDimension;
                    this.b = i;
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    return MathKt__MathJVMKt.roundToInt(paint.measureText(charSequence, i3, i4) + (this.a * 2));
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    this.c.set((int) f, i5, (int) (paint.measureText(charSequence, i3, i4) + f + (this.a * 2)), i7);
                    paint.setColor(0);
                    canvas.drawRect(this.c, paint);
                    paint.setColor(this.b);
                    float f2 = f + this.a;
                    if (charSequence != null) {
                        canvas.drawText(charSequence, i3, i4, f2, i6, paint);
                    }
                }
            }, iIndexOf$default, length, 33);
            if (function12 != null) {
                if (iIndexOf$default > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.05DP
                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            function12.invoke(widget);
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            ds.setUnderlineText(false);
                            ds.setColor(textView.getCurrentTextColor());
                        }
                    }, 0, iIndexOf$default, 33);
                }
                if (length < text.length()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.05DR
                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            function12.invoke(widget);
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            ds.setUnderlineText(false);
                            ds.setColor(textView.getCurrentTextColor());
                        }
                    }, length, text.length() - 1, 33);
                }
            }
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHighlightColor(0);
            textView.setText(spannableString);
            return;
        }
        C1EI9.LIZIZ("debugging", "TextView.makeLink: Link text is not found in TextView.text", null);
        throw new IllegalArgumentException("TextView.makeLink: Link text is not found in TextView.text");
    }
}
