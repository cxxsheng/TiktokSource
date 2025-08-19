package X;

import androidx.constraintlayout.solver.SolverVariable;

/* renamed from: X.1Gp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2348081Gp1 {
    public SolverVariable LIZ;
    public float LIZIZ;
    public final C2348071Gp0 LIZJ;
    public boolean LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2348081Gp1.toString():java.lang.String");
    }

    public C2348081Gp1(C2348191GpC c2348191GpC) {
        this.LIZJ = new C2348071Gp0(this, c2348191GpC);
    }

    public final void LIZLLL(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.LIZ;
        if (solverVariable2 != null) {
            this.LIZJ.LJFF(solverVariable2, -1.0f);
            this.LIZ = null;
        }
        float fLJI = this.LIZJ.LJI(solverVariable, true) * (-1.0f);
        this.LIZ = solverVariable;
        if (fLJI == 1.0f) {
            return;
        }
        this.LIZIZ /= fLJI;
        C2348071Gp0 c2348071Gp0 = this.LIZJ;
        int i = c2348071Gp0.LJII;
        for (int i2 = 0; i != -1 && i2 < c2348071Gp0.LIZ; i2++) {
            float[] fArr = c2348071Gp0.LJI;
            fArr[i] = fArr[i] / fLJI;
            i = c2348071Gp0.LJFF[i];
        }
    }

    public final void LIZ(C2348061Goz c2348061Goz, int i) {
        this.LIZJ.LJFF(c2348061Goz.LJIIIIZZ(i), 1.0f);
        this.LIZJ.LJFF(c2348061Goz.LJIIIIZZ(i), -1.0f);
    }

    public final void LIZIZ(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            }
            this.LIZIZ = i;
        }
        if (!z) {
            this.LIZJ.LJFF(solverVariable, -1.0f);
            this.LIZJ.LJFF(solverVariable2, 1.0f);
            this.LIZJ.LJFF(solverVariable3, 1.0f);
        } else {
            this.LIZJ.LJFF(solverVariable, 1.0f);
            this.LIZJ.LJFF(solverVariable2, -1.0f);
            this.LIZJ.LJFF(solverVariable3, -1.0f);
        }
    }

    public final void LIZJ(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            }
            this.LIZIZ = i;
        }
        if (!z) {
            this.LIZJ.LJFF(solverVariable, -1.0f);
            this.LIZJ.LJFF(solverVariable2, 1.0f);
            this.LIZJ.LJFF(solverVariable3, -1.0f);
        } else {
            this.LIZJ.LJFF(solverVariable, 1.0f);
            this.LIZJ.LJFF(solverVariable2, -1.0f);
            this.LIZJ.LJFF(solverVariable3, 1.0f);
        }
    }
}
