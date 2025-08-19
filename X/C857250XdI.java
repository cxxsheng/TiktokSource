package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857250XdI {
    public static final RectF LIZ(RectF rectF, RectF rectF2) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        RectF rectF3 = new RectF(rectF);
        if (rectF2 == null) {
            return rectF3;
        }
        float f = rectF2.left;
        float f2 = rectF2.top;
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        Matrix matrix = new Matrix();
        matrix.postScale(fWidth, fHeight);
        matrix.postTranslate(f, f2);
        Matrix matrix2 = new Matrix();
        matrix.invert(matrix2);
        matrix2.mapRect(rectF3);
        return rectF3;
    }
}
