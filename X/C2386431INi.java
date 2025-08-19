package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.profile.ui.ProfileBottomTipView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1INi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386431INi {
    public static void LIZ(ProfileBottomTipView view, int i, int i2, int i3, int i4, float f, int i5) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2386441INj c2386441INj = new C2386441INj();
        c2386441INj.LJFF = i;
        c2386441INj.LIZ = i2;
        c2386441INj.LIZIZ = i3;
        c2386441INj.LIZJ = i4;
        c2386441INj.LIZLLL = 0.0f;
        c2386441INj.LJ = 2.0f;
        c2386441INj.LJI = 0;
        c2386441INj.LJII = f;
        c2386441INj.LJIIIIZZ = i5;
        final int i6 = c2386441INj.LJFF;
        final int i7 = c2386441INj.LIZ;
        final int i8 = c2386441INj.LIZIZ;
        final int i9 = c2386441INj.LIZJ;
        final float f2 = c2386441INj.LIZLLL;
        final float f3 = c2386441INj.LJ;
        final int i10 = c2386441INj.LJI;
        final float f4 = c2386441INj.LJII;
        final int i11 = c2386441INj.LJIIIIZZ;
        Drawable drawable = new Drawable(i6, i7, i8, i9, f2, f3, i10, f4, i11) { // from class: X.0WmX
            public static final /* synthetic */ int LJIIIZ = 0;
            public final int LIZ;
            public final int LIZIZ;
            public final float LIZJ;
            public final float LIZLLL;
            public final int LJ;
            public final Paint LJFF;
            public final Paint LJI;
            public final Paint LJII;
            public RectF LJIIIIZZ;

            static {
                new C2386431INi();
            }

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i12) {
                this.LJFF.setAlpha(i12);
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
                this.LJFF.setColorFilter(colorFilter);
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                RectF rectF = this.LJIIIIZZ;
                if (rectF != null) {
                    int i12 = this.LIZ;
                    canvas.drawRoundRect(rectF, i12, i12, this.LJFF);
                    int i13 = this.LIZ;
                    canvas.drawRoundRect(rectF, i13, i13, this.LJI);
                    RectF rectF2 = new RectF();
                    rectF2.top = rectF.top + (this.LJII.getStrokeWidth() * 0.5f);
                    rectF2.left = rectF.left + (this.LJII.getStrokeWidth() * 0.5f);
                    rectF2.right = rectF.right - (this.LJII.getStrokeWidth() * 0.5f);
                    rectF2.bottom = rectF.bottom - (this.LJII.getStrokeWidth() * 0.5f);
                    int i14 = this.LIZ;
                    canvas.drawRoundRect(rectF2, i14, i14, this.LJII);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public final void setBounds(int i12, int i13, int i14, int i15) {
                super.setBounds(i12, i13, i14, i15);
                int i16 = this.LIZIZ;
                int i17 = this.LJ;
                float f5 = this.LIZJ;
                float f6 = this.LIZLLL;
                this.LJIIIIZZ = new RectF(((i12 + i16) - i17) - f5, (i13 + i16) - f6, ((i14 - i16) + i17) - f5, (i15 - i16) - f6);
            }

            {
                this.LIZ = i7;
                this.LIZIZ = i9;
                this.LIZJ = f2;
                this.LIZLLL = f3;
                this.LJ = i10;
                Paint paint = new Paint();
                paint.setColor(0);
                paint.setAntiAlias(true);
                paint.setShadowLayer(i9, f2, f3, i8);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                this.LJFF = paint;
                Paint paint2 = new Paint();
                paint2.setColor(i6);
                paint2.setAntiAlias(true);
                this.LJI = paint2;
                Paint paint3 = new Paint();
                paint3.setColor(i11);
                paint3.setAntiAlias(true);
                paint3.setStrokeWidth(f4);
                paint3.setStyle(Paint.Style.STROKE);
                this.LJII = paint3;
            }
        };
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, drawable);
    }
}
