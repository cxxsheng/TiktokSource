package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392540mET {
    public final C1392530mES LIZ;
    public final Paint LIZIZ;
    public float LIZJ;
    public char LIZLLL;
    public char LJ;
    public CharSequence LJFF;
    public float LJI;
    public float LJII;
    public double LJIIIIZZ;
    public int LJIIIZ;

    public final void LIZIZ() {
        float fMeasureText;
        C1392530mES c1392530mES = this.LIZ;
        char c = this.LJ;
        Paint textPaint = this.LIZIZ;
        c1392530mES.getClass();
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        if (c == 0) {
            fMeasureText = 0.0f;
        } else {
            Float f = c1392530mES.LIZIZ.get(Character.valueOf(c));
            if (f != null) {
                fMeasureText = f.floatValue();
            } else {
                fMeasureText = textPaint.measureText(String.valueOf(c));
                c1392530mES.LIZIZ.put(Character.valueOf(c), Float.valueOf(fMeasureText));
            }
        }
        this.LJII = fMeasureText;
        if (fMeasureText != 0.0f && this.LJ != '.') {
            fMeasureText = RangesKt___RangesKt.coerceAtLeast(this.LIZJ, fMeasureText);
        }
        this.LIZJ = fMeasureText;
    }

    public final void LIZJ(char c) {
        CharSequence charSequenceSubSequence;
        boolean z;
        int iIndexOf$default;
        this.LJ = c;
        char c2 = this.LIZLLL;
        if (c2 != c && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) "0123456789012345678", c2, 0, false, 6, (Object) null)) >= 0) {
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) "0123456789012345678", c, iIndexOf$default, false, 4, (Object) null);
            if (iIndexOf$default2 < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2);
                sb.append(c);
                charSequenceSubSequence = StringBuilderCache.release(sb);
                Intrinsics.checkNotNull(charSequenceSubSequence);
            } else {
                charSequenceSubSequence = "0123456789012345678".subSequence(iIndexOf$default, iIndexOf$default2 + 1);
            }
        } else {
            charSequenceSubSequence = "";
        }
        if (charSequenceSubSequence.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        float length = 1.0f;
        if (!z) {
            length = 1.0f / (charSequenceSubSequence.length() - 1);
        }
        this.LJI = length;
        this.LJIIIZ = 0;
        this.LJIIIIZZ = 0.0d;
        this.LJFF = charSequenceSubSequence;
        LIZIZ();
    }

    public C1392540mET(C1392530mES manager, Paint textPaint) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        this.LIZ = manager;
        this.LIZIZ = textPaint;
        this.LJFF = "";
        this.LJI = 1.0f;
        LIZIZ();
    }

    public final void LIZ(Canvas canvas, Character ch, float f) {
        char cCharValue;
        char[] cArr = new char[1];
        if (ch != null) {
            cCharValue = ch.charValue();
        } else {
            cCharValue = this.LJ;
        }
        cArr[0] = cCharValue;
        canvas.drawText(cArr, 0, 1, 0.0f, f, this.LIZIZ);
    }
}
