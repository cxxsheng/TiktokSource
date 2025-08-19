package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.widget.css.SlcCssParser;
import com.bytedance.android.ecom.arch.slice.render.widget.css.gradient.BgGradientInputInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895570zJo extends Drawable {
    public static boolean LJIILJJIL;
    public int LIZ;
    public Bitmap LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public List<C0DZ5> LJ;
    public BgGradientInputInfo LJFF;
    public C1895560zJn LJI;
    public Paint LJII;
    public Paint LJIIIIZZ;
    public Paint LJIIIZ;
    public Paint LJIIJ;
    public Paint LJIIJJI;
    public Rect LJIIL;
    public boolean LJIILIIL;

    static {
        new Object() { // from class: X.0CQT
        };
    }

    public final C1895560zJn LIZIZ() {
        C1895560zJn c1895560zJn = this.LJI;
        if (c1895560zJn == null) {
            C1895560zJn c1895560zJn2 = new C1895560zJn();
            this.LJI = c1895560zJn2;
            return c1895560zJn2;
        }
        return c1895560zJn;
    }

    public final Paint LIZJ() {
        Paint paint = this.LJIIIIZZ;
        if (paint == null) {
            Paint paint2 = new Paint(1);
            this.LJIIIIZZ = paint2;
            return paint2;
        }
        return paint;
    }

    public final Rect LIZLLL() {
        Rect rect = this.LJIIL;
        if (rect == null) {
            Rect rect2 = new Rect();
            this.LJIIL = rect2;
            return rect2;
        }
        return rect;
    }

    public final Paint LJ() {
        Paint paint = this.LJII;
        if (paint == null) {
            Paint paint2 = new Paint(6);
            this.LJII = paint2;
            return paint2;
        }
        return paint;
    }

    public final Paint LJI() {
        Paint paint = this.LJIIIZ;
        if (paint == null) {
            Paint paint2 = new Paint(1);
            this.LJIIIZ = paint2;
            return paint2;
        }
        return paint;
    }

    public final Paint LJII() {
        Paint paint = this.LJIIJJI;
        if (paint == null) {
            Paint paint2 = new Paint(1);
            this.LJIIJJI = paint2;
            return paint2;
        }
        return paint;
    }

    public final Paint LJFF() {
        Paint paint = this.LJIIJ;
        if (paint == null) {
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            this.LJIIJ = paint2;
            return paint2;
        }
        return paint;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public final int getOpacity() {
        Bitmap bitmap = this.LIZIZ;
        if ((bitmap != null && !bitmap.hasAlpha() && LJ().getAlpha() == 255 && this.LJIILIIL) || Color.alpha(this.LIZ) == 255) {
            return -1;
        }
        return -3;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02ce A[LOOP:6: B:105:0x02c8->B:107:0x02ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02f7 A[LOOP:7: B:109:0x02f1->B:111:0x02f7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0260 A[LOOP:5: B:78:0x025a->B:80:0x0260, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1895570zJo.LJIILIIL():void");
    }

    public final void LJIILL(float f) {
        LIZIZ().LIZ().LIZ = f;
        invalidateSelf();
    }

    public final void LJIILLIIL(float f) {
        LIZIZ().LIZ().LIZIZ = f;
        invalidateSelf();
    }

    public final void LJIIIIZZ(String str) {
        int iIntValue;
        Integer numLJI = C0DZ4.LJI(str);
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZ = iIntValue;
        LIZJ().setColor(this.LIZ);
        invalidateSelf();
    }

    public final void LJIIIZ(String str) {
        String strTrim;
        if (str != null) {
            strTrim = str.trim();
        } else {
            strTrim = null;
        }
        this.LIZJ = strTrim;
        if (!getBounds().isEmpty()) {
            LJIJ(getBounds());
        }
        invalidateSelf();
    }

    public final void LJIIJJI(Bitmap bitmap) {
        this.LIZIZ = bitmap;
        if (!getBounds().isEmpty()) {
            LJIJ(getBounds());
        }
        invalidateSelf();
    }

    public final void LJIIL(int i) {
        C1895560zJn c1895560zJnLIZIZ = LIZIZ();
        c1895560zJnLIZIZ.LJIIJ = i;
        LJFF().setColor(i);
        if (c1895560zJnLIZIZ.LJIIIZ > 0) {
            invalidateSelf();
        }
    }

    public final void LJIILJJIL(int i) {
        LIZIZ().LIZ();
        LJII().setColor(i);
        invalidateSelf();
    }

    public final void LJIIZILJ(float f) {
        C1895560zJn c1895560zJnLIZIZ = LIZIZ();
        c1895560zJnLIZIZ.LIZ().LIZJ = f;
        c1895560zJnLIZIZ.LJJII = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        LJ().setColorFilter(colorFilter);
        LIZJ().setColorFilter(colorFilter);
        LJI().setColorFilter(colorFilter);
        LJFF().setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final void LIZ(Canvas canvas) {
        if (this.LIZ != 0) {
            canvas.drawRect(getBounds(), LIZJ());
        }
        Bitmap bitmap = this.LIZIZ;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, LIZLLL(), LJ());
        }
        if (this.LJFF != null) {
            canvas.drawRect(getBounds(), LJI());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (!rect.isEmpty()) {
            if (this.LIZIZ != null) {
                LJIJ(rect);
            }
            C1895560zJn c1895560zJn = this.LJI;
            if (c1895560zJn != null) {
                c1895560zJn.LJJ = true;
                c1895560zJn.LJIILL = true;
                c1895560zJn.LJIJI = true;
                c1895560zJn.LJJII = true;
            }
        }
        if (this.LJFF != null) {
            LJIILIIL();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i != LJ().getAlpha()) {
            LJ().setAlpha(i);
            LIZJ().setAlpha(i);
            LJI().setAlpha(i);
            LJFF().setAlpha(i);
            invalidateSelf();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0012. Please report as an issue. */
    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        int iWidth;
        int iHeight;
        int i;
        int iHeight2;
        C1895560zJn c1895560zJn = this.LJI;
        if (c1895560zJn != null && c1895560zJn.LJII) {
            int i2 = c1895560zJn.LJFF;
            int i3 = c1895560zJn.LJI;
            Rect bounds = getBounds();
            int i4 = 0;
            switch (i2) {
                case 1:
                    iWidth = bounds.width() + i3;
                    iHeight = bounds.height();
                    i = i4;
                    break;
                case 2:
                    iWidth = bounds.width();
                    iHeight2 = bounds.height();
                    iHeight = iHeight2 + i3;
                    i = i4;
                    break;
                case 3:
                    i4 = -i3;
                    iWidth = bounds.width();
                    iHeight = bounds.height();
                    i = 0;
                    break;
                case 4:
                    i = -i3;
                    iWidth = bounds.width();
                    iHeight = bounds.height();
                    i4 = 0;
                    break;
                case 5:
                    iWidth = bounds.width() + i3;
                    iHeight2 = bounds.height();
                    iHeight = iHeight2 + i3;
                    i = i4;
                    break;
                case 6:
                    i = -i3;
                    iWidth = bounds.width() + i3;
                    iHeight = bounds.height();
                    i4 = 0;
                    break;
                case 7:
                    i4 = -i3;
                    iWidth = bounds.width();
                    iHeight = bounds.height() + i3;
                    i = 0;
                    break;
                case 8:
                    i4 = -i3;
                    iWidth = bounds.width();
                    iHeight = bounds.height();
                    i = i4;
                    break;
                default:
                    iWidth = bounds.width();
                    iHeight = bounds.height();
                    i = i4;
                    break;
            }
            outline.setRoundRect(i4, i, iWidth, iHeight, RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(i3, bounds.width()), bounds.height()));
            return;
        }
        super.getOutline(outline);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(android.graphics.Rect r13) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1895570zJo.LJIJ(android.graphics.Rect):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r19) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1895570zJo.draw(android.graphics.Canvas):void");
    }

    public final void LJIIJ(SlcDisplayMetrics slcDisplayMetrics, String str) {
        boolean z;
        C0DZ5 c0dz5LIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.LJ = null;
        } else if (str != null) {
            String strTrim = str.trim();
            if (Intrinsics.areEqual(strTrim, "cover")) {
                this.LIZLLL = "cover";
                this.LJ = null;
            } else if (Intrinsics.areEqual(strTrim, "contain")) {
                this.LIZLLL = "contain";
                this.LJ = null;
            } else {
                this.LIZLLL = null;
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strTrim, new char[]{' '}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (!StringsKt__StringsKt.isBlank((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.LJ = null;
                } else {
                    C0DZ5 c0dz5LIZIZ2 = SlcCssParser.LIZIZ(slcDisplayMetrics, (String) arrayList.get(0));
                    if (arrayList.size() <= 1) {
                        c0dz5LIZIZ = new C0DZ5(0.0f, 0);
                    } else {
                        c0dz5LIZIZ = SlcCssParser.LIZIZ(slcDisplayMetrics, (String) arrayList.get(1));
                    }
                    this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C0DZ5[]{c0dz5LIZIZ2, c0dz5LIZIZ});
                }
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        if (!getBounds().isEmpty()) {
            LJIJ(getBounds());
        }
        invalidateSelf();
    }
}
