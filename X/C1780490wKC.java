package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wKC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780490wKC {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public Paint LJI;
    public Paint LJII;
    public float[] LJIIIIZZ;
    public int LJIIIZ;
    public Paint LJIIJ;
    public boolean LJIIJJI;

    public final void LIZIZ(int i) {
        this.LJIIIZ = i;
        Paint paint = this.LJI;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            paint = null;
        }
        paint.setColor(i);
        Paint paint3 = this.LJII;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOuterPaint");
        } else {
            paint2 = paint3;
        }
        paint2.setColor(i);
    }

    public final void LIZLLL(float[] fArr) {
        if (C0SH1.LIZJ(fArr)) {
            Intrinsics.checkNotNull(fArr);
            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            this.LJIIIIZZ = fArrCopyOf;
        }
    }

    public C1780490wKC(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIIZZ = new float[0];
        this.LJIIIZ = -1;
        this.LJIIJJI = true;
        Paint paint = new Paint();
        this.LJI = paint;
        paint.setColor(this.LJIIIZ);
        Paint paint2 = this.LJI;
        Paint paint3 = null;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            paint2 = null;
        }
        paint2.setStyle(Paint.Style.FILL);
        Paint paint4 = this.LJI;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            paint4 = null;
        }
        paint4.setAntiAlias(true);
        Paint paint5 = new Paint();
        this.LJII = paint5;
        paint5.setColor(this.LJIIIZ);
        Paint paint6 = this.LJII;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOuterPaint");
            paint6 = null;
        }
        paint6.setStyle(Paint.Style.FILL);
        Paint paint7 = this.LJII;
        if (paint7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOuterPaint");
            paint7 = null;
        }
        paint7.setAntiAlias(true);
        Paint paint8 = this.LJII;
        if (paint8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOuterPaint");
            paint8 = null;
        }
        paint8.setAlpha(NitaOptAB.OPEN_ALL);
        Paint paint9 = new Paint();
        this.LJIIJ = paint9;
        paint9.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06039e));
        Paint paint10 = this.LJIIJ;
        if (paint10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("centerLinePaint");
            paint10 = null;
        }
        paint10.setStrokeWidth((int) UIUtils.dip2Px(context, 1.0f));
        Paint paint11 = this.LJIIJ;
        if (paint11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("centerLinePaint");
            paint11 = null;
        }
        paint11.setStyle(Paint.Style.FILL);
        Paint paint12 = this.LJIIJ;
        if (paint12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("centerLinePaint");
        } else {
            paint3 = paint12;
        }
        paint3.setAntiAlias(true);
        this.LJFF = (int) UIUtils.dip2Px(context, 3.0f);
        this.LIZIZ = (int) UIUtils.dip2Px(context, 3.0f);
        this.LIZJ = (int) UIUtils.dip2Px(context, 2.0f);
    }

    public final void LIZJ(int i, int i2) {
        this.LIZ = i;
        this.LIZLLL = i2 - (this.LJ * 2);
    }

    public final void LIZ(int i, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LJIIJJI) {
            int i2 = this.LIZLLL;
            int i3 = this.LJ;
            float f = (i2 / 2) + i3;
            float f2 = this.LIZ;
            float f3 = (i2 / 2) + i3;
            Paint paint = this.LJIIJ;
            if (paint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("centerLinePaint");
                paint = null;
            }
            canvas.drawLine(0.0f, f, f2, f3, paint);
        }
        int length = this.LJIIIIZZ.length;
        for (int i4 = 0; i4 < length; i4++) {
            float f4 = this.LJIIIIZZ[i4];
            int i5 = this.LIZLLL;
            int i6 = (int) (f4 * i5);
            int i7 = this.LIZJ;
            int i8 = this.LIZIZ;
            RectF rectF = new RectF(((i7 + i8) * i4) + i8 + i, ((i5 - i6) / 2) + this.LJ, i7 + r2, i6 + r1);
            int i9 = this.LJFF;
            float f5 = i9;
            float f6 = i9;
            Paint paint2 = this.LJI;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint2 = null;
            }
            canvas.drawRoundRect(rectF, f5, f6, paint2);
        }
    }
}
