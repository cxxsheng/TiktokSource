package androidx.constraintlayout.solver;

import X.C2348071Gp0;
import X.C2348081Gp1;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes48.dex */
public final class SolverVariable {
    public int LIZJ;
    public float LIZLLL;
    public Type LJFF;
    public int LJII;
    public int LJIIIIZZ;
    public int LIZ = -1;
    public int LIZIZ = -1;
    public final float[] LJ = new float[7];
    public C2348081Gp1[] LJI = new C2348081Gp1[8];

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public final void LIZJ() {
        this.LJFF = Type.UNKNOWN;
        this.LIZJ = 0;
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZLLL = 0.0f;
        this.LJII = 0;
        this.LJIIIIZZ = 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append((String) null);
        return StringBuilderCache.release(sb);
    }

    public SolverVariable(Type type) {
        this.LJFF = type;
    }

    public final void LIZ(C2348081Gp1 c2348081Gp1) {
        int i = 0;
        while (true) {
            int i2 = this.LJII;
            if (i < i2) {
                if (this.LJI[i] == c2348081Gp1) {
                    return;
                } else {
                    i++;
                }
            } else {
                C2348081Gp1[] c2348081Gp1Arr = this.LJI;
                if (i2 >= c2348081Gp1Arr.length) {
                    this.LJI = (C2348081Gp1[]) Arrays.copyOf(c2348081Gp1Arr, c2348081Gp1Arr.length * 2);
                }
                C2348081Gp1[] c2348081Gp1Arr2 = this.LJI;
                int i3 = this.LJII;
                c2348081Gp1Arr2[i3] = c2348081Gp1;
                this.LJII = i3 + 1;
                return;
            }
        }
    }

    public final void LIZIZ(C2348081Gp1 c2348081Gp1) {
        int i = this.LJII;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.LJI[i2] == c2348081Gp1) {
                for (int i3 = 0; i3 < (i - i2) - 1; i3++) {
                    C2348081Gp1[] c2348081Gp1Arr = this.LJI;
                    int i4 = i2 + i3;
                    c2348081Gp1Arr[i4] = c2348081Gp1Arr[i4 + 1];
                }
                this.LJII--;
                return;
            }
        }
    }

    public final void LIZLLL(C2348081Gp1 c2348081Gp1) {
        int i = this.LJII;
        for (int i2 = 0; i2 < i; i2++) {
            C2348081Gp1 c2348081Gp12 = this.LJI[i2];
            C2348071Gp0 c2348071Gp0 = c2348081Gp12.LIZJ;
            int i3 = c2348071Gp0.LJII;
            while (true) {
                for (int i4 = 0; i3 != -1 && i4 < c2348071Gp0.LIZ; i4++) {
                    int i5 = c2348071Gp0.LJ[i3];
                    SolverVariable solverVariable = c2348081Gp1.LIZ;
                    if (i5 == solverVariable.LIZ) {
                        float f = c2348071Gp0.LJI[i3];
                        c2348071Gp0.LJI(solverVariable, false);
                        C2348071Gp0 c2348071Gp02 = c2348081Gp1.LIZJ;
                        int i6 = c2348071Gp02.LJII;
                        for (int i7 = 0; i6 != -1 && i7 < c2348071Gp02.LIZ; i7++) {
                            c2348071Gp0.LIZ(c2348071Gp0.LIZJ.LIZJ[c2348071Gp02.LJ[i6]], c2348071Gp02.LJI[i6] * f, false);
                            i6 = c2348071Gp02.LJFF[i6];
                        }
                        c2348081Gp12.LIZIZ += c2348081Gp1.LIZIZ * f;
                        i3 = c2348071Gp0.LJII;
                    } else {
                        i3 = c2348071Gp0.LJFF[i3];
                    }
                }
            }
        }
        this.LJII = 0;
    }
}
