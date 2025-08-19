package X;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1Goy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348051Goy extends C2348151Gp8 {
    public final ConstraintAnchor LIZJ;
    public C2348051Goy LIZLLL;
    public float LJ;
    public C2348051Goy LJFF;
    public float LJI;
    public int LJII;
    public C2348051Goy LJIIIIZZ;
    public C2348171GpA LJIIIZ;
    public int LJIIJ = 1;
    public C2348171GpA LJIIJJI;

    public static String LJIIJJI(int i) {
        return i == 1 ? "DIRECT" : i == 2 ? "CENTER" : i == 3 ? "MATCH" : i == 4 ? "CHAIN" : i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public final void LJIIIZ() {
        this.LIZIZ = 0;
        this.LIZ.clear();
        this.LIZLLL = null;
        this.LJ = 0.0f;
        this.LJIIIZ = null;
        this.LJIIJ = 1;
        this.LJIIJJI = null;
        this.LJFF = null;
        this.LJI = 0.0f;
        this.LJIIIIZZ = null;
        this.LJII = 0;
    }

    public final String toString() {
        if (this.LIZIZ == 1) {
            if (this.LJFF == this) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[");
                sb.append(this.LIZJ);
                sb.append(", RESOLVED: ");
                sb.append(this.LJI);
                sb.append("]  type: ");
                sb.append(LJIIJJI(this.LJII));
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[");
            sb2.append(this.LIZJ);
            sb2.append(", RESOLVED: ");
            sb2.append(this.LJFF);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.LJI);
            sb2.append("] type: ");
            sb2.append(LJIIJJI(this.LJII));
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("{ ");
        sb3.append(this.LIZJ);
        sb3.append(" UNRESOLVED} type: ");
        sb3.append(LJIIJJI(this.LJII));
        return StringBuilderCache.release(sb3);
    }

    @Override // X.C2348151Gp8
    public final void LJ() {
        int i;
        C2348051Goy c2348051Goy;
        C2348051Goy c2348051Goy2;
        C2348051Goy c2348051Goy3;
        C2348051Goy c2348051Goy4;
        float f;
        float fLJIIJ;
        float f2;
        boolean z = true;
        if (this.LIZIZ == 1 || (i = this.LJII) == 4) {
            return;
        }
        C2348171GpA c2348171GpA = this.LJIIIZ;
        if (c2348171GpA != null) {
            if (c2348171GpA.LIZIZ != 1) {
                return;
            } else {
                this.LJ = this.LJIIJ * c2348171GpA.LIZJ;
            }
        }
        C2348171GpA c2348171GpA2 = this.LJIIJJI;
        if (c2348171GpA2 != null && c2348171GpA2.LIZIZ != 1) {
            return;
        }
        if (i == 1) {
            C2348051Goy c2348051Goy5 = this.LIZLLL;
            if (c2348051Goy5 != null) {
                if (c2348051Goy5.LIZIZ == 1) {
                    this.LJFF = c2348051Goy5.LJFF;
                    this.LJI = c2348051Goy5.LJI + this.LJ;
                } else {
                    return;
                }
            } else {
                this.LJFF = this;
                this.LJI = this.LJ;
            }
            LIZIZ();
            return;
        }
        if (i == 2) {
            C2348051Goy c2348051Goy6 = this.LIZLLL;
            if (c2348051Goy6 == null || c2348051Goy6.LIZIZ != 1 || (c2348051Goy3 = this.LJIIIIZZ) == null || (c2348051Goy4 = c2348051Goy3.LIZLLL) == null || c2348051Goy4.LIZIZ != 1) {
                return;
            }
            this.LJFF = c2348051Goy6.LJFF;
            c2348051Goy3.LJFF = c2348051Goy4.LJFF;
            ConstraintAnchor.Type type = this.LIZJ.LIZJ;
            ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
            int i2 = 0;
            if (type != type2 && type != ConstraintAnchor.Type.BOTTOM) {
                z = false;
                f = c2348051Goy4.LJI - c2348051Goy6.LJI;
            } else {
                f = c2348051Goy6.LJI - c2348051Goy4.LJI;
            }
            if (type != ConstraintAnchor.Type.LEFT && type != type2) {
                fLJIIJ = f - r6.LIZIZ.LJI();
                f2 = this.LIZJ.LIZIZ.LJJJJL;
            } else {
                fLJIIJ = f - r6.LIZIZ.LJIIJ();
                f2 = this.LIZJ.LIZIZ.LJJJJJL;
            }
            int iLIZIZ = this.LIZJ.LIZIZ();
            int iLIZIZ2 = this.LJIIIIZZ.LIZJ.LIZIZ();
            ConstraintAnchor constraintAnchor = this.LIZJ.LIZLLL;
            C2348051Goy c2348051Goy7 = this.LJIIIIZZ;
            if (constraintAnchor == c2348051Goy7.LIZJ.LIZLLL) {
                f2 = 0.5f;
                iLIZIZ2 = 0;
            } else {
                i2 = iLIZIZ;
            }
            float f3 = i2;
            float f4 = iLIZIZ2;
            float f5 = (fLJIIJ - f3) - f4;
            if (z) {
                c2348051Goy7.LJI = c2348051Goy7.LIZLLL.LJI + f4 + (f5 * f2);
                this.LJI = (this.LIZLLL.LJI - f3) - (f5 * (1.0f - f2));
            } else {
                this.LJI = this.LIZLLL.LJI + f3 + (f5 * f2);
                c2348051Goy7.LJI = (c2348051Goy7.LIZLLL.LJI - f4) - (f5 * (1.0f - f2));
            }
            LIZIZ();
            this.LJIIIIZZ.LIZIZ();
            return;
        }
        if (i == 3) {
            C2348051Goy c2348051Goy8 = this.LIZLLL;
            if (c2348051Goy8 == null || c2348051Goy8.LIZIZ != 1 || (c2348051Goy = this.LJIIIIZZ) == null || (c2348051Goy2 = c2348051Goy.LIZLLL) == null || c2348051Goy2.LIZIZ != 1) {
                return;
            }
            this.LJFF = c2348051Goy8.LJFF;
            c2348051Goy.LJFF = c2348051Goy2.LJFF;
            this.LJI = c2348051Goy8.LJI + this.LJ;
            c2348051Goy.LJI = c2348051Goy2.LJI + c2348051Goy.LJ;
            LIZIZ();
            this.LJIIIIZZ.LIZIZ();
            return;
        }
        if (i != 5) {
            return;
        }
        this.LIZJ.LIZIZ.LJIIZILJ();
    }

    public C2348051Goy(ConstraintAnchor constraintAnchor) {
        this.LIZJ = constraintAnchor;
    }

    public final void LJFF(C2348061Goz c2348061Goz) {
        SolverVariable solverVariable = this.LIZJ.LJIIIIZZ;
        C2348051Goy c2348051Goy = this.LJFF;
        if (c2348051Goy == null) {
            c2348061Goz.LIZLLL(solverVariable, (int) (this.LJI + 0.5f));
        } else {
            c2348061Goz.LJ(solverVariable, c2348061Goz.LJIIIZ(c2348051Goy.LIZJ), (int) (this.LJI + 0.5f), 6);
        }
    }

    public final void LJI(C2348051Goy c2348051Goy, int i) {
        this.LJII = 1;
        this.LIZLLL = c2348051Goy;
        this.LJ = i;
        c2348051Goy.LIZ(this);
    }

    public final void LJIIIIZZ(C2348051Goy c2348051Goy, int i) {
        this.LIZLLL = c2348051Goy;
        this.LJ = i;
        c2348051Goy.LIZ(this);
    }

    public final void LJIIJ(C2348051Goy c2348051Goy, float f) {
        int i = this.LIZIZ;
        if (i == 0 || (this.LJFF != c2348051Goy && this.LJI != f)) {
            this.LJFF = c2348051Goy;
            this.LJI = f;
            if (i == 1) {
                LIZJ();
            }
            LIZIZ();
        }
    }

    public final void LJII(C2348051Goy c2348051Goy, int i, C2348171GpA c2348171GpA) {
        this.LIZLLL = c2348051Goy;
        c2348051Goy.LIZ(this);
        this.LJIIIZ = c2348171GpA;
        this.LJIIJ = i;
        c2348171GpA.LIZ(this);
    }
}
