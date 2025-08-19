package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import com.facebook.drawee.drawable.ScalingUtils;

/* renamed from: X.0sAW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620730sAW extends BitmapDrawable {
    public final Bitmap LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final ScalingUtils.ScaleType LIZLLL;
    public final Paint LJ;

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        double dMax;
        if (this.LIZIZ > 0 && this.LIZJ > 0) {
            if (this.LIZLLL == ScalingUtils.ScaleType.FIT_CENTER) {
                dMax = Math.min((canvas.getWidth() * 1.0d) / this.LIZIZ, (canvas.getHeight() * 1.0d) / this.LIZJ);
            } else {
                dMax = Math.max((canvas.getWidth() * 1.0d) / this.LIZIZ, (canvas.getHeight() * 1.0d) / this.LIZJ);
            }
            double d = this.LIZIZ * dMax;
            double d2 = this.LIZJ * dMax;
            double width = (canvas.getWidth() - d) / 2.0d;
            double height = (canvas.getHeight() - d2) / 2.0d;
            canvas.drawBitmap(this.LIZ, (Rect) null, new Rect((int) width, (int) height, (int) (width + d), (int) (height + d2)), this.LJ);
            return;
        }
        super.draw(canvas);
    }

    public C1620730sAW(Bitmap bitmap, int i, int i2, ScalingUtils.ScaleType scaleType) {
        super(bitmap);
        Paint paint = new Paint();
        this.LJ = paint;
        this.LIZ = bitmap;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = scaleType;
        paint.setAntiAlias(true);
    }
}
