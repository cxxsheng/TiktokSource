package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import java.util.List;

/* renamed from: X.0T0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744040T0l {
    public Context LIZ;
    public Bitmap LJFF;
    public Paint LJI;
    public List<TextStickerTextWrap> LJIIIIZZ;
    public TextStickerString[] LJIIIZ;
    public float LJIIJ;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJJLI;
    public float LJIL;
    public float LJJII;
    public String LJJIII;
    public Path LJJIIJ;
    public C744030T0k LJJIIJZLJL;
    public float LJJIIZ;
    public float LJJIIZI;
    public boolean LJJIJ;
    public float LJJIJIIJIL;
    public float LJJIJL;
    public RectF[] LJJIJLIJ;
    public final RectF LIZIZ = new RectF();
    public final RectF LIZJ = new RectF();
    public final Rect LIZLLL = new Rect();
    public final RectF LJ = new RectF();
    public int LJII = 0;
    public int LJIIJJI = 20;
    public int LJIILJJIL = 0;
    public int LJIILL = 0;
    public int LJIILLIIL = 0;
    public int LJIJI = 20;
    public int LJIJJ = 10;
    public final TextPaint LJJ = new TextPaint();
    public final Paint LJJI = new Paint();
    public final Paint LJJIFFI = new Paint(2);
    public boolean LJJIJIIJI = false;
    public boolean LJJIJIL = false;

    public final RectF LIZLLL() {
        RectF rectF = new RectF();
        rectF.set(this.LIZIZ);
        float f = rectF.left;
        int i = this.LJIJI;
        rectF.set(f - i, rectF.top - i, rectF.right + i, rectF.bottom + i);
        return rectF;
    }

    public C744040T0l() {
        new Paint.FontMetrics();
    }

    public final PointF[] LIZJ() {
        PointF[] pointFArr = new PointF[4];
        RectF rectF = this.LIZIZ;
        int i = 0;
        pointFArr[0] = new PointF(rectF.left, rectF.top);
        RectF rectF2 = this.LIZIZ;
        pointFArr[1] = new PointF(rectF2.right, rectF2.top);
        RectF rectF3 = this.LIZIZ;
        pointFArr[2] = new PointF(rectF3.right, rectF3.bottom);
        RectF rectF4 = this.LIZIZ;
        pointFArr[3] = new PointF(rectF4.left, rectF4.bottom);
        float radians = (float) Math.toRadians(this.LJJIJIIJIL);
        do {
            pointFArr[i] = C733580SjJ.LIZIZ(this.LIZIZ.centerX(), this.LIZIZ.centerY(), radians, pointFArr[i]);
            i++;
        } while (i < 4);
        return pointFArr;
    }

    public final void LJI(int i) {
        float f = i;
        this.LJIIJ = f;
        float fLIZIZ = f / C04AB.LIZIZ(this.LJJIIJZLJL.getContext(), 28.0f);
        this.LJIIL = (int) (C04AB.LIZ(this.LJJIIJZLJL.getContext(), 8.0f) * fLIZIZ);
        this.LJIILIIL = (int) (C04AB.LIZ(this.LJJIIJZLJL.getContext(), 3.0f) * fLIZIZ);
        this.LJIJJLI = (int) (C04AB.LIZ(this.LJJIIJZLJL.getContext(), 5.0f) * fLIZIZ);
    }

    public final void LJII(int i) {
        String str;
        if (this.LJJIJIIJI) {
            this.LJJ.setColor(-1);
            this.LJJ.setShadowLayer(12.0f, 0.0f, 0.0f, i);
            return;
        }
        if (this.LJJIIJZLJL.getCurMode() == TextStickerEditText.FillMode.MODE_TEXT_COLOR && (str = this.LJJIII) != null && !str.equals("MFXiaYing_Noncommercial-Regular.ttf")) {
            this.LJJ.setShadowLayer(C04AB.LIZ(this.LIZ, 2.0f), 0.0f, C04AB.LIZ(this.LIZ, 1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
        } else {
            this.LJJ.setShadowLayer(0.0f, 0.0f, 0.0f, i);
        }
        this.LJJ.setColor(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r1 != null) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.util.List<com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap> r8) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C744040T0l.LJFF(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r15, boolean r16, int r17, com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode r18) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C744040T0l.LJ(java.lang.String, boolean, int, com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode):void");
    }

    public final void LIZIZ(Canvas canvas, List<InteractTextStructWrap> list, String str, float f, float f2) {
        char c;
        float fLJIIJ = f;
        if (!C744300T1l.LJIILIIL(str.length(), list)) {
            LIZ(canvas, str, 0, str.length(), fLJIIJ, f2, this.LJJ);
            canvas.drawText(str, fLJIIJ, f2, this.LJJ);
            return;
        }
        int end = 0;
        for (int i = 0; i < list.size(); i++) {
            InteractTextStructWrap interactTextStructWrap = list.get(i);
            if (interactTextStructWrap.getRange().isValid(str.length())) {
                if (end < interactTextStructWrap.getRange().getStart()) {
                    LIZ(canvas, str, end, interactTextStructWrap.getRange().getStart(), fLJIIJ, f2, this.LJJ);
                    canvas.drawText(str, end, interactTextStructWrap.getRange().getStart(), fLJIIJ, f2, (Paint) this.LJJ);
                    fLJIIJ += C744300T1l.LJIIJ(this.LJJ, str, end, interactTextStructWrap.getRange().getStart());
                }
                int start = interactTextStructWrap.getRange().getStart();
                int end2 = interactTextStructWrap.getRange().getEnd();
                if (start < str.length() && str.charAt(start) == ' ') {
                    int i2 = start + 1;
                    c = ' ';
                    canvas.drawText(str, start, i2, fLJIIJ, f2, (Paint) this.LJJ);
                    fLJIIJ += C744300T1l.LJIIJ(this.LJJ, str, start, i2);
                    start = i2;
                } else {
                    c = ' ';
                }
                if (start < str.length() && str.charAt(start) == '_') {
                    this.LJ.offsetTo(fLJIIJ, ((((this.LJJ.getFontMetricsInt().descent + f2) + f2) + this.LJJ.getFontMetricsInt().ascent) / 2.0f) - (this.LJ.height() / 2.0f));
                    canvas.drawBitmap(this.LJFF, this.LIZLLL, this.LJ, this.LJJIFFI);
                    fLJIIJ += this.LJ.width() + this.LJIL;
                    start++;
                }
                int i3 = end2 - 1;
                if (str.charAt(i3) == c) {
                    end2 = i3;
                }
                if (start < end2) {
                    LIZ(canvas, str, start, end2, fLJIIJ, f2, this.LJJ);
                    this.LJJ.setUnderlineText(true);
                    canvas.drawText(str, start, end2, fLJIIJ, f2, (Paint) this.LJJ);
                    this.LJJ.setUnderlineText(false);
                    fLJIIJ += C744300T1l.LJIIJ(this.LJJ, str, start, end2);
                }
                if (end2 < interactTextStructWrap.getRange().getEnd()) {
                    canvas.drawText(str, end2, end2 + 1, fLJIIJ, f2, (Paint) this.LJJ);
                    fLJIIJ += C744300T1l.LJIIJ(this.LJJ, str, end2, r4);
                }
                end = interactTextStructWrap.getRange().getEnd();
            }
        }
        if (end < str.length()) {
            LIZ(canvas, str, end, str.length(), fLJIIJ, f2, this.LJJ);
            canvas.drawText(str, end, str.length(), fLJIIJ, f2, (Paint) this.LJJ);
        }
    }

    public final void LIZ(Canvas canvas, String str, int i, int i2, float f, float f2, Paint paint) {
        if (this.LJJIJIL) {
            for (TextStickerTextWrap textStickerTextWrap : this.LJJIIJZLJL.getTextWrapList()) {
                if (textStickerTextWrap != null && !TextUtils.isEmpty(textStickerTextWrap.getText())) {
                    int color = paint.getColor();
                    paint.setColor(C734370Ska.LIZ(color));
                    Paint.Style style = paint.getStyle();
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    Paint.Cap strokeCap = paint.getStrokeCap();
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    Paint.Join strokeJoin = paint.getStrokeJoin();
                    paint.setStrokeJoin(Paint.Join.ROUND);
                    float strokeWidth = paint.getStrokeWidth();
                    paint.setStrokeWidth(this.LJJIJL);
                    canvas.drawText(str, i, i2, f, f2, (Paint) this.LJJ);
                    paint.setColor(color);
                    paint.setStyle(style);
                    paint.setStrokeCap(strokeCap);
                    paint.setStrokeJoin(strokeJoin);
                    paint.setStrokeWidth(strokeWidth);
                    return;
                }
            }
        }
    }
}
