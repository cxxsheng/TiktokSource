package X;

import android.graphics.Matrix;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369760EUx {
    public static final void LIZIZ(Matrix setFromInternal, float[] matrix) {
        Intrinsics.checkNotNullParameter(setFromInternal, "$this$setFromInternal");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        float f = matrix[0];
        float f2 = matrix[1];
        float f3 = matrix[2];
        float f4 = matrix[3];
        float f5 = matrix[4];
        float f6 = matrix[5];
        float f7 = matrix[6];
        float f8 = matrix[7];
        float f9 = matrix[8];
        float f10 = matrix[12];
        float f11 = matrix[13];
        float f12 = matrix[15];
        matrix[0] = f;
        matrix[1] = f5;
        matrix[2] = f10;
        matrix[3] = f2;
        matrix[4] = f6;
        matrix[5] = f11;
        matrix[6] = f4;
        matrix[7] = f8;
        matrix[8] = f12;
        setFromInternal.setValues(matrix);
        matrix[0] = f;
        matrix[1] = f2;
        matrix[2] = f3;
        matrix[3] = f4;
        matrix[4] = f5;
        matrix[5] = f6;
        matrix[6] = f7;
        matrix[7] = f8;
        matrix[8] = f9;
    }

    public static final void LIZ(InterfaceC372460EcD interfaceC372460EcD, C369590EUg rect, InterfaceC369350ETi paint) {
        Intrinsics.checkNotNullParameter(interfaceC372460EcD, "<this>");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(paint, "paint");
        C0FB8.LIZ(interfaceC372460EcD).saveLayer(rect.LIZ, rect.LIZIZ, rect.LIZJ, rect.LIZLLL, paint.LJIIIIZZ());
    }
}
