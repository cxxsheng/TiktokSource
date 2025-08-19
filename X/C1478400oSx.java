package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ReplacementSpan;
import android.text.style.StyleSpan;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478400oSx implements InterfaceC1478430oT0 {
    public final SpannableStringBuilder LIZ;

    public C1478400oSx(SpannableStringBuilder target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
    }

    @Override // X.InterfaceC1478430oT0
    public final C1478400oSx LIZ(Function1 builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        LIZIZ(new StyleSpan(2), builderAction);
        return this;
    }

    @Override // X.InterfaceC1478430oT0
    public final C1478400oSx LIZJ(Function1 builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        LIZIZ(new StyleSpan(1), builderAction);
        return this;
    }

    @Override // X.InterfaceC1478430oT0
    public final C1478400oSx append(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ.append(text);
        return this;
    }

    public final C1478400oSx LIZLLL(int i, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        LIZIZ(new AbsoluteSizeSpan(i, true), builderAction);
        return this;
    }

    @Override // X.InterfaceC1478430oT0
    public final C1478400oSx LIZIZ(Object span, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        int length = this.LIZ.length();
        builderAction.invoke(this);
        SpannableStringBuilder spannableStringBuilder = this.LIZ;
        spannableStringBuilder.setSpan(span, length, spannableStringBuilder.length(), 17);
        return this;
    }

    public final C1478400oSx LJ(final int i, final int i2, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        LIZIZ(new ReplacementSpan(i, i2) { // from class: X.048f
            public final int a;
            public final Paint b;

            {
                this.a = i;
                Paint paint = new Paint();
                paint.setColor(i2);
                paint.setStyle(Paint.Style.FILL);
                this.b = paint;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                return this.a;
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(paint, "paint");
                canvas.drawRect(f, i5, f + this.a, i7, this.b);
            }
        }, builderAction);
        return this;
    }
}
