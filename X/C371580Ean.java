package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Ean, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371580Ean {
    public static final ParcelableSnapshotMutableState LIZ;

    static {
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        LIZ = C388910F6o.LJ(bool, C385960Exz.LIZ);
    }

    public static final float LIZIZ(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(C371570Eam c371570Eam, C373240EdT c373240EdT) {
        int i = 0;
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            if (C371320EaN.LIZ(c373240EdT)) {
                c371570Eam.LIZJ();
            }
            if (!C371320EaN.LIZJ(c373240EdT)) {
                List<C371590Eao> listEmptyList = c373240EdT.LJIIJ;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                int size = listEmptyList.size();
                while (i < size) {
                    C371590Eao c371590Eao = listEmptyList.get(i);
                    c371570Eam.LIZ(c371590Eao.LIZ, c371590Eao.LIZJ);
                    i++;
                }
                c371570Eam.LIZ(c373240EdT.LIZIZ, c373240EdT.LJIIJJI);
            }
            if (C371320EaN.LIZJ(c373240EdT) && c373240EdT.LIZIZ - c371570Eam.LIZLLL > 40) {
                c371570Eam.LIZJ();
            }
            c371570Eam.LIZLLL = c373240EdT.LIZIZ;
            return;
        }
        if (C371320EaN.LIZ(c373240EdT)) {
            c371570Eam.LIZJ = c373240EdT.LIZJ;
            c371570Eam.LIZJ();
        }
        long j = c373240EdT.LJI;
        List<C371590Eao> listEmptyList2 = c373240EdT.LJIIJ;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        int size2 = listEmptyList2.size();
        while (i < size2) {
            C371590Eao c371590Eao2 = listEmptyList2.get(i);
            long jLJI = C0EYM.LJI(c371590Eao2.LIZIZ, j);
            j = c371590Eao2.LIZIZ;
            long jLJII = C0EYM.LJII(c371570Eam.LIZJ, jLJI);
            c371570Eam.LIZJ = jLJII;
            c371570Eam.LIZ(c371590Eao2.LIZ, jLJII);
            i++;
        }
        long jLJII2 = C0EYM.LJII(c371570Eam.LIZJ, C0EYM.LJI(c373240EdT.LIZJ, j));
        c371570Eam.LIZJ = jLJII2;
        c371570Eam.LIZ(c373240EdT.LIZIZ, jLJII2);
    }

    public static final void LIZJ(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        float fLIZIZ;
        if (i != 0) {
            int i2 = (2 >= i ? i - 1 : 2) + 1;
            float[][] fArr4 = new float[i2][];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr4[i3] = new float[i];
            }
            for (int i4 = 0; i4 < i; i4++) {
                fArr4[0][i4] = 1.0f;
                for (int i5 = 1; i5 < i2; i5++) {
                    fArr4[i5][i4] = fArr4[i5 - 1][i4] * fArr[i4];
                }
            }
            float[][] fArr5 = new float[i2][];
            for (int i6 = 0; i6 < i2; i6++) {
                fArr5[i6] = new float[i];
            }
            float[][] fArr6 = new float[i2][];
            for (int i7 = 0; i7 < i2; i7++) {
                fArr6[i7] = new float[i2];
            }
            for (int i8 = 0; i8 < i2; i8++) {
                float[] fArr7 = fArr5[i8];
                float[] fArr8 = fArr4[i8];
                for (int i9 = 0; i9 < i; i9++) {
                    fArr7[i9] = fArr8[i9];
                }
                for (int i10 = 0; i10 < i8; i10++) {
                    float[] fArr9 = fArr5[i10];
                    float fLIZIZ2 = LIZIZ(fArr7, fArr9);
                    for (int i11 = 0; i11 < i; i11++) {
                        fArr7[i11] = fArr7[i11] - (fArr9[i11] * fLIZIZ2);
                    }
                }
                float fSqrt = (float) Math.sqrt(LIZIZ(fArr7, fArr7));
                if (fSqrt >= 1.0E-6f) {
                    float f = 1.0f / fSqrt;
                    for (int i12 = 0; i12 < i; i12++) {
                        fArr7[i12] = fArr7[i12] * f;
                    }
                    float[] fArr10 = fArr6[i8];
                    for (int i13 = 0; i13 < i2; i13++) {
                        if (i13 < i8) {
                            fLIZIZ = 0.0f;
                        } else {
                            fLIZIZ = LIZIZ(fArr7, fArr4[i13]);
                        }
                        fArr10[i13] = fLIZIZ;
                    }
                } else {
                    throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
                }
            }
            int i14 = i2 - 1;
            for (int i15 = i14; -1 < i15; i15--) {
                fArr3[i15] = LIZIZ(fArr5[i15], fArr2);
                int i16 = i15 + 1;
                if (i16 <= i14) {
                    int i17 = i14;
                    while (true) {
                        fArr3[i15] = fArr3[i15] - (fArr6[i15][i17] * fArr3[i17]);
                        if (i17 != i16) {
                            i17--;
                        }
                    }
                }
                fArr3[i15] = fArr3[i15] / fArr6[i15][i15];
            }
            return;
        }
        throw new IllegalArgumentException("At least one point must be provided");
    }
}
