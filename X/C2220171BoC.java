package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.edu.onetex.latex.graphic.Graphics2D;
import com.edu.onetex.latex.icon.LaTeXIcon;
import io.noties.markwon.ext.onetex.LaTexHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1BoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220171BoC extends Drawable {
    public final Graphics2D LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public float LIZLLL;
    public int LJ;
    public final Drawable LJFF = null;
    public final int LJI;
    public final LaTeXIcon LJII;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.LIZJ;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.LIZIZ;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LJ = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.LJFF;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float fCoerceAtMost;
        int i;
        int i2;
        Rect bounds = getBounds();
        Intrinsics.checkExpressionValueIsNotNull(bounds, "bounds");
        int iSave = canvas.save();
        try {
            Drawable drawable = this.LJFF;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            float f = this.LIZLLL;
            if (f > 0.0f) {
                float f2 = iWidth;
                if (f2 > f) {
                    iHeight = (int) ((iHeight * f) / f2);
                    iWidth = (int) f;
                }
            }
            int i3 = this.LIZIZ;
            if (i3 <= 0 || (i2 = this.LIZJ) <= 0 || (i3 <= iWidth && i2 <= iHeight)) {
                fCoerceAtMost = 1.0f;
            } else {
                fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iWidth / i3, iHeight / i2);
            }
            int i4 = (int) ((this.LIZIZ * fCoerceAtMost) + 0.5f);
            int i5 = (iHeight - ((int) ((this.LIZJ * fCoerceAtMost) + 0.5f))) / 2;
            int i6 = this.LJI;
            if (i6 == 17) {
                i = (iWidth - i4) / 2;
            } else if (i6 != 8388613) {
                i = 0;
            } else {
                i = iWidth - i4;
            }
            if (i5 != 0 || i != 0) {
                canvas.translate(i, i5);
            }
            if (Float.compare(fCoerceAtMost, 1.0f) != 0) {
                canvas.scale(fCoerceAtMost, fCoerceAtMost);
            }
            this.LIZ.setCanvas(canvas);
            try {
                int foregroundColor = this.LJII.getLatexParam().getForegroundColor();
                this.LJII.setForeground((foregroundColor & 255) | (RangesKt___RangesKt.coerceIn((int) ((((foregroundColor >>> 24) / 255.0f) * (this.LJ / 255.0f)) * 255), 0, 255) << 24) | (((foregroundColor >> 16) & 255) << 16) | (((foregroundColor >> 8) & 255) << 8));
            } catch (Exception e) {
                LaTeXIcon laTeXIcon = this.LJII;
                laTeXIcon.setForeground(laTeXIcon.getLatexParam().getForegroundColor());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LJII.paintIcon(this.LIZ, 0, 0);
            LaTexHelper.LIZLLL.LIZJ(this.LJII.getLatexParam().getContent());
        } finally {
            try {
            } finally {
            }
        }
    }

    public C2220171BoC(Context context, int i, LaTeXIcon laTeXIcon) {
        this.LJI = i;
        this.LJII = laTeXIcon;
        this.LIZ = new Graphics2D(context, null);
        int width = laTeXIcon.getWidth();
        this.LIZIZ = width;
        int height = laTeXIcon.getHeight();
        this.LIZJ = height;
        setBounds(0, 0, width, height);
        this.LJ = 255;
    }
}
