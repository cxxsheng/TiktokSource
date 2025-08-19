package X;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import com.ss.android.vesdk.model.BefTextLayout;

/* renamed from: X.0vtU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1763930vtU {
    public final TextPaint LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final float LJI;
    public int LJII;

    public C1763930vtU(BefTextLayout befTextLayout) {
        this.LIZIZ = befTextLayout.getLineWidth();
        this.LIZJ = befTextLayout.getLineCount();
        this.LJI = befTextLayout.getLineHeight();
        this.LIZLLL = befTextLayout.getSplit();
        this.LJFF = befTextLayout.getCharSize();
        this.LJ = befTextLayout.getBackColor();
        long textColor = befTextLayout.getTextColor();
        String familyName = befTextLayout.getFamilyName();
        TextPaint textPaint = new TextPaint();
        this.LIZ = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(befTextLayout.getCharSize());
        textPaint.setTypeface(Typeface.create(familyName, 0));
        int i = (int) textColor;
        textPaint.setColor(((i << 24) & ViewCompat.MEASURED_STATE_MASK) | ((i >> 8) & ViewCompat.MEASURED_SIZE_MASK));
        textPaint.setLetterSpacing(befTextLayout.getLetterSpacing());
        textPaint.setTextAlign(Paint.Align.LEFT);
    }
}
