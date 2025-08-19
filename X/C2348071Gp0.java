package X;

import androidx.constraintlayout.solver.SolverVariable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.1Gp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348071Gp0 {
    public int LIZ;
    public final C2348081Gp1 LIZIZ;
    public final C2348191GpC LIZJ;
    public int LIZLLL = 8;
    public int[] LJ = new int[8];
    public int[] LJFF = new int[8];
    public float[] LJI = new float[8];
    public int LJII = -1;
    public int LJIIIIZZ = -1;
    public boolean LJIIIZ;

    public final void LIZIZ() {
        int i = this.LJII;
        for (int i2 = 0; i != -1 && i2 < this.LIZ; i2++) {
            SolverVariable solverVariable = this.LIZJ.LIZJ[this.LJ[i]];
            if (solverVariable != null) {
                solverVariable.LIZIZ(this.LIZIZ);
            }
            i = this.LJFF[i];
        }
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = false;
        this.LIZ = 0;
    }

    public final String toString() {
        int i = this.LJII;
        String strRelease = "";
        for (int i2 = 0; i != -1 && i2 < this.LIZ; i2++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(" -> ");
            String strRelease2 = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease2);
            sb2.append(this.LJI[i]);
            sb2.append(" : ");
            String strRelease3 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease3);
            sb3.append(this.LIZJ.LIZJ[this.LJ[i]]);
            strRelease = StringBuilderCache.release(sb3);
            i = this.LJFF[i];
        }
        return strRelease;
    }

    public final float LIZJ(SolverVariable solverVariable) {
        int i = this.LJII;
        for (int i2 = 0; i != -1 && i2 < this.LIZ; i2++) {
            if (this.LJ[i] == solverVariable.LIZ) {
                return this.LJI[i];
            }
            i = this.LJFF[i];
        }
        return 0.0f;
    }

    public final SolverVariable LJ(int i) {
        int i2 = this.LJII;
        for (int i3 = 0; i2 != -1 && i3 < this.LIZ; i3++) {
            if (i3 == i) {
                return this.LIZJ.LIZJ[this.LJ[i2]];
            }
            i2 = this.LJFF[i2];
        }
        return null;
    }

    public C2348071Gp0(C2348081Gp1 c2348081Gp1, C2348191GpC c2348191GpC) {
        this.LIZIZ = c2348081Gp1;
        this.LIZJ = c2348191GpC;
    }

    public final SolverVariable LIZLLL(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int i = this.LJII;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.LIZ; i2++) {
            float f2 = this.LJI[i];
            if (f2 < 0.0f) {
                SolverVariable solverVariable3 = this.LIZJ.LIZJ[this.LJ[i]];
                if ((zArr == null || !zArr[solverVariable3.LIZ]) && solverVariable3 != solverVariable && (((type = solverVariable3.LJFF) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && f2 < f)) {
                    f = f2;
                    solverVariable2 = solverVariable3;
                }
            }
            i = this.LJFF[i];
        }
        return solverVariable2;
    }

    public final float LJI(SolverVariable solverVariable, boolean z) {
        int i = this.LJII;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.LIZ) {
            if (this.LJ[i] == solverVariable.LIZ) {
                if (i == this.LJII) {
                    this.LJII = this.LJFF[i];
                } else {
                    int[] iArr = this.LJFF;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.LIZIZ(this.LIZIZ);
                }
                solverVariable.LJIIIIZZ--;
                this.LIZ--;
                this.LJ[i] = -1;
                if (this.LJIIIZ) {
                    this.LJIIIIZZ = i;
                }
                return this.LJI[i];
            }
            i2++;
            i3 = i;
            i = this.LJFF[i];
        }
        return 0.0f;
    }

    public final void LJFF(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            LJI(solverVariable, true);
            return;
        }
        int i = this.LJII;
        if (i == -1) {
            this.LJII = 0;
            this.LJI[0] = f;
            this.LJ[0] = solverVariable.LIZ;
            this.LJFF[0] = -1;
            solverVariable.LJIIIIZZ++;
            solverVariable.LIZ(this.LIZIZ);
            this.LIZ++;
            if (!this.LJIIIZ) {
                int i2 = this.LJIIIIZZ + 1;
                this.LJIIIIZZ = i2;
                int[] iArr = this.LJ;
                if (i2 >= iArr.length) {
                    this.LJIIIZ = true;
                    this.LJIIIIZZ = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.LIZ; i4++) {
            int i5 = this.LJ[i];
            int i6 = solverVariable.LIZ;
            if (i5 == i6) {
                this.LJI[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.LJFF[i];
        }
        int length = this.LJIIIIZZ;
        int i7 = length + 1;
        if (this.LJIIIZ) {
            int[] iArr2 = this.LJ;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = this.LJ;
        if (length >= iArr3.length && this.LIZ < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.LJ;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = this.LJ;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.LIZLLL * 2;
            this.LIZLLL = i9;
            this.LJIIIZ = false;
            this.LJIIIIZZ = length - 1;
            this.LJI = Arrays.copyOf(this.LJI, i9);
            this.LJ = Arrays.copyOf(this.LJ, this.LIZLLL);
            this.LJFF = Arrays.copyOf(this.LJFF, this.LIZLLL);
        }
        this.LJ[length] = solverVariable.LIZ;
        this.LJI[length] = f;
        if (i3 != -1) {
            int[] iArr6 = this.LJFF;
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            this.LJFF[length] = this.LJII;
            this.LJII = length;
        }
        solverVariable.LJIIIIZZ++;
        solverVariable.LIZ(this.LIZIZ);
        int i10 = this.LIZ + 1;
        this.LIZ = i10;
        if (!this.LJIIIZ) {
            this.LJIIIIZZ++;
        }
        int[] iArr7 = this.LJ;
        if (i10 >= iArr7.length) {
            this.LJIIIZ = true;
        }
        if (this.LJIIIIZZ >= iArr7.length) {
            this.LJIIIZ = true;
            this.LJIIIIZZ = iArr7.length - 1;
        }
    }

    public final void LIZ(SolverVariable solverVariable, float f, boolean z) {
        if (f == 0.0f) {
            return;
        }
        int i = this.LJII;
        if (i == -1) {
            this.LJII = 0;
            this.LJI[0] = f;
            this.LJ[0] = solverVariable.LIZ;
            this.LJFF[0] = -1;
            solverVariable.LJIIIIZZ++;
            solverVariable.LIZ(this.LIZIZ);
            this.LIZ++;
            if (!this.LJIIIZ) {
                int i2 = this.LJIIIIZZ + 1;
                this.LJIIIIZZ = i2;
                int[] iArr = this.LJ;
                if (i2 >= iArr.length) {
                    this.LJIIIZ = true;
                    this.LJIIIIZZ = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.LIZ; i4++) {
            int i5 = this.LJ[i];
            int i6 = solverVariable.LIZ;
            if (i5 == i6) {
                float[] fArr = this.LJI;
                float f2 = fArr[i] + f;
                fArr[i] = f2;
                if (f2 == 0.0f) {
                    if (i == this.LJII) {
                        this.LJII = this.LJFF[i];
                    } else {
                        int[] iArr2 = this.LJFF;
                        iArr2[i3] = iArr2[i];
                    }
                    if (z) {
                        solverVariable.LIZIZ(this.LIZIZ);
                    }
                    if (this.LJIIIZ) {
                        this.LJIIIIZZ = i;
                    }
                    solverVariable.LJIIIIZZ--;
                    this.LIZ--;
                    return;
                }
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.LJFF[i];
        }
        int length = this.LJIIIIZZ;
        int i7 = length + 1;
        if (this.LJIIIZ) {
            int[] iArr3 = this.LJ;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i7;
        }
        int[] iArr4 = this.LJ;
        if (length >= iArr4.length && this.LIZ < iArr4.length) {
            int i8 = 0;
            while (true) {
                int[] iArr5 = this.LJ;
                if (i8 >= iArr5.length) {
                    break;
                }
                if (iArr5[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr6 = this.LJ;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i9 = this.LIZLLL * 2;
            this.LIZLLL = i9;
            this.LJIIIZ = false;
            this.LJIIIIZZ = length - 1;
            this.LJI = Arrays.copyOf(this.LJI, i9);
            this.LJ = Arrays.copyOf(this.LJ, this.LIZLLL);
            this.LJFF = Arrays.copyOf(this.LJFF, this.LIZLLL);
        }
        this.LJ[length] = solverVariable.LIZ;
        this.LJI[length] = f;
        if (i3 != -1) {
            int[] iArr7 = this.LJFF;
            iArr7[length] = iArr7[i3];
            iArr7[i3] = length;
        } else {
            this.LJFF[length] = this.LJII;
            this.LJII = length;
        }
        solverVariable.LJIIIIZZ++;
        solverVariable.LIZ(this.LIZIZ);
        this.LIZ++;
        if (!this.LJIIIZ) {
            this.LJIIIIZZ++;
        }
        int i10 = this.LJIIIIZZ;
        int[] iArr8 = this.LJ;
        if (i10 >= iArr8.length) {
            this.LJIIIZ = true;
            this.LJIIIIZZ = iArr8.length - 1;
        }
    }
}
