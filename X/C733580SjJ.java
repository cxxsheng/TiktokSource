package X;

import android.graphics.PointF;
import android.graphics.RectF;

/* renamed from: X.0SjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733580SjJ {
    public static void LIZLLL(float f, RectF rectF) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f2 = ((f * fWidth) - fWidth) / 2.0f;
        float f3 = ((f * fHeight) - fHeight) / 2.0f;
        rectF.left -= f2;
        rectF.top -= f3;
        rectF.right += f2;
        rectF.bottom += f3;
    }

    public static boolean LIZ(float f, float f2, float f3, RectF rectF) {
        if (Math.abs(f3) <= 0.0f) {
            return rectF.contains(f, f2);
        }
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        double d = -f3;
        float fSin = (float) Math.sin(Math.toRadians(d));
        float fCos = (float) Math.cos(Math.toRadians(d));
        float f4 = f - fCenterX;
        float f5 = f2 - fCenterY;
        return rectF.contains((fCenterX + (f4 * fCos)) - (f5 * fSin), fCenterY + (f5 * fCos) + (f4 * fSin));
    }

    public static PointF LIZIZ(float f, float f2, float f3, PointF pointF) {
        if (Math.abs(f3) <= 0.0f) {
            return pointF;
        }
        double d = f3;
        float fCos = (float) ((((pointF.x - f) * Math.cos(d)) - ((pointF.y - f2) * Math.sin(d))) + f);
        float fSin = (float) (((pointF.x - f) * Math.sin(d)) + ((pointF.y - f2) * Math.cos(d)) + f2);
        pointF.set(fCos, fSin);
        return new PointF(fCos, fSin);
    }

    public static void LIZJ(float f, float f2, float f3, RectF rectF) {
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        double d = f3;
        float fSin = (float) Math.sin(Math.toRadians(d));
        float fCos = (float) Math.cos(Math.toRadians(d));
        float f4 = fCenterX - f;
        float f5 = fCenterY - f2;
        rectF.offset(((f + (f4 * fCos)) - (f5 * fSin)) - fCenterX, ((f2 + (f5 * fCos)) + (f4 * fSin)) - fCenterY);
    }
}
