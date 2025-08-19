package X;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836470Wks {
    public static final /* synthetic */ int LIZ = 0;

    public static PointF LIZ(float f, PointF centerPointF, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(centerPointF, "centerPointF");
        PointF pointF = new PointF();
        float f2 = f % 90;
        if (f2 == 0.0f) {
            if (f < 0.0f) {
                pointF.x = centerPointF.x;
                pointF.y = centerPointF.y - (i2 / 2);
                return pointF;
            }
            if (f2 == 0.0f && f > 0.0f) {
                pointF.x = centerPointF.x;
                pointF.y = centerPointF.y + (i2 / 2);
                return pointF;
            }
        }
        double radians = Math.toRadians(f);
        double dTan = Math.tan(radians);
        double dSin = Math.sin(radians);
        Math.cos(radians);
        float f3 = centerPointF.y;
        float f4 = centerPointF.x;
        double d = f3 - (f4 * dTan);
        if (0.0d <= dTan && dTan <= 1.0d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (dSin > 0.0d) {
                pointF.x = f4 + (i / 2.0f);
            } else {
                pointF.x = f4 - (i / 2.0f);
            }
            pointF.y = (float) ((pointF.x * dTan) + d);
        } else if (dTan > 1.0d) {
            if (dSin > 0.0d) {
                pointF.y = f3 + (i2 / 2.0f);
            } else {
                pointF.y = f3 - (i2 / 2.0f);
            }
            pointF.x = (float) ((pointF.y - d) / dTan);
        }
        if (-1.0d <= dTan && dTan <= 0.0d) {
            if (dSin > 0.0d) {
                pointF.x = centerPointF.x - (i / 2.0f);
            } else {
                pointF.x = centerPointF.x + (i / 2.0f);
            }
            pointF.y = (float) ((dTan * pointF.x) + d);
        } else if (dTan < -1.0d) {
            if (dSin > 0.0d) {
                pointF.y = centerPointF.y + (i2 / 2.0f);
            } else {
                pointF.y = centerPointF.y - (i2 / 2.0f);
            }
            pointF.x = (float) ((pointF.y - d) / dTan);
            return pointF;
        }
        return pointF;
    }
}
