package X;

import android.graphics.Matrix;
import android.graphics.Path;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EYJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EYJ {
    public static final Matrix LIZ = new Matrix();

    public static final void LIZ(C0FJY addPath, C0F8Q path, float[] matrix) {
        Intrinsics.checkNotNullParameter(addPath, "$this$addPath");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        if (addPath instanceof C0FJY) {
            Path path2 = addPath.LIZIZ;
            if (path instanceof C0FJY) {
                Path path3 = ((C0FJY) path).LIZIZ;
                Matrix matrix2 = LIZ;
                matrix2.reset();
                C369760EUx.LIZIZ(matrix2, matrix);
                path2.addPath(path3, matrix2);
                return;
            }
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}
