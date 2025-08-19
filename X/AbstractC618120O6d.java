package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC618120O6d {
    public abstract void LIZ(Canvas canvas, Rect rect, Paint paint, AbstractC608380Nmr abstractC608380Nmr);

    public static void LIZIZ(Canvas c, Rect area, Paint paint, int i, float f, Path cleanPath) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(cleanPath, "cleanPath");
        if ((i & 15) == 0) {
            c.drawRect(area, paint);
            return;
        }
        float f2 = 2 * f;
        float fWidth = area.width();
        float fHeight = area.height();
        cleanPath.moveTo(0.0f, f);
        if ((i & 1) == 1) {
            cleanPath.arcTo(new RectF(0.0f, 0.0f, f2, f2), 180.0f, 90.0f);
        } else {
            cleanPath.lineTo(0.0f, 0.0f);
            cleanPath.lineTo(f, 0.0f);
        }
        float f3 = fWidth - f;
        cleanPath.lineTo(f3, 0.0f);
        if ((i & 2) == 2) {
            cleanPath.arcTo(new RectF(fWidth - f2, 0.0f, fWidth, f2), 270.0f, 90.0f);
        } else {
            cleanPath.lineTo(fWidth, 0.0f);
            cleanPath.lineTo(fWidth, f);
        }
        float f4 = fHeight - f;
        cleanPath.lineTo(fWidth, f4);
        if ((i & 4) == 4) {
            cleanPath.arcTo(new RectF(fWidth - f2, fHeight - f2, fWidth, fHeight), 0.0f, 90.0f);
        } else {
            cleanPath.lineTo(fWidth, fHeight);
            cleanPath.lineTo(f3, fHeight);
        }
        cleanPath.lineTo(f, fHeight);
        if ((i & 8) == 8) {
            cleanPath.arcTo(new RectF(0.0f, fHeight - f2, f2, fHeight), 90.0f, 90.0f);
        } else {
            cleanPath.lineTo(0.0f, fHeight);
            cleanPath.lineTo(0.0f, f4);
        }
        cleanPath.lineTo(0.0f, f);
        cleanPath.close();
        cleanPath.offset(area.left, area.top);
    }
}
