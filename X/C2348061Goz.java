package X;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import java.util.Arrays;

/* renamed from: X.1Goz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348061Goz {
    public static int LJIILJJIL = 1000;
    public int LIZ;
    public final C2348181GpB LIZIZ;
    public boolean LJFF;
    public int LJIIIIZZ;
    public final C2348191GpC LJIIJ;
    public int LJIIL;
    public final C2348081Gp1 LJIILIIL;
    public int LIZJ = 32;
    public int LIZLLL = 32;
    public boolean[] LJI = new boolean[32];
    public int LJII = 1;
    public int LJIIIZ = 32;
    public SolverVariable[] LJIIJJI = new SolverVariable[LJIILJJIL];
    public C2348081Gp1[] LJ = new C2348081Gp1[32];

    public final C2348081Gp1 LJIIJ() {
        Object obj;
        C2348191GpC c2348191GpC = this.LJIIJ;
        C2335301GMr c2335301GMr = c2348191GpC.LIZ;
        int i = c2335301GMr.LIZIZ;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c2335301GMr.LIZ;
            obj = objArr[i2];
            objArr[i2] = null;
            c2335301GMr.LIZIZ = i2;
        } else {
            obj = null;
        }
        C2348081Gp1 c2348081Gp1 = (C2348081Gp1) obj;
        if (c2348081Gp1 == null) {
            return new C2348081Gp1(c2348191GpC);
        }
        c2348081Gp1.LIZ = null;
        c2348081Gp1.LIZJ.LIZIZ();
        c2348081Gp1.LIZIZ = 0.0f;
        c2348081Gp1.LIZLLL = false;
        return c2348081Gp1;
    }

    public final SolverVariable LJIIJJI() {
        if (this.LJII + 1 >= this.LIZLLL) {
            LJIILIIL();
        }
        SolverVariable solverVariableLIZ = LIZ(SolverVariable.Type.SLACK);
        int i = this.LIZ + 1;
        this.LIZ = i;
        this.LJII++;
        solverVariableLIZ.LIZ = i;
        this.LJIIJ.LIZJ[i] = solverVariableLIZ;
        return solverVariableLIZ;
    }

    public final void LJIILIIL() {
        int i = this.LIZJ * 2;
        this.LIZJ = i;
        this.LJ = (C2348081Gp1[]) Arrays.copyOf(this.LJ, i);
        C2348191GpC c2348191GpC = this.LJIIJ;
        c2348191GpC.LIZJ = (SolverVariable[]) Arrays.copyOf(c2348191GpC.LIZJ, this.LIZJ);
        int i2 = this.LIZJ;
        this.LJI = new boolean[i2];
        this.LIZLLL = i2;
        this.LJIIIZ = i2;
    }

    public C2348061Goz() {
        int i = 0;
        while (true) {
            C2348081Gp1[] c2348081Gp1Arr = this.LJ;
            if (i < c2348081Gp1Arr.length) {
                C2348081Gp1 c2348081Gp1 = c2348081Gp1Arr[i];
                if (c2348081Gp1 != null) {
                    C2335301GMr c2335301GMr = this.LJIIJ.LIZ;
                    int i2 = c2335301GMr.LIZIZ;
                    Object[] objArr = c2335301GMr.LIZ;
                    if (i2 < objArr.length) {
                        objArr[i2] = c2348081Gp1;
                        c2335301GMr.LIZIZ = i2 + 1;
                    }
                }
                c2348081Gp1Arr[i] = null;
                i++;
            } else {
                C2348191GpC c2348191GpC = new C2348191GpC();
                this.LJIIJ = c2348191GpC;
                this.LIZIZ = new C2348181GpB(c2348191GpC);
                this.LJIILIIL = new C2348081Gp1(c2348191GpC);
                return;
            }
        }
    }

    public final void LJIILLIIL() {
        C2348191GpC c2348191GpC;
        int i = 0;
        while (true) {
            c2348191GpC = this.LJIIJ;
            SolverVariable[] solverVariableArr = c2348191GpC.LIZJ;
            if (i >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i];
            if (solverVariable != null) {
                solverVariable.LIZJ();
            }
            i++;
        }
        C2335301GMr c2335301GMr = c2348191GpC.LIZIZ;
        SolverVariable[] solverVariableArr2 = this.LJIIJJI;
        int length = this.LJIIL;
        c2335301GMr.getClass();
        if (length > solverVariableArr2.length) {
            length = solverVariableArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            SolverVariable solverVariable2 = solverVariableArr2[i2];
            int i3 = c2335301GMr.LIZIZ;
            Object[] objArr = c2335301GMr.LIZ;
            if (i3 < objArr.length) {
                objArr[i3] = solverVariable2;
                c2335301GMr.LIZIZ = i3 + 1;
            }
        }
        this.LJIIL = 0;
        Arrays.fill(this.LJIIJ.LIZJ, (Object) null);
        this.LIZ = 0;
        C2348181GpB c2348181GpB = this.LIZIZ;
        c2348181GpB.LIZJ.LIZIZ();
        c2348181GpB.LIZ = null;
        c2348181GpB.LIZIZ = 0.0f;
        this.LJII = 1;
        for (int i4 = 0; i4 < this.LJIIIIZZ; i4++) {
            this.LJ[i4].getClass();
        }
        int i5 = 0;
        while (true) {
            C2348081Gp1[] c2348081Gp1Arr = this.LJ;
            if (i5 < c2348081Gp1Arr.length) {
                C2348081Gp1 c2348081Gp1 = c2348081Gp1Arr[i5];
                if (c2348081Gp1 != null) {
                    C2335301GMr c2335301GMr2 = this.LJIIJ.LIZ;
                    int i6 = c2335301GMr2.LIZIZ;
                    Object[] objArr2 = c2335301GMr2.LIZ;
                    if (i6 < objArr2.length) {
                        objArr2[i6] = c2348081Gp1;
                        c2335301GMr2.LIZIZ = i6 + 1;
                    }
                }
                c2348081Gp1Arr[i5] = null;
                i5++;
            } else {
                this.LJIIIIZZ = 0;
                return;
            }
        }
    }

    public static int LJIIL(ConstraintAnchor constraintAnchor) {
        SolverVariable solverVariable = constraintAnchor.LJIIIIZZ;
        if (solverVariable != null) {
            return (int) (solverVariable.LIZLLL + 0.5f);
        }
        return 0;
    }

    public final void LJII(C2348081Gp1 c2348081Gp1) {
        C2348081Gp1[] c2348081Gp1Arr = this.LJ;
        int i = this.LJIIIIZZ;
        C2348081Gp1 c2348081Gp12 = c2348081Gp1Arr[i];
        if (c2348081Gp12 != null) {
            C2335301GMr c2335301GMr = this.LJIIJ.LIZ;
            int i2 = c2335301GMr.LIZIZ;
            Object[] objArr = c2335301GMr.LIZ;
            if (i2 < objArr.length) {
                objArr[i2] = c2348081Gp12;
                c2335301GMr.LIZIZ = i2 + 1;
            }
        }
        c2348081Gp1Arr[i] = c2348081Gp1;
        SolverVariable solverVariable = c2348081Gp1.LIZ;
        solverVariable.LIZIZ = i;
        this.LJIIIIZZ = i + 1;
        solverVariable.LIZLLL(c2348081Gp1);
    }

    public final SolverVariable LJIIIIZZ(int i) {
        if (this.LJII + 1 >= this.LIZLLL) {
            LJIILIIL();
        }
        SolverVariable solverVariableLIZ = LIZ(SolverVariable.Type.ERROR);
        int i2 = this.LIZ + 1;
        this.LIZ = i2;
        this.LJII++;
        solverVariableLIZ.LIZ = i2;
        solverVariableLIZ.LIZJ = i;
        this.LJIIJ.LIZJ[i2] = solverVariableLIZ;
        this.LIZIZ.LJ(solverVariableLIZ);
        return solverVariableLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    public final SolverVariable LIZ(SolverVariable.Type type) {
        C2335301GMr c2335301GMr = this.LJIIJ.LIZIZ;
        int i = c2335301GMr.LIZIZ;
        SolverVariable solverVariable = null;
        if (i > 0) {
            int i2 = i - 1;
            ?? r1 = c2335301GMr.LIZ;
            ?? r0 = r1[i2];
            r1[i2] = 0;
            c2335301GMr.LIZIZ = i2;
            solverVariable = r0;
        }
        SolverVariable solverVariable2 = solverVariable;
        if (solverVariable2 == null) {
            solverVariable2 = new SolverVariable(type);
            solverVariable2.LJFF = type;
        } else {
            solverVariable2.LIZJ();
            solverVariable2.LJFF = type;
        }
        int i3 = this.LJIIL;
        int i4 = LJIILJJIL;
        if (i3 >= i4) {
            int i5 = i4 * 2;
            LJIILJJIL = i5;
            this.LJIIJJI = (SolverVariable[]) Arrays.copyOf(this.LJIIJJI, i5);
        }
        SolverVariable[] solverVariableArr = this.LJIIJJI;
        int i6 = this.LJIIL;
        this.LJIIL = i6 + 1;
        solverVariableArr[i6] = solverVariable2;
        return solverVariable2;
    }

    public final SolverVariable LJIIIZ(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.LJII + 1 >= this.LIZLLL) {
            LJIILIIL();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.LJIIIIZZ;
            if (solverVariable == null) {
                constraintAnchor.LJ();
                solverVariable = constraintAnchor.LJIIIIZZ;
            }
            int i = solverVariable.LIZ;
            if (i != -1) {
                if (i > this.LIZ || this.LJIIJ.LIZJ[i] == null) {
                    if (i != -1) {
                        solverVariable.LIZJ();
                    }
                    int i2 = this.LIZ + 1;
                    this.LIZ = i2;
                    this.LJII++;
                    solverVariable.LIZ = i2;
                    solverVariable.LJFF = SolverVariable.Type.UNRESTRICTED;
                    this.LJIIJ.LIZJ[i2] = solverVariable;
                }
            } else {
                int i22 = this.LIZ + 1;
                this.LIZ = i22;
                this.LJII++;
                solverVariable.LIZ = i22;
                solverVariable.LJFF = SolverVariable.Type.UNRESTRICTED;
                this.LJIIJ.LIZJ[i22] = solverVariable;
            }
        }
        return solverVariable;
    }

    public final void LJIIZILJ(C2348081Gp1 c2348081Gp1) {
        if (this.LJIIIIZZ > 0) {
            C2348071Gp0 c2348071Gp0 = c2348081Gp1.LIZJ;
            C2348081Gp1[] c2348081Gp1Arr = this.LJ;
            int i = c2348071Gp0.LJII;
            loop0: while (true) {
                for (int i2 = 0; i != -1 && i2 < c2348071Gp0.LIZ; i2++) {
                    SolverVariable solverVariable = c2348071Gp0.LIZJ.LIZJ[c2348071Gp0.LJ[i]];
                    if (solverVariable.LIZIZ != -1) {
                        float f = c2348071Gp0.LJI[i];
                        c2348071Gp0.LJI(solverVariable, true);
                        C2348081Gp1 c2348081Gp12 = c2348081Gp1Arr[solverVariable.LIZIZ];
                        if (!c2348081Gp12.LIZLLL) {
                            C2348071Gp0 c2348071Gp02 = c2348081Gp12.LIZJ;
                            int i3 = c2348071Gp02.LJII;
                            for (int i4 = 0; i3 != -1 && i4 < c2348071Gp02.LIZ; i4++) {
                                c2348071Gp0.LIZ(c2348071Gp0.LIZJ.LIZJ[c2348071Gp02.LJ[i3]], c2348071Gp02.LJI[i3] * f, true);
                                i3 = c2348071Gp02.LJFF[i3];
                            }
                        }
                        c2348081Gp1.LIZIZ += c2348081Gp12.LIZIZ * f;
                        c2348081Gp12.LIZ.LIZIZ(c2348081Gp1);
                        i = c2348071Gp0.LJII;
                    } else {
                        i = c2348071Gp0.LJFF[i];
                    }
                }
                break loop0;
            }
            if (c2348081Gp1.LIZJ.LIZ == 0) {
                c2348081Gp1.LIZLLL = true;
            }
        }
    }

    public final void LJIILJJIL(C2348181GpB c2348181GpB) {
        LJIIZILJ(c2348181GpB);
        int i = 0;
        while (true) {
            float f = 0.0f;
            if (i >= this.LJIIIIZZ) {
                break;
            }
            C2348081Gp1 c2348081Gp1 = this.LJ[i];
            if (c2348081Gp1.LIZ.LJFF != SolverVariable.Type.UNRESTRICTED && c2348081Gp1.LIZIZ < 0.0f) {
                boolean z = false;
                int i2 = 0;
                do {
                    i2++;
                    float f2 = Float.MAX_VALUE;
                    int i3 = -1;
                    int i4 = -1;
                    int i5 = 0;
                    for (int i6 = 0; i6 < this.LJIIIIZZ; i6++) {
                        C2348081Gp1 c2348081Gp12 = this.LJ[i6];
                        if (c2348081Gp12.LIZ.LJFF != SolverVariable.Type.UNRESTRICTED && !c2348081Gp12.LIZLLL && c2348081Gp12.LIZIZ < f) {
                            int i7 = 1;
                            while (i7 < this.LJII) {
                                SolverVariable solverVariable = this.LJIIJ.LIZJ[i7];
                                float fLIZJ = c2348081Gp12.LIZJ.LIZJ(solverVariable);
                                if (fLIZJ > f) {
                                    int i8 = 0;
                                    do {
                                        float f3 = solverVariable.LJ[i8] / fLIZJ;
                                        if ((f3 < f2 && i8 == i5) || i8 > i5) {
                                            i5 = i8;
                                            f2 = f3;
                                            i3 = i6;
                                            i4 = i7;
                                        }
                                        i8++;
                                    } while (i8 < 7);
                                }
                                i7++;
                                f = 0.0f;
                            }
                        }
                    }
                    if (i3 != -1) {
                        C2348081Gp1 c2348081Gp13 = this.LJ[i3];
                        c2348081Gp13.LIZ.LIZIZ = -1;
                        c2348081Gp13.LIZLLL(this.LJIIJ.LIZJ[i4]);
                        SolverVariable solverVariable2 = c2348081Gp13.LIZ;
                        solverVariable2.LIZIZ = i3;
                        solverVariable2.LIZLLL(c2348081Gp13);
                    } else {
                        z = true;
                    }
                    if (i2 > this.LJII / 2) {
                        break;
                    } else {
                        f = 0.0f;
                    }
                } while (!z);
            } else {
                i++;
            }
        }
        LJIILL(c2348181GpB);
        for (int i9 = 0; i9 < this.LJIIIIZZ; i9++) {
            C2348081Gp1 c2348081Gp14 = this.LJ[i9];
            c2348081Gp14.LIZ.LIZLLL = c2348081Gp14.LIZIZ;
        }
    }

    public final void LJIILL(C2348081Gp1 c2348081Gp1) {
        C2348071Gp0 c2348071Gp0;
        int i;
        for (int i2 = 0; i2 < this.LJII; i2++) {
            this.LJI[i2] = false;
        }
        int i3 = 0;
        while (true) {
            i3++;
            if (i3 >= this.LJII * 2) {
                return;
            }
            SolverVariable solverVariable = c2348081Gp1.LIZ;
            if (solverVariable != null) {
                this.LJI[solverVariable.LIZ] = true;
            }
            SolverVariable solverVariableLIZLLL = c2348081Gp1.LIZJ.LIZLLL(this.LJI, null);
            if (solverVariableLIZLLL != null) {
                boolean[] zArr = this.LJI;
                int i4 = solverVariableLIZLLL.LIZ;
                if (zArr[i4]) {
                    return;
                }
                zArr[i4] = true;
                float f = Float.MAX_VALUE;
                int i5 = -1;
                for (int i6 = 0; i6 < this.LJIIIIZZ; i6++) {
                    C2348081Gp1 c2348081Gp12 = this.LJ[i6];
                    if (c2348081Gp12.LIZ.LJFF != SolverVariable.Type.UNRESTRICTED && !c2348081Gp12.LIZLLL && (i = (c2348071Gp0 = c2348081Gp12.LIZJ).LJII) != -1) {
                        int i7 = 0;
                        while (true) {
                            if (i == -1 || i7 >= c2348071Gp0.LIZ) {
                                break;
                            }
                            if (c2348071Gp0.LJ[i] == solverVariableLIZLLL.LIZ) {
                                float fLIZJ = c2348081Gp12.LIZJ.LIZJ(solverVariableLIZLLL);
                                if (fLIZJ < 0.0f) {
                                    float f2 = (-c2348081Gp12.LIZIZ) / fLIZJ;
                                    if (f2 < f) {
                                        i5 = i6;
                                        f = f2;
                                    }
                                }
                            } else {
                                i = c2348071Gp0.LJFF[i];
                                i7++;
                            }
                        }
                    }
                }
                if (i5 > -1) {
                    C2348081Gp1 c2348081Gp13 = this.LJ[i5];
                    c2348081Gp13.LIZ.LIZIZ = -1;
                    c2348081Gp13.LIZLLL(solverVariableLIZLLL);
                    SolverVariable solverVariable2 = c2348081Gp13.LIZ;
                    solverVariable2.LIZIZ = i5;
                    solverVariable2.LIZLLL(c2348081Gp13);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C2348081Gp1 r18) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2348061Goz.LIZJ(X.1Gp1):void");
    }

    public final void LIZLLL(SolverVariable solverVariable, int i) {
        int i2 = solverVariable.LIZIZ;
        if (i2 != -1) {
            C2348081Gp1 c2348081Gp1 = this.LJ[i2];
            if (c2348081Gp1.LIZLLL) {
                c2348081Gp1.LIZIZ = i;
                return;
            }
            if (c2348081Gp1.LIZJ.LIZ == 0) {
                c2348081Gp1.LIZLLL = true;
                c2348081Gp1.LIZIZ = i;
                return;
            }
            C2348081Gp1 c2348081Gp1LJIIJ = LJIIJ();
            if (i < 0) {
                c2348081Gp1LJIIJ.LIZIZ = -i;
                c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable, 1.0f);
            } else {
                c2348081Gp1LJIIJ.LIZIZ = i;
                c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable, -1.0f);
            }
            LIZJ(c2348081Gp1LJIIJ);
            return;
        }
        C2348081Gp1 c2348081Gp1LJIIJ2 = LJIIJ();
        c2348081Gp1LJIIJ2.LIZ = solverVariable;
        float f = i;
        solverVariable.LIZLLL = f;
        c2348081Gp1LJIIJ2.LIZIZ = f;
        c2348081Gp1LJIIJ2.LIZLLL = true;
        LIZJ(c2348081Gp1LJIIJ2);
    }

    public final void LJ(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C2348081Gp1 c2348081Gp1LJIIJ = LJIIJ();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            }
            c2348081Gp1LJIIJ.LIZIZ = i;
        }
        if (!z) {
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable, -1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable2, 1.0f);
        } else {
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable, 1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable2, -1.0f);
        }
        if (i2 != 6) {
            c2348081Gp1LJIIJ.LIZ(this, i2);
        }
        LIZJ(c2348081Gp1LJIIJ);
    }

    public final void LJFF(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C2348081Gp1 c2348081Gp1LJIIJ = LJIIJ();
        SolverVariable solverVariableLJIIJJI = LJIIJJI();
        solverVariableLJIIJJI.LIZJ = 0;
        c2348081Gp1LJIIJ.LIZIZ(solverVariable, solverVariable2, solverVariableLJIIJJI, i);
        if (i2 != 6) {
            c2348081Gp1LJIIJ.LIZJ.LJFF(LJIIIIZZ(i2), (int) (c2348081Gp1LJIIJ.LIZJ.LIZJ(solverVariableLJIIJJI) * (-1.0f)));
        }
        LIZJ(c2348081Gp1LJIIJ);
    }

    public final void LJI(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        C2348081Gp1 c2348081Gp1LJIIJ = LJIIJ();
        SolverVariable solverVariableLJIIJJI = LJIIJJI();
        solverVariableLJIIJJI.LIZJ = 0;
        c2348081Gp1LJIIJ.LIZJ(solverVariable, solverVariable2, solverVariableLJIIJJI, i);
        if (i2 != 6) {
            c2348081Gp1LJIIJ.LIZJ.LJFF(LJIIIIZZ(i2), (int) (c2348081Gp1LJIIJ.LIZJ.LIZJ(solverVariableLJIIJJI) * (-1.0f)));
        }
        LIZJ(c2348081Gp1LJIIJ);
    }

    public final void LIZIZ(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        C2348081Gp1 c2348081Gp1LJIIJ = LJIIJ();
        if (solverVariable2 == solverVariable3) {
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable, 1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable4, 1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable2, -2.0f);
        } else if (f == 0.5f) {
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable, 1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable2, -1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable3, -1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                c2348081Gp1LJIIJ.LIZIZ = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable, -1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable2, 1.0f);
            c2348081Gp1LJIIJ.LIZIZ = i;
        } else if (f >= 1.0f) {
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable3, -1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable4, 1.0f);
            c2348081Gp1LJIIJ.LIZIZ = i2;
        } else {
            float f2 = 1.0f - f;
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable, f2 * 1.0f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable2, f2 * (-1.0f));
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable3, (-1.0f) * f);
            c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                c2348081Gp1LJIIJ.LIZIZ = ((-i) * f2) + (i2 * f);
            }
        }
        if (i3 != 6) {
            c2348081Gp1LJIIJ.LIZ(this, i3);
        }
        LIZJ(c2348081Gp1LJIIJ);
    }
}
