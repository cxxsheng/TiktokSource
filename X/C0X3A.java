package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArraysKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X3A, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X3A {
    public static final /* synthetic */ int LIZ = 0;

    public static double[] LIZ(byte[] audioData) {
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        double[] dArr = new double[audioData.length / 2];
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, audioData.length - 1, 2);
        if (progressionLastElement >= 0) {
            while (true) {
                int i2 = (audioData[i + 1] << 8) | audioData[i];
                dArr[i / 2] = Math.abs(i2) / 32768.0d;
                Math.abs(i2);
                if (i == progressionLastElement) {
                    break;
                }
                i += 2;
            }
        }
        return dArr;
    }

    public static void LIZIZ(double[] dArr, double[] dArr2, int i) {
        double[] dArr3;
        int iMax = Math.max(dArr.length / i, 1);
        int i2 = i * iMax;
        if (i2 > dArr.length) {
            dArr3 = new double[i2];
            ArraysKt.copyInto$default(dArr, dArr3, (i2 - dArr.length) / 2, 0, 0, 12, (Object) null);
        } else {
            dArr3 = new double[i2];
            int length = (dArr.length - i2) / 2;
            ArraysKt.copyInto(dArr, dArr3, 0, length, i2 + length);
        }
        int length2 = dArr3.length - 1;
        if (iMax > 0) {
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, length2, iMax);
            if (progressionLastElement >= 0) {
                int i3 = 0;
                while (true) {
                    double d = 0.0d;
                    int i4 = 0;
                    int i5 = 0;
                    do {
                        d += dArr3[i3 + i4];
                        i5++;
                        i4++;
                    } while (i4 < iMax);
                    dArr2[i3 / iMax] = d / i5;
                    if (i3 != progressionLastElement) {
                        i3 += iMax;
                    } else {
                        return;
                    }
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Step must be positive, was: ");
            sb.append(iMax);
            sb.append('.');
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
