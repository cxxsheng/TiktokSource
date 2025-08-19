package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206751BIg {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public float LJ;
    public float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public final int[] LJIIL;
    public final int[] LJIILIIL;
    public final float LJIILJJIL;
    public final float LJIILL;
    public final int[] LJIILLIIL;
    public final int[] LJIIZILJ;
    public int[] LJIJ;

    public C2206751BIg() {
        this(0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0.0f, null, null, 524287);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2206751BIg)) {
            return false;
        }
        C2206751BIg c2206751BIg = (C2206751BIg) obj;
        return this.LIZ == c2206751BIg.LIZ && this.LIZIZ == c2206751BIg.LIZIZ && Float.compare(this.LIZJ, c2206751BIg.LIZJ) == 0 && Float.compare(this.LIZLLL, c2206751BIg.LIZLLL) == 0 && Float.compare(this.LJ, c2206751BIg.LJ) == 0 && Float.compare(this.LJFF, c2206751BIg.LJFF) == 0 && Float.compare(this.LJI, c2206751BIg.LJI) == 0 && Float.compare(this.LJII, c2206751BIg.LJII) == 0 && Float.compare(this.LJIIIIZZ, c2206751BIg.LJIIIIZZ) == 0 && Float.compare(this.LJIIIZ, c2206751BIg.LJIIIZ) == 0 && Float.compare(this.LJIIJ, c2206751BIg.LJIIJ) == 0 && Float.compare(this.LJIIJJI, c2206751BIg.LJIIJJI) == 0 && Intrinsics.areEqual(this.LJIIL, c2206751BIg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2206751BIg.LJIILIIL) && Float.compare(this.LJIILJJIL, c2206751BIg.LJIILJJIL) == 0 && Float.compare(this.LJIILL, c2206751BIg.LJIILL) == 0 && Intrinsics.areEqual(this.LJIILLIIL, c2206751BIg.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c2206751BIg.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c2206751BIg.LJIJ);
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII)) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31) + Float.floatToIntBits(this.LJIIIZ)) * 31) + Float.floatToIntBits(this.LJIIJ)) * 31) + Float.floatToIntBits(this.LJIIJJI)) * 31) + Arrays.hashCode(this.LJIIL)) * 31) + Arrays.hashCode(this.LJIILIIL)) * 31) + Float.floatToIntBits(this.LJIILJJIL)) * 31) + Float.floatToIntBits(this.LJIILL)) * 31) + Arrays.hashCode(this.LJIILLIIL)) * 31) + Arrays.hashCode(this.LJIIZILJ)) * 31) + Arrays.hashCode(this.LJIJ);
    }

    public final String toString() {
        return "ScalePoint(viewWidth=" + this.LIZ + ", viewHeight=" + this.LIZIZ + ", startScaleX=" + this.LIZJ + ", startScaleY=" + this.LIZLLL + ", currentScaleX=" + this.LJ + ", currentScaleY=" + this.LJFF + ", endScaleX=" + this.LJI + ", endScaleY=" + this.LJII + ", startTranslationX=" + this.LJIIIIZZ + ", startTranslationY=" + this.LJIIIZ + ", extraTranslationX=" + this.LJIIJ + ", extraTranslationY=" + this.LJIIJJI + ", curClipArray=" + Arrays.toString(this.LJIIL) + ", destClipArray=" + Arrays.toString(this.LJIILIIL) + ", curRadius=" + this.LJIILJJIL + ", destRadius=" + this.LJIILL + ", surfacePos=" + Arrays.toString(this.LJIILLIIL) + ", buttonCoverPos=" + Arrays.toString(this.LJIIZILJ) + ", finalCoverPos=" + Arrays.toString(this.LJIJ) + ')';
    }

    public final int[] LIZ() {
        int[] iArr = this.LJIIL;
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int[] iArr2 = this.LJIILIIL;
        int i5 = iArr2[0];
        int i6 = iArr2[1];
        int i7 = iArr2[2];
        int i8 = iArr2[3];
        float f = (this.LJFF - this.LIZLLL) / this.LJII;
        float f2 = (this.LJ - this.LIZJ) / this.LJI;
        return new int[]{(int) (((i5 - i) * f2) + i), (int) (((i6 - i2) * f) + i2), (int) (((i7 - i3) * f2) + i3), (int) (((i8 - i4) * f) + i4)};
    }

    public C2206751BIg(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int[] iArr, int[] iArr2, float f9, int[] iArr3, int[] iArr4, int i3) {
        int[] finalCoverPos;
        float f10 = f4;
        float f11 = f3;
        float f12 = f2;
        float f13 = f;
        int[] curClipArray = iArr;
        float f14 = f8;
        float f15 = f7;
        float f16 = f5;
        int[] buttonCoverPos = iArr4;
        int[] surfacePos = iArr3;
        float f17 = f9;
        int[] destClipArray = iArr2;
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int i5 = (i3 & 2) == 0 ? i2 : 0;
        f13 = (i3 & 4) != 0 ? 0.0f : f13;
        f12 = (i3 & 8) != 0 ? 0.0f : f12;
        f11 = (i3 & 16) != 0 ? 0.0f : f11;
        f10 = (i3 & 32) != 0 ? 0.0f : f10;
        f16 = (i3 & 64) != 0 ? 1.0f : f16;
        float f18 = (i3 & 128) == 0 ? f6 : 1.0f;
        f15 = (i3 & 256) != 0 ? 0.0f : f15;
        f14 = (i3 & 512) != 0 ? 0.0f : f14;
        curClipArray = (i3 & 4096) != 0 ? new int[4] : curClipArray;
        destClipArray = (i3 & 8192) != 0 ? new int[4] : destClipArray;
        f17 = (i3 & 16384) != 0 ? 0.0f : f17;
        surfacePos = (65536 & i3) != 0 ? new int[4] : surfacePos;
        buttonCoverPos = (131072 & i3) != 0 ? new int[4] : buttonCoverPos;
        if ((i3 & 262144) != 0) {
            finalCoverPos = new int[4];
        } else {
            finalCoverPos = null;
        }
        Intrinsics.checkNotNullParameter(curClipArray, "curClipArray");
        Intrinsics.checkNotNullParameter(destClipArray, "destClipArray");
        Intrinsics.checkNotNullParameter(surfacePos, "surfacePos");
        Intrinsics.checkNotNullParameter(buttonCoverPos, "buttonCoverPos");
        Intrinsics.checkNotNullParameter(finalCoverPos, "finalCoverPos");
        this.LIZ = i4;
        this.LIZIZ = i5;
        this.LIZJ = f13;
        this.LIZLLL = f12;
        this.LJ = f11;
        this.LJFF = f10;
        this.LJI = f16;
        this.LJII = f18;
        this.LJIIIIZZ = f15;
        this.LJIIIZ = f14;
        this.LJIIJ = 0.0f;
        this.LJIIJJI = 0.0f;
        this.LJIIL = curClipArray;
        this.LJIILIIL = destClipArray;
        this.LJIILJJIL = f17;
        this.LJIILL = 0.0f;
        this.LJIILLIIL = surfacePos;
        this.LJIIZILJ = buttonCoverPos;
        this.LJIJ = buttonCoverPos;
    }
}
