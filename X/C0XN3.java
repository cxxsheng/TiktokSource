package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.text.style.ReplacementSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0XN3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XN3 extends ReplacementSpan {
    public final CharSequence a;
    public final int b;
    public final List<Pair<Integer, Integer>> c;
    public final int d;
    public final int e;
    public final int f;

    public C0XN3(CharSequence titleStr, int i, List<Pair<Integer, Integer>> toDeleteSpaceList, int i2, int i3) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        Intrinsics.checkNotNullParameter(toDeleteSpaceList, "toDeleteSpaceList");
        this.a = titleStr;
        this.b = i;
        this.c = toDeleteSpaceList;
        this.d = i2;
        this.e = i3;
        this.f = C0XN2.LIZ(2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        SpannableString spannableString;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        if (fontMetricsInt != null) {
            int i3 = fontMetricsInt.ascent;
            int i4 = this.e;
            int i5 = this.f;
            fontMetricsInt.ascent = i3 - (i4 + i5);
            fontMetricsInt.top -= i4 + i5;
            fontMetricsInt.descent += i4 - i5;
            fontMetricsInt.bottom += i4 - i5;
        }
        float fMeasureText = this.d;
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            fMeasureText += paint.measureText(this.a, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        }
        if ((text instanceof SpannableString) && (spannableString = (SpannableString) text) != null) {
            Object[] spans = spannableString.getSpans(i, i2, LeadingMarginSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "sb.getSpans(start, end, …ngMarginSpan::class.java)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : spans) {
                if (!(obj instanceof C2297581Epl) && !(obj instanceof C2297381EpR) && !(obj instanceof C0XN1)) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            int leadingMargin = 0;
            while (it2.hasNext()) {
                leadingMargin += ((LeadingMarginSpan) it2.next()).getLeadingMargin(false);
            }
            fMeasureText += leadingMargin;
        }
        return (int) RangesKt___RangesKt.coerceAtLeast(this.b - fMeasureText, 0.0f);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.drawText(text, i, i2, f, i4, paint);
    }
}
