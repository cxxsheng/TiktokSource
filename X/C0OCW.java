package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0OCW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OCW extends Drawable implements Drawable.Callback {
    public final int a;
    public final float b;
    public final Function0<C610880Nqt> c;
    public final Paint d;
    public final int e;
    public final PointF f;
    public final PointF g;
    public final PointF h;
    public final PointF i;
    public final PointF j;
    public final PointF k;
    public final PointF l;

    /* renamed from: m, reason: collision with root package name */
    public final int f1913m;
    public final int n;
    public final PathMeasure o;
    public final Path p;
    public final Path q;

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 255 - this.d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (bounds.width() > 0) {
            int i = (bounds.left + bounds.right) / 2;
            int i2 = this.a;
            bounds.set(i - (i2 / 2), bounds.top, i + (i2 / 2), bounds.bottom);
        }
        bounds.bottom = bounds.top + 20;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Integer num;
        Float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        C610880Nqt c610880NqtInvoke = this.c.invoke();
        int iCenterX = bounds.centerX();
        if (C610880Nqt.LIZ(iCenterX, c610880NqtInvoke.LIZ, c610880NqtInvoke.LIZLLL)) {
            num = c610880NqtInvoke.LIZLLL;
        } else if (C610880Nqt.LIZ(iCenterX, c610880NqtInvoke.LIZIZ, c610880NqtInvoke.LJ)) {
            num = c610880NqtInvoke.LJ;
        } else if (!C610880Nqt.LIZ(iCenterX, c610880NqtInvoke.LIZJ, c610880NqtInvoke.LJFF)) {
            return;
        } else {
            num = c610880NqtInvoke.LJFF;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            int iCenterX2 = bounds.centerX();
            if (C610880Nqt.LIZ(iCenterX2, c610880NqtInvoke.LIZ, c610880NqtInvoke.LIZLLL)) {
                f = c610880NqtInvoke.LIZ;
            } else if (C610880Nqt.LIZ(iCenterX2, c610880NqtInvoke.LIZIZ, c610880NqtInvoke.LJ)) {
                f = c610880NqtInvoke.LIZIZ;
            } else if (!C610880Nqt.LIZ(iCenterX2, c610880NqtInvoke.LIZJ, c610880NqtInvoke.LJFF)) {
                return;
            } else {
                f = c610880NqtInvoke.LIZJ;
            }
            if (f != null) {
                float fFloatValue = f.floatValue();
                float fCenterX = (bounds.centerX() - fFloatValue) / iIntValue;
                float f2 = fFloatValue + (iIntValue / 2);
                int iWidth = (int) (f2 - (bounds.width() / 2));
                int i = bounds.bottom;
                bounds.offset(0, -((int) this.b));
                float f3 = (r5 - iWidth) / this.e;
                this.p.reset();
                Path path = this.p;
                PointF pointF = this.f;
                path.moveTo(pointF.x * f3, pointF.y * f3);
                Path path2 = this.p;
                PointF pointF2 = this.g;
                float f4 = pointF2.x * f3;
                float f5 = pointF2.y * f3;
                PointF pointF3 = this.h;
                float f6 = pointF3.x * f3;
                float f7 = pointF3.y * f3;
                PointF pointF4 = this.i;
                path2.cubicTo(f4, f5, f6, f7, pointF4.x * f3, pointF4.y * f3);
                Path path3 = this.p;
                PointF pointF5 = this.j;
                float f8 = pointF5.x * f3;
                float f9 = pointF5.y * f3;
                PointF pointF6 = this.k;
                float f10 = pointF6.x * f3;
                float f11 = pointF6.y * f3;
                PointF pointF7 = this.l;
                path3.cubicTo(f8, f9, f10, f11, pointF7.x * f3, pointF7.y * f3);
                float f12 = iWidth;
                this.p.offset(f12, bounds.top);
                float f13 = i;
                this.d.setShader(new LinearGradient(f12, f13, (((int) (f2 + (bounds.width() / 2))) + f12) - f12, f13, this.f1913m, this.n, Shader.TileMode.CLAMP));
                this.o.setPath(this.p, false);
                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((fCenterX - 0.5f) / 0.5f, 0.0f);
                float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fCenterX / 0.5f, 1.0f);
                if (fCoerceAtMost > fCoerceAtLeast) {
                    this.q.reset();
                    PathMeasure pathMeasure = this.o;
                    if (pathMeasure.getSegment(pathMeasure.getLength() * fCoerceAtLeast, this.o.getLength() * fCoerceAtMost, this.q, true)) {
                        canvas.drawPath(this.q, this.d);
                    }
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable who, Runnable what) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
        unscheduleSelf(what);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable who, Runnable what, long j) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
        scheduleSelf(what, j);
    }

    public C0OCW(int i, float f, float f2, Function0<C610880Nqt> tabScrollStateProvider) {
        Intrinsics.checkNotNullParameter(tabScrollStateProvider, "tabScrollStateProvider");
        this.a = i;
        this.b = f2;
        this.c = tabScrollStateProvider;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        this.d = paint;
        this.e = 32;
        PointF pointF = new PointF(2.0f, 2.9048f);
        this.f = pointF;
        this.g = pointF;
        this.h = new PointF(7.8333f, 5.3691f);
        this.i = new PointF(16.7778f, 2.9048f);
        this.j = new PointF(24.1667f, 0.869f);
        PointF pointF2 = new PointF(30.0f, 2.9048f);
        this.k = pointF2;
        this.l = pointF2;
        this.f1913m = 1895772996;
        this.n = -52412;
        this.o = new PathMeasure();
        this.p = new Path();
        this.q = new Path();
        new Rect();
    }
}
