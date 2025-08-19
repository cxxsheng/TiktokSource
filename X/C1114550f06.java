package X;

import O.O;
import com.ss.android.vesdk.ROTATE_DEGREE;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f06, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114550f06 {
    public final String[] LIZ;
    public final String[] LIZIZ;
    public final int[] LIZJ;
    public final int[] LIZLLL;
    public final float[] LJ;
    public final String[] LJFF;
    public final String[] LJI;
    public final int[] LJII;
    public final int[] LJIIIIZZ;
    public final float[] LJIIIZ;
    public final ROTATE_DEGREE[] LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1114550f06)) {
            return false;
        }
        C1114550f06 c1114550f06 = (C1114550f06) obj;
        return Intrinsics.areEqual(this.LIZ, c1114550f06.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1114550f06.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1114550f06.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1114550f06.LIZLLL) && Intrinsics.areEqual(this.LJ, c1114550f06.LJ) && Intrinsics.areEqual(this.LJFF, c1114550f06.LJFF) && Intrinsics.areEqual(this.LJI, c1114550f06.LJI) && Intrinsics.areEqual(this.LJII, c1114550f06.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1114550f06.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1114550f06.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1114550f06.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.LIZ) * 31;
        String[] strArr = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31) + Arrays.hashCode(this.LIZJ)) * 31) + Arrays.hashCode(this.LIZLLL)) * 31;
        float[] fArr = this.LJ;
        int iHashCode3 = (iHashCode2 + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31;
        String[] strArr2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (strArr2 == null ? 0 : Arrays.hashCode(strArr2))) * 31;
        String[] strArr3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (strArr3 == null ? 0 : Arrays.hashCode(strArr3))) * 31;
        int[] iArr = this.LJII;
        int iHashCode6 = (iHashCode5 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        int[] iArr2 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (iArr2 == null ? 0 : Arrays.hashCode(iArr2))) * 31;
        float[] fArr2 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (fArr2 == null ? 0 : Arrays.hashCode(fArr2))) * 31;
        ROTATE_DEGREE[] rotate_degreeArr = this.LJIIJ;
        return iHashCode8 + (rotate_degreeArr != null ? Arrays.hashCode(rotate_degreeArr) : 0);
    }

    public final String toString() {
        return O.C("ChangeResParamData(videoFilePaths=", Arrays.toString(this.LIZ), ", vFileInfos=", Arrays.toString(this.LIZIZ), ", vTrimIn=", Arrays.toString(this.LIZJ), ", vTrimOut=", Arrays.toString(this.LIZLLL), ", videoSpeed=", Arrays.toString(this.LJ), ", audioFilePaths=", Arrays.toString(this.LJFF), ", aFileInfos=", Arrays.toString(this.LJI), ", aTrimIn=", Arrays.toString(this.LJII), ", aTrimOut=", Arrays.toString(this.LJIIIIZZ), ", audioSpeed=", Arrays.toString(this.LJIIIZ), ", rotate=", Arrays.toString(this.LJIIJ), ')');
    }

    public C1114550f06(String[] videoFilePaths, String[] strArr, int[] vTrimIn, int[] vTrimOut, float[] fArr, String[] strArr2, String[] strArr3, int[] iArr, int[] iArr2, float[] fArr2, ROTATE_DEGREE[] rotate_degreeArr) {
        Intrinsics.checkNotNullParameter(videoFilePaths, "videoFilePaths");
        Intrinsics.checkNotNullParameter(vTrimIn, "vTrimIn");
        Intrinsics.checkNotNullParameter(vTrimOut, "vTrimOut");
        this.LIZ = videoFilePaths;
        this.LIZIZ = strArr;
        this.LIZJ = vTrimIn;
        this.LIZLLL = vTrimOut;
        this.LJ = fArr;
        this.LJFF = strArr2;
        this.LJI = strArr3;
        this.LJII = iArr;
        this.LJIIIIZZ = iArr2;
        this.LJIIIZ = fArr2;
        this.LJIIJ = rotate_degreeArr;
    }
}
