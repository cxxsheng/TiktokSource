package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21029517Ba {
    public static final RectF LIZ(RectF rectF, C0ZN8 c0zn8) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        RectF rectF2 = new RectF(rectF);
        if (c0zn8 == null) {
            return rectF2;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(c0zn8.LIZIZ() / c0zn8.LJFF(), c0zn8.LIZ() / c0zn8.LJ());
        matrix.postTranslate(c0zn8.LIZJ() / c0zn8.LJFF(), c0zn8.LIZLLL() / c0zn8.LJ());
        matrix.mapRect(rectF2);
        return rectF2;
    }
}
