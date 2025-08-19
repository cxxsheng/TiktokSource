package X;

import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGF, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGF {
    public static final float[] LIZ = new float[5];
    public static final float[] LIZIZ = new float[8];

    public static final float LIZ(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return (fArr[2] + fArr[6]) / 2.0f;
    }

    public static final float LIZIZ(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return (fArr[1] + fArr[5]) / 2.0f;
    }

    public static final boolean LJI(Integer num) {
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public static final float LJ(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        double d = 2;
        return (float) Math.sqrt(((float) Math.pow(fArr[6] - fArr[4], d)) + ((float) Math.pow(fArr[7] - fArr[5], d)));
    }

    public static final float LJFF(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        double d = 2;
        return (float) Math.sqrt(((float) Math.pow(fArr[6] - fArr[0], d)) + ((float) Math.pow(fArr[7] - fArr[1], d)));
    }

    public static final int[] LIZJ(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        int[] iArrLJIIIIZZ = C2293861Ejl.LJIIIIZZ(path);
        if (i != 90 && i != 270) {
            return iArrLJIIIIZZ;
        }
        int i2 = iArrLJIIIIZZ[1];
        iArrLJIIIIZZ[1] = iArrLJIIIIZZ[0];
        iArrLJIIIIZZ[0] = i2;
        return iArrLJIIIIZZ;
    }

    public static void LIZLLL(NLEImage nLEImage, float f, float f2) {
        Intrinsics.checkNotNullParameter(nLEImage, "<this>");
        float[] fArr = LIZ;
        NLEImageSwigJNI.NLEImage_getCanvasTransform(nLEImage.LIZ, nLEImage, fArr);
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        ArrayList arrayList = new ArrayList(5);
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            float f3 = fArr[i2];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f3);
            sb.append(' ');
            arrayList.add(StringBuilderCache.release(sb));
        }
        arrayList.toString();
        c719870S5m.LIZJ();
        float fLIZJ = nLEImage.LIZJ() * fArr[3];
        float fLJIIIIZZ = nLEImage.LJIIIIZZ() * fArr[2];
        float f4 = 2;
        float f5 = (0.0f + f2) / f4;
        float f6 = (0.0f + f) / f4;
        float[] fArr2 = LIZIZ;
        float f7 = fLJIIIIZZ / f4;
        float f8 = f6 - f7;
        fArr2[0] = f8;
        float f9 = fLIZJ / f4;
        float f10 = f5 + f9;
        fArr2[1] = f10;
        fArr2[2] = f8;
        float f11 = f5 - f9;
        fArr2[3] = f11;
        float f12 = f6 + f7;
        fArr2[4] = f12;
        fArr2[5] = f11;
        fArr2[6] = f12;
        fArr2[7] = f10;
        C719870S5m c719870S5m2 = C719870S5m.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[getCanvasBoundsInSurface] originWidth: ");
        sb2.append(nLEImage.LJIIIIZZ());
        sb2.append(" originHeight: ");
        sb2.append(nLEImage.LIZJ());
        StringBuilderCache.release(sb2);
        c719870S5m2.LIZJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[getCanvasBoundsInSurface] width:");
        sb3.append(fLJIIIIZZ);
        sb3.append(" height: ");
        sb3.append(fLIZJ);
        sb3.append(" surfaceWidth:");
        sb3.append(f);
        sb3.append(" surfaceHeight:");
        sb3.append(f2);
        StringBuilderCache.release(sb3);
        c719870S5m2.LIZJ();
        ArrayList arrayList2 = new ArrayList(8);
        do {
            float f13 = fArr2[i];
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(f13);
            sb4.append(' ');
            arrayList2.add(StringBuilderCache.release(sb4));
            i++;
        } while (i < 8);
        arrayList2.toString();
        c719870S5m2.LIZJ();
    }
}
