package X;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.TypefaceEmojiRasterizer;

/* renamed from: X.1EpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2297241EpD extends ReplacementSpan {
    public final TypefaceEmojiRasterizer b;
    public final Paint.FontMetricsInt a = new Paint.FontMetricsInt();
    public short c = -1;
    public float d = 1.0f;

    public AbstractC2297241EpD(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        Preconditions.checkNotNull(typefaceEmojiRasterizer, "rasterizer cannot be null");
        this.b = typefaceEmojiRasterizer;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        short s;
        paint.getFontMetricsInt(this.a);
        Paint.FontMetricsInt fontMetricsInt2 = this.a;
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C2297321EpL c2297321EpLLIZJ = this.b.LIZJ();
        int iLIZ = c2297321EpLLIZJ.LIZ(14);
        short s2 = 0;
        if (iLIZ != 0) {
            s = c2297321EpLLIZJ.LIZIZ.getShort(iLIZ + c2297321EpLLIZJ.LIZ);
        } else {
            s = 0;
        }
        this.d = fAbs / s;
        C2297321EpL c2297321EpLLIZJ2 = this.b.LIZJ();
        int iLIZ2 = c2297321EpLLIZJ2.LIZ(14);
        if (iLIZ2 != 0) {
            c2297321EpLLIZJ2.LIZIZ.getShort(iLIZ2 + c2297321EpLLIZJ2.LIZ);
        }
        C2297321EpL c2297321EpLLIZJ3 = this.b.LIZJ();
        int iLIZ3 = c2297321EpLLIZJ3.LIZ(12);
        if (iLIZ3 != 0) {
            s2 = c2297321EpLLIZJ3.LIZIZ.getShort(iLIZ3 + c2297321EpLLIZJ3.LIZ);
        }
        short s3 = (short) (s2 * this.d);
        this.c = s3;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return s3;
    }
}
