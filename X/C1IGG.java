package X;

import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGG, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGG {
    public static final float[] LIZ = new float[2];
    public static final C1IGH LIZIZ = new C1IGH();

    public static C1IGH LIZIZ(NLEImage nleImage, float f, float f2) {
        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
        float[] fArr = LIZ;
        fArr[0] = f;
        fArr[1] = f2;
        if (C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_convertToNLEPoint(nleImage.LIZ, nleImage, fArr)))) {
            C1IGH c1igh = LIZIZ;
            c1igh.LIZ = fArr[0];
            c1igh.LIZIZ = fArr[1];
            return c1igh;
        }
        return null;
    }

    public static C1IGH LIZ(NLEImage nleImage, float f, float f2, float[] layerPosition) {
        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
        Intrinsics.checkNotNullParameter(layerPosition, "layerPosition");
        if (layerPosition.length < 8) {
            return null;
        }
        float fLJ = C1IGF.LJ(layerPosition);
        float fLJFF = C1IGF.LJFF(layerPosition);
        float fLIZ = C1IGF.LIZ(layerPosition);
        float fLIZIZ = C1IGF.LIZIZ(layerPosition);
        float[] fArr = LIZ;
        fArr[0] = ((f - 0.5f) * fLJFF) + fLIZ;
        fArr[1] = ((f2 - 0.5f) * fLJ) + fLIZIZ;
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[offset2NLE] width = ");
        sb.append(fLJFF);
        sb.append(" height = ");
        sb.append(fLJ);
        sb.append(" centerX = ");
        sb.append(fLIZ);
        sb.append(" centerY = ");
        sb.append(fLIZIZ);
        sb.append(" realX = ");
        sb.append(fArr[0]);
        sb.append(" realY = ");
        sb.append(fArr[1]);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        if (!C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_convertToNLEPoint(nleImage.LIZ, nleImage, fArr)))) {
            return null;
        }
        C1IGH c1igh = LIZIZ;
        c1igh.LIZ = fArr[0];
        c1igh.LIZIZ = fArr[1];
        return c1igh;
    }
}
