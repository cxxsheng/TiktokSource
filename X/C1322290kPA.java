package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322290kPA extends Drawable {
    public static final float LIZJ = UnitUtils.dp2px(6.0d);
    public static final float LIZLLL = UnitUtils.dp2px(8.0d);
    public final Paint LIZ;
    public float LIZIZ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((int) LIZLLL) * 3;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) (LIZJ * 2);
    }

    public C1322290kPA() {
        Paint paint = new Paint();
        this.LIZ = paint;
        this.LIZIZ = LIZJ;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawCircle(getBounds().exactCenterX(), getBounds().exactCenterY(), this.LIZIZ, this.LIZ);
    }
}
