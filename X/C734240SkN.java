package X;

import Y.AComparatorS55S0000000_1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerDrawHandlerV2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734240SkN extends TextStickerDrawHandlerV2 {
    public List<? extends TextExtraStruct> LJJJJLI;
    public boolean LJJJJLL;
    public final int LJJJJZ;
    public final boolean LJJJJZI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C734240SkN(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJJJJLL = true;
        this.LJJJJZ = C689430QuI.LIZ(6);
        this.LJJJJZI = true;
    }

    @Override // com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerDrawHandlerV2
    public final void LIZJ(Canvas canvas, C734270SkQ model) {
        String strSubstring;
        String str;
        List listSortedWith;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(model, "model");
        LJII().setAlpha(this.LJJIZ);
        int size = model.LIZJ.size();
        RectF[] rectFArr = this.LJJ;
        if (size != 0 && rectFArr != null && size == rectFArr.length) {
            float f2 = LJII().getFontMetrics().descent;
            canvas.save();
            canvas.rotate(model.LIZ, LJI().centerX(), LJI().centerY());
            int i = 0;
            int i2 = 0;
            int length = 0;
            Float fValueOf = null;
            Float fValueOf2 = null;
            for (Object obj : model.LIZJ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) obj;
                int lastIndex = StringsKt__StringsKt.getLastIndex(str2);
                while (true) {
                    if (-1 < lastIndex) {
                        if (str2.charAt(lastIndex) != '\n') {
                            strSubstring = str2.substring(i, lastIndex + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            break;
                        }
                        lastIndex--;
                    } else {
                        strSubstring = "";
                        break;
                    }
                }
                RectF rectF = rectFArr[i2];
                float fLJ = rectF.left;
                float f3 = (rectF.bottom - f2) + this.LJIIIZ;
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(fLJ);
                }
                if (fValueOf2 == null) {
                    fValueOf2 = Float.valueOf(rectFArr[i2].top);
                }
                List<? extends TextExtraStruct> list = this.LJJJJLI;
                if (list != null && !list.isEmpty()) {
                    str = strSubstring;
                    List<? extends TextExtraStruct> list2 = this.LJJJJLI;
                    if (list2 != null) {
                        listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list2, new AComparatorS55S0000000_1(38));
                    } else {
                        listSortedWith = null;
                    }
                    Intrinsics.checkNotNull(listSortedWith);
                    int size2 = listSortedWith.size();
                    int i4 = 0;
                    int end = 0;
                    while (i4 < size2) {
                        TextExtraStruct textExtraStructM943clone = ((TextExtraStruct) listSortedWith.get(i4)).m943clone();
                        Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone, "clone(...)");
                        textExtraStructM943clone.setStart(textExtraStructM943clone.getStart() - length);
                        textExtraStructM943clone.setStart(Math.max(0, textExtraStructM943clone.getStart()));
                        textExtraStructM943clone.setEnd(textExtraStructM943clone.getEnd() - length);
                        textExtraStructM943clone.setEnd(Math.min(textExtraStructM943clone.getEnd(), str.length()));
                        int length2 = str.length();
                        if (length2 > 0 && textExtraStructM943clone.getStart() >= 0 && textExtraStructM943clone.getEnd() <= length2 && textExtraStructM943clone.getEnd() - textExtraStructM943clone.getStart() > 0) {
                            if (end < textExtraStructM943clone.getStart()) {
                                f = f3;
                                LJIILIIL(canvas, str, end, textExtraStructM943clone.getStart(), fLJ, f3, LJII());
                                canvas.drawText(str, end, textExtraStructM943clone.getStart(), fLJ, f, (Paint) LJII());
                                fLJ += C734650Sl2.LJ(LJII(), str, end, textExtraStructM943clone.getStart());
                            } else {
                                f = f3;
                            }
                            if (textExtraStructM943clone.getStart() < textExtraStructM943clone.getEnd()) {
                                LJIILIIL(canvas, str, textExtraStructM943clone.getStart(), textExtraStructM943clone.getEnd(), fLJ, f, LJII());
                                canvas.drawText(str, textExtraStructM943clone.getStart(), textExtraStructM943clone.getEnd(), fLJ, f, (Paint) LJII());
                                int start = textExtraStructM943clone.getStart();
                                int end2 = textExtraStructM943clone.getEnd();
                                TextPaint textPaintLJII = LJII();
                                if (this.LJJJJLL && str.length() != 0 && !this.LJJJJZI) {
                                    float strokeWidth = textPaintLJII.getStrokeWidth();
                                    textPaintLJII.setStrokeWidth(C05BW.LIZIZ(this.LIZ, 1.0f));
                                    canvas.drawLine(fLJ, f + LJII().getFontMetrics().descent, fLJ + C734650Sl2.LJ(LJII(), str, start, end2), f + LJII().getFontMetrics().descent, LJII());
                                    textPaintLJII.setStrokeWidth(strokeWidth);
                                }
                                fLJ += C734650Sl2.LJ(LJII(), str, textExtraStructM943clone.getStart(), textExtraStructM943clone.getEnd());
                            }
                            end = textExtraStructM943clone.getEnd();
                        } else {
                            f = f3;
                        }
                        i4++;
                        f3 = f;
                    }
                    if (end < str.length()) {
                        LJIILIIL(canvas, str, end, str.length(), fLJ, f3, LJII());
                        str = str;
                        canvas.drawText(str, end, str.length(), fLJ, f3, (Paint) LJII());
                    }
                } else {
                    str = strSubstring;
                    LJIILIIL(canvas, strSubstring, 0, strSubstring.length(), fLJ, f3, LJII());
                    canvas.drawText(strSubstring, fLJ, f3, LJII());
                }
                length += str.length();
                i2 = i3;
                i = 0;
            }
            int i5 = model.LJIILLIIL;
            int i6 = model.LJIIZILJ;
            if (i5 > 0 && i6 > 0) {
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.LIZ.getResources(), model.LJIILLIIL);
                Intrinsics.checkNotNull(fValueOf);
                float fFloatValue = fValueOf.floatValue();
                Intrinsics.checkNotNull(fValueOf2);
                canvas.drawBitmap(bitmapDecodeResource, fFloatValue, (fValueOf2.floatValue() - i6) - this.LJJJJZ, (Paint) null);
            }
            canvas.restore();
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerDrawHandlerV2
    public final void LJIIJJI(float f, float f2, C734270SkQ model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJIIJJI(f, f2, model);
        this.LJJJJLI = model.LJIIJ;
    }

    public final void LJIILIIL(Canvas canvas, String str, int i, int i2, float f, float f2, Paint paint) {
        if (this.LJIIL && str.length() != 0) {
            int color = paint.getColor();
            paint.setColor(C734370Ska.LIZ(color));
            Paint.Style style = paint.getStyle();
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            Paint.Cap strokeCap = paint.getStrokeCap();
            paint.setStrokeCap(Paint.Cap.ROUND);
            Paint.Join strokeJoin = paint.getStrokeJoin();
            paint.setStrokeJoin(Paint.Join.ROUND);
            float strokeWidth = paint.getStrokeWidth();
            paint.setStrokeWidth(this.LJII);
            canvas.drawText(str, i, i2, f, f2, (Paint) LJII());
            paint.setColor(color);
            paint.setStyle(style);
            paint.setStrokeCap(strokeCap);
            paint.setStrokeJoin(strokeJoin);
            paint.setStrokeWidth(strokeWidth);
        }
    }
}
