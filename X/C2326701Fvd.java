package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.style.ReplacementSpan;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fvd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326701Fvd implements InterfaceC2326831Fvq<C2326801Fvn> {
    public final Function1<String, Bitmap> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2326701Fvd(Function1<? super String, Bitmap> getBitmap) {
        Intrinsics.checkNotNullParameter(getBitmap, "getBitmap");
        this.LIZ = getBitmap;
    }

    @Override // X.InterfaceC2326831Fvq
    public final SpannableStringBuilder LIZ(InterfaceC2326691Fvc interfaceC2326691Fvc, SpannableStringBuilder builder) {
        C2326801Fvn inLine = (C2326801Fvn) interfaceC2326691Fvc;
        Intrinsics.checkNotNullParameter(inLine, "inLine");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i = inLine.LIZ;
        int i2 = inLine.LIZIZ;
        if (i >= 0 && i < i2 && i2 <= builder.length()) {
            final ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, inLine, 26);
            builder.setSpan(new ReplacementSpan(aLambdaS575S0200000_50) { // from class: X.04DM
                public final Function0<Bitmap> a;
                public Bitmap b;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS575S0200000_50, "getBitmap");
                    this.a = aLambdaS575S0200000_50;
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Bitmap bitmapInvoke = this.a.invoke();
                    this.b = bitmapInvoke;
                    if (bitmapInvoke == null) {
                        return 0;
                    }
                    return bitmapInvoke.getWidth();
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Bitmap bitmap = this.b;
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    canvas.drawBitmap(bitmap, f, i5 + (((i7 - i5) - bitmap.getHeight()) / 2) + C047S.LIZ(1), paint);
                }
            }, i, i2, 33);
            this.LIZ.invoke(inLine.LIZJ);
        }
        return builder;
    }
}
