package androidx.constraintlayout.solver.widgets;

import X.C2348051Goy;
import androidx.constraintlayout.solver.SolverVariable;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes48.dex */
public final class ConstraintAnchor {
    public final ConstraintWidget LIZIZ;
    public final Type LIZJ;
    public ConstraintAnchor LIZLLL;
    public SolverVariable LJIIIIZZ;
    public final C2348051Goy LIZ = new C2348051Goy(this);
    public int LJ = 0;
    public int LJFF = -1;
    public Strength LJI = Strength.NONE;
    public int LJII = 0;

    /* loaded from: classes13.dex */
    public enum ConnectionType {
        RELAXED,
        STRICT
    }

    public enum Strength {
        NONE,
        STRONG,
        WEAK
    }

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public final boolean LIZJ() {
        if (this.LIZLLL != null) {
            return true;
        }
        return false;
    }

    public final int LIZIZ() {
        ConstraintAnchor constraintAnchor;
        if (this.LIZIZ.LJJJJLL == 8) {
            return 0;
        }
        int i = this.LJFF;
        if (i > -1 && (constraintAnchor = this.LIZLLL) != null && constraintAnchor.LIZIZ.LJJJJLL == 8) {
            return i;
        }
        return this.LJ;
    }

    public final void LIZLLL() {
        this.LIZLLL = null;
        this.LJ = 0;
        this.LJFF = -1;
        this.LJI = Strength.STRONG;
        this.LJII = 0;
        this.LIZ.LJIIIZ();
    }

    public final void LJ() {
        SolverVariable solverVariable = this.LJIIIIZZ;
        if (solverVariable == null) {
            this.LJIIIIZZ = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable.LIZJ();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.LJJJJZ);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.LIZJ.toString());
        return StringBuilderCache.release(sb);
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.LIZIZ = constraintWidget;
        this.LIZJ = type;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r6.LIZIZ.LJJJIL <= 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        if (r2 != androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_Y) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007e, code lost:
    
        if (r2 != androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_X) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
    
        if (r2 != androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_Y) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0090, code lost:
    
        if (r3 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(androidx.constraintlayout.solver.widgets.ConstraintAnchor r7, int r8, int r9, androidx.constraintlayout.solver.widgets.ConstraintAnchor.Strength r10, int r11, boolean r12) {
        /*
            r6 = this;
            r5 = 1
            r1 = 0
            if (r7 != 0) goto L14
            r0 = 0
            r6.LIZLLL = r0
            r6.LJ = r1
            r0 = -1
            r6.LJFF = r0
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Strength r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Strength.NONE
            r6.LJI = r0
            r0 = 2
            r6.LJII = r0
            return r5
        L14:
            if (r12 != 0) goto L2c
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r2 = r7.LIZJ
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r4 = r6.LIZJ
            if (r2 != r4) goto L3c
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.BASELINE
            if (r4 != r0) goto L2c
            androidx.constraintlayout.solver.widgets.ConstraintWidget r0 = r7.LIZIZ
            int r0 = r0.LJJJIL
            if (r0 <= 0) goto L92
            androidx.constraintlayout.solver.widgets.ConstraintWidget r0 = r6.LIZIZ
            int r0 = r0.LJJJIL
            if (r0 <= 0) goto L92
        L2c:
            r6.LIZLLL = r7
            if (r8 <= 0) goto L39
            r6.LJ = r8
        L32:
            r6.LJFF = r9
            r6.LJI = r10
            r6.LJII = r11
            return r5
        L39:
            r6.LJ = r1
            goto L32
        L3c:
            int[] r3 = X.C2348131Gp6.LIZ
            int r0 = r4.ordinal()
            r0 = r3[r0]
            switch(r0) {
                case 1: goto L83;
                case 2: goto L6b;
                case 3: goto L6b;
                case 4: goto L53;
                case 5: goto L53;
                case 6: goto L92;
                case 7: goto L92;
                case 8: goto L92;
                case 9: goto L92;
                default: goto L47;
            }
        L47:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = r6.LIZJ
            java.lang.String r0 = r0.name()
            r1.<init>(r0)
            throw r1
        L53:
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.TOP
            if (r2 == r0) goto L69
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.BOTTOM
            if (r2 == r0) goto L69
            r3 = 0
        L5c:
            androidx.constraintlayout.solver.widgets.ConstraintWidget r0 = r7.LIZIZ
            boolean r0 = r0 instanceof X.C2348021Gov
            if (r0 == 0) goto L90
            if (r3 != 0) goto L2c
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_Y
            if (r2 != r0) goto L92
            goto L2c
        L69:
            r3 = 1
            goto L5c
        L6b:
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.LEFT
            if (r2 == r0) goto L81
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.RIGHT
            if (r2 == r0) goto L81
            r3 = 0
        L74:
            androidx.constraintlayout.solver.widgets.ConstraintWidget r0 = r7.LIZIZ
            boolean r0 = r0 instanceof X.C2348021Gov
            if (r0 == 0) goto L90
            if (r3 != 0) goto L2c
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_X
            if (r2 != r0) goto L92
            goto L2c
        L81:
            r3 = 1
            goto L74
        L83:
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.BASELINE
            if (r2 == r0) goto L92
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_X
            if (r2 == r0) goto L92
            androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_Y
            if (r2 == r0) goto L92
            goto L2c
        L90:
            if (r3 != 0) goto L2c
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintAnchor.LIZ(androidx.constraintlayout.solver.widgets.ConstraintAnchor, int, int, androidx.constraintlayout.solver.widgets.ConstraintAnchor$Strength, int, boolean):boolean");
    }
}
