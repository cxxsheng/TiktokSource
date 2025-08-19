package com.alibaba.gaiax.render.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GXRoundBorderDelegate {
    public float measureHeight;
    public float measureWidth;
    public Integer roundCornerBorderColor;
    public Paint roundCornerBorderPaint;
    public Path roundCornerBorderPath;
    public boolean roundCornerBorderPathIsDirty;
    public float[] roundCornerBorderRadiusArray;
    public Float roundCornerBorderWidth;
    public float[] roundCornerRadiusArray;
    public Paint roundCornerRadiusPaint;
    public Path roundCornerRadiusPath;
    public boolean roundCornerRadiusPathIsDirty;

    public final void setRoundCornerRadius(float[] radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        this.roundCornerRadiusArray = radius;
        this.roundCornerRadiusPath = null;
        this.roundCornerRadiusPathIsDirty = true;
    }

    public final void onDraw(Canvas canvas, float f, float f2) {
        this.measureWidth = f;
        this.measureHeight = f2;
        if (canvas != null) {
            drawRoundCorner(canvas, f, f2);
            drawRoundBorder(canvas, f, f2);
        }
    }

    public final boolean isNeedRound(Canvas canvas, float f, float f2) {
        if (canvas != null && f > 0.0f && f2 > 0.0f) {
            if (this.roundCornerRadiusArray == null) {
                if (this.roundCornerBorderRadiusArray != null && this.roundCornerBorderColor != null && this.roundCornerBorderWidth != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void setRoundCornerBorder(int i, float f, float[] radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        this.roundCornerBorderColor = Integer.valueOf(i);
        this.roundCornerBorderWidth = Float.valueOf(f);
        this.roundCornerBorderRadiusArray = radius;
        this.roundCornerBorderPath = null;
        this.roundCornerBorderPathIsDirty = true;
    }

    private final void drawRoundBorder(Canvas canvas, float f, float f2) {
        Integer num = this.roundCornerBorderColor;
        Float f3 = this.roundCornerBorderWidth;
        float[] fArr = this.roundCornerBorderRadiusArray;
        if (num != null && f3 != null && fArr != null) {
            if (this.roundCornerBorderPaint == null) {
                Paint paint = new Paint(1);
                this.roundCornerBorderPaint = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            if (this.roundCornerBorderPath == null) {
                this.roundCornerBorderPath = new Path();
            }
            Paint paint2 = this.roundCornerBorderPaint;
            if (paint2 != null) {
                paint2.setStrokeWidth(f3.floatValue());
            }
            Paint paint3 = this.roundCornerBorderPaint;
            if (paint3 != null) {
                paint3.setColor(num.intValue());
            }
            if (this.roundCornerBorderPathIsDirty) {
                float f4 = 2;
                RectF rectF = new RectF(f3.floatValue() / f4, f3.floatValue() / f4, f - (f3.floatValue() / f4), f2 - (f3.floatValue() / f4));
                Path path = this.roundCornerBorderPath;
                if (path != null) {
                    path.addRoundRect(rectF, fArr, Path.Direction.CW);
                }
                this.roundCornerBorderPathIsDirty = false;
            }
            Path path2 = this.roundCornerBorderPath;
            Intrinsics.checkNotNull(path2);
            Paint paint4 = this.roundCornerBorderPaint;
            Intrinsics.checkNotNull(paint4);
            canvas.drawPath(path2, paint4);
        }
    }

    private final void drawRoundCorner(Canvas canvas, float f, float f2) {
        float[] fArr = this.roundCornerRadiusArray;
        if (fArr != null) {
            if (this.roundCornerRadiusPaint == null) {
                Paint paint = new Paint();
                this.roundCornerRadiusPaint = paint;
                paint.setAntiAlias(true);
                Paint paint2 = this.roundCornerRadiusPaint;
                if (paint2 != null) {
                    paint2.setStyle(Paint.Style.FILL);
                }
                Paint paint3 = this.roundCornerRadiusPaint;
                if (paint3 != null) {
                    paint3.setColor(-65536);
                }
                Paint paint4 = this.roundCornerRadiusPaint;
                if (paint4 != null) {
                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                }
            }
            if (this.roundCornerRadiusPath == null) {
                this.roundCornerRadiusPath = new Path();
            }
            if (this.roundCornerRadiusPathIsDirty) {
                RectF rectF = new RectF(0.0f, 0.0f, f, f2);
                Path path = this.roundCornerRadiusPath;
                if (path != null) {
                    path.addRect(rectF, Path.Direction.CW);
                }
                Path path2 = this.roundCornerRadiusPath;
                if (path2 != null) {
                    path2.addRoundRect(rectF, fArr, Path.Direction.CCW);
                }
                this.roundCornerRadiusPathIsDirty = false;
            }
            Path path3 = this.roundCornerRadiusPath;
            Intrinsics.checkNotNull(path3);
            Paint paint5 = this.roundCornerRadiusPaint;
            Intrinsics.checkNotNull(paint5);
            canvas.drawPath(path3, paint5);
        }
    }

    public final void draw(Canvas canvas, float f, float f2, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (canvas != null) {
            canvas.saveLayer(0.0f, 0.0f, f, f2, null);
        }
        callback.invoke();
        if (canvas != null) {
            canvas.restore();
        }
    }

    public final void setRoundCornerRadius(float f, float f2, float f3, float f4) {
        setRoundCornerRadius(new float[]{f, f, f2, f2, f3, f3, f4, f4});
    }

    public final void setRoundCornerBorder(int i, float f, float f2, float f3, float f4, float f5) {
        setRoundCornerBorder(i, f, new float[]{f2, f2, f3, f3, f4, f4, f5, f5});
    }
}
