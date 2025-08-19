package androidx.constraintlayout.solver.widgets;

import X.C2348031Gow;
import X.C2348061Goz;
import X.C2348101Gp3;
import X.C2348171GpA;
import X.C2348191GpC;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;

/* loaded from: classes48.dex */
public class ConstraintWidget {
    public C2348171GpA LIZJ;
    public C2348171GpA LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIJ;
    public int LJIIJJI;
    public C2348031Gow LJIILL;
    public float LJIIZILJ;
    public final ConstraintAnchor LJIJ;
    public final ConstraintAnchor LJIJI;
    public final ConstraintAnchor LJIJJ;
    public final ConstraintAnchor LJIJJLI;
    public final ConstraintAnchor LJIL;
    public final ConstraintAnchor LJJ;
    public final ConstraintAnchor LJJI;
    public final ConstraintAnchor LJJIFFI;
    public final ConstraintAnchor[] LJJII;
    public final ArrayList<ConstraintAnchor> LJJIII;
    public final DimensionBehaviour[] LJJIIJ;
    public ConstraintWidget LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public float LJJIJ;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public int LJJIJIL;
    public int LJJIJL;
    public int LJJIJLIJ;
    public int LJJIL;
    public int LJJIZ;
    public int LJJJ;
    public int LJJJI;
    public int LJJJIL;
    public int LJJJJ;
    public int LJJJJI;
    public int LJJJJIZL;
    public int LJJJJJ;
    public float LJJJJJL;
    public float LJJJJL;
    public Object LJJJJLI;
    public int LJJJJLL;
    public String LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public int LJJJLZIJ;
    public int LJJJZ;
    public final float[] LJJL;
    public final ConstraintWidget[] LJJLI;
    public final ConstraintWidget[] LJJLIIIIJ;
    public int LIZ = -1;
    public int LIZIZ = -1;
    public final int[] LJI = new int[2];
    public float LJIIIZ = 1.0f;
    public float LJIIL = 1.0f;
    public int LJIILIIL = -1;
    public float LJIILJJIL = 1.0f;
    public final int[] LJIILLIIL = {UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE};

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public void LJIIZILJ() {
    }

    public boolean LIZIZ() {
        if (this.LJJJJLL != 8) {
            return true;
        }
        return false;
    }

    public final int LJI() {
        if (this.LJJJJLL == 8) {
            return 0;
        }
        return this.LJJIIZI;
    }

    public final C2348171GpA LJIIIIZZ() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new C2348171GpA();
        }
        return this.LIZLLL;
    }

    public final C2348171GpA LJIIIZ() {
        if (this.LIZJ == null) {
            this.LIZJ = new C2348171GpA();
        }
        return this.LIZJ;
    }

    public final int LJIIJ() {
        if (this.LJJJJLL == 8) {
            return 0;
        }
        return this.LJJIIZ;
    }

    public void LJIILL() {
        int i = 0;
        do {
            this.LJJII[i].LIZ.LJIIIZ();
            i++;
        } while (i < 6);
    }

    public void LJJ() {
        int i = this.LJJIJIIJIL;
        int i2 = this.LJJIJIL;
        this.LJJIL = i;
        this.LJJIZ = i2;
    }

    public final boolean LJIILIIL() {
        if (this.LJIJ.LIZ.LIZIZ == 1 && this.LJIJJ.LIZ.LIZIZ == 1 && this.LJIJI.LIZ.LIZIZ == 1 && this.LJIJJLI.LIZ.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        String strRelease = "";
        sb.append("");
        if (this.LJJJJZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("id: ");
            sb2.append(this.LJJJJZ);
            sb2.append(" ");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append("(");
        sb.append(this.LJJIJIIJIL);
        sb.append(", ");
        sb.append(this.LJJIJIL);
        sb.append(") - (");
        sb.append(this.LJJIIZ);
        sb.append(" x ");
        sb.append(this.LJJIIZI);
        sb.append(") wrap: (");
        sb.append(this.LJJJJIZL);
        sb.append(" x ");
        sb.append(this.LJJJJJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.LJIJ = constraintAnchor;
        ConstraintAnchor constraintAnchor2 = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.LJIJI = constraintAnchor2;
        ConstraintAnchor constraintAnchor3 = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.LJIJJ = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.LJIJJLI = constraintAnchor4;
        ConstraintAnchor constraintAnchor5 = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.LJIL = constraintAnchor5;
        ConstraintAnchor constraintAnchor6 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.LJJ = constraintAnchor6;
        ConstraintAnchor constraintAnchor7 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.LJJI = constraintAnchor7;
        ConstraintAnchor constraintAnchor8 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.LJJIFFI = constraintAnchor8;
        this.LJJII = new ConstraintAnchor[]{constraintAnchor, constraintAnchor3, constraintAnchor2, constraintAnchor4, constraintAnchor5, constraintAnchor8};
        ArrayList<ConstraintAnchor> arrayList = new ArrayList<>();
        this.LJJIII = arrayList;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.LJJIIJ = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.LJJIIJZLJL = null;
        this.LJJIIZ = 0;
        this.LJJIIZI = 0;
        this.LJJIJ = 0.0f;
        this.LJJIJIIJI = -1;
        this.LJJIJIIJIL = 0;
        this.LJJIJIL = 0;
        this.LJJIJL = 0;
        this.LJJIJLIJ = 0;
        this.LJJIL = 0;
        this.LJJIZ = 0;
        this.LJJJ = 0;
        this.LJJJI = 0;
        this.LJJJIL = 0;
        this.LJJJJJL = 0.5f;
        this.LJJJJL = 0.5f;
        this.LJJJJLL = 0;
        this.LJJJJZ = null;
        this.LJJJJZI = false;
        this.LJJJLIIL = false;
        this.LJJJLL = false;
        this.LJJJLZIJ = 0;
        this.LJJJZ = 0;
        this.LJJL = new float[]{-1.0f, -1.0f};
        this.LJJLI = new ConstraintWidget[]{null, null};
        this.LJJLIIIIJ = new ConstraintWidget[]{null, null};
        arrayList.add(constraintAnchor);
        arrayList.add(constraintAnchor2);
        arrayList.add(constraintAnchor3);
        arrayList.add(constraintAnchor4);
        arrayList.add(constraintAnchor6);
        arrayList.add(constraintAnchor7);
        arrayList.add(constraintAnchor8);
        arrayList.add(constraintAnchor5);
    }

    public void LJIILJJIL() {
        this.LJIJ.LIZLLL();
        this.LJIJI.LIZLLL();
        this.LJIJJ.LIZLLL();
        this.LJIJJLI.LIZLLL();
        this.LJIL.LIZLLL();
        this.LJJ.LIZLLL();
        this.LJJI.LIZLLL();
        this.LJJIFFI.LIZLLL();
        this.LJJIIJZLJL = null;
        this.LJIIZILJ = 0.0f;
        this.LJJIIZ = 0;
        this.LJJIIZI = 0;
        this.LJJIJ = 0.0f;
        this.LJJIJIIJI = -1;
        this.LJJIJIIJIL = 0;
        this.LJJIJIL = 0;
        this.LJJIL = 0;
        this.LJJIZ = 0;
        this.LJJJ = 0;
        this.LJJJI = 0;
        this.LJJJIL = 0;
        this.LJJJJ = 0;
        this.LJJJJI = 0;
        this.LJJJJIZL = 0;
        this.LJJJJJ = 0;
        this.LJJJJJL = 0.5f;
        this.LJJJJL = 0.5f;
        DimensionBehaviour[] dimensionBehaviourArr = this.LJJIIJ;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.LJJJJLI = null;
        this.LJJJJLL = 0;
        this.LJJJLZIJ = 0;
        this.LJJJZ = 0;
        float[] fArr = this.LJJL;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.LIZ = -1;
        this.LIZIZ = -1;
        int[] iArr = this.LJIILLIIL;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJIIIZ = 1.0f;
        this.LJIIL = 1.0f;
        this.LJIIIIZZ = UserPublishActiveness.INVALID_VALUE;
        this.LJIIJJI = UserPublishActiveness.INVALID_VALUE;
        this.LJII = 0;
        this.LJIIJ = 0;
        this.LJIILIIL = -1;
        this.LJIILJJIL = 1.0f;
        C2348171GpA c2348171GpA = this.LIZJ;
        if (c2348171GpA != null) {
            c2348171GpA.LJFF();
        }
        C2348171GpA c2348171GpA2 = this.LIZLLL;
        if (c2348171GpA2 != null) {
            c2348171GpA2.LJFF();
        }
        this.LJIILL = null;
        this.LJJJJZI = false;
        this.LJJJLIIL = false;
        this.LJJJLL = false;
    }

    public final void LJIJ(int i) {
        this.LJJIIZI = i;
        int i2 = this.LJJJJI;
        if (i < i2) {
            this.LJJIIZI = i2;
        }
    }

    public final void LJIJI(DimensionBehaviour dimensionBehaviour) {
        this.LJJIIJ[0] = dimensionBehaviour;
        if (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
            LJIL(this.LJJJJIZL);
        }
    }

    public final void LJIJJLI(DimensionBehaviour dimensionBehaviour) {
        this.LJJIIJ[1] = dimensionBehaviour;
        if (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
            LJIJ(this.LJJJJJ);
        }
    }

    public final void LJIL(int i) {
        this.LJJIIZ = i;
        int i2 = this.LJJJJ;
        if (i < i2) {
            this.LJJIIZ = i2;
        }
    }

    public final void LJ(C2348061Goz c2348061Goz) {
        c2348061Goz.LJIIIZ(this.LJIJ);
        c2348061Goz.LJIIIZ(this.LJIJI);
        c2348061Goz.LJIIIZ(this.LJIJJ);
        c2348061Goz.LJIIIZ(this.LJIJJLI);
        if (this.LJJJIL > 0) {
            c2348061Goz.LJIIIZ(this.LJIL);
        }
    }

    public final int LJII(int i) {
        if (i == 0) {
            return LJIIJ();
        }
        if (i == 1) {
            return LJI();
        }
        return 0;
    }

    public final boolean LJIIL(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i2 = i * 2;
        ConstraintAnchor[] constraintAnchorArr = this.LJJII;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i2];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.LIZLLL;
        if (constraintAnchor4 != null && constraintAnchor4.LIZLLL != constraintAnchor3 && (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i2 + 1]).LIZLLL) != null && constraintAnchor2.LIZLLL == constraintAnchor) {
            return true;
        }
        return false;
    }

    public void LJIILLIIL(C2348191GpC c2348191GpC) {
        this.LJIJ.LJ();
        this.LJIJI.LJ();
        this.LJIJJ.LJ();
        this.LJIJJLI.LJ();
        this.LJIL.LJ();
        this.LJJIFFI.LJ();
        this.LJJ.LJ();
        this.LJJI.LJ();
    }

    public ConstraintAnchor LJFF(ConstraintAnchor.Type type) {
        switch (C2348101Gp3.LIZ[type.ordinal()]) {
            case 1:
                return this.LJIJ;
            case 2:
                return this.LJIJI;
            case 3:
                return this.LJIJJ;
            case 4:
                return this.LJIJJLI;
            case 5:
                return this.LJIL;
            case 6:
                return this.LJJIFFI;
            case 7:
                return this.LJJ;
            case 8:
                return this.LJJI;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public void LJJI(C2348061Goz c2348061Goz) {
        int i;
        int i2;
        ConstraintAnchor constraintAnchor = this.LJIJ;
        c2348061Goz.getClass();
        int iLJIIL = C2348061Goz.LJIIL(constraintAnchor);
        int iLJIIL2 = C2348061Goz.LJIIL(this.LJIJI);
        int iLJIIL3 = C2348061Goz.LJIIL(this.LJIJJ);
        int iLJIIL4 = C2348061Goz.LJIIL(this.LJIJJLI);
        int i3 = iLJIIL4 - iLJIIL2;
        if (iLJIIL3 - iLJIIL < 0 || i3 < 0 || iLJIIL == Integer.MIN_VALUE || iLJIIL == Integer.MAX_VALUE || iLJIIL2 == Integer.MIN_VALUE || iLJIIL2 == Integer.MAX_VALUE || iLJIIL3 == Integer.MIN_VALUE || iLJIIL3 == Integer.MAX_VALUE || iLJIIL4 == Integer.MIN_VALUE || iLJIIL4 == Integer.MAX_VALUE) {
            iLJIIL = 0;
            iLJIIL2 = 0;
            iLJIIL3 = 0;
            iLJIIL4 = 0;
        }
        int i4 = iLJIIL3 - iLJIIL;
        int i5 = iLJIIL4 - iLJIIL2;
        this.LJJIJIIJIL = iLJIIL;
        this.LJJIJIL = iLJIIL2;
        if (this.LJJJJLL == 8) {
            this.LJJIIZ = 0;
            this.LJJIIZI = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.LJJIIJ;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i4 < (i2 = this.LJJIIZ)) {
            i4 = i2;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i5 < (i = this.LJJIIZI)) {
            i5 = i;
        }
        this.LJJIIZ = i4;
        this.LJJIIZI = i5;
        int i6 = this.LJJJJI;
        if (i5 < i6) {
            this.LJJIIZI = i6;
        }
        int i7 = this.LJJJJ;
        if (i4 < i7) {
            this.LJJIIZ = i7;
        }
        this.LJJJLIIL = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ(int r16) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.LIZJ(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(X.C2348061Goz r63) {
        /*
            Method dump skipped, instructions count: 1141
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.LIZ(X.1Goz):void");
    }

    public void LJIJJ(int i, int i2) {
        this.LJJJ = i;
        this.LJJJI = i2;
    }

    public final void LJIIJJI(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        LJFF(type).LIZ(constraintWidget.LJFF(type2), i, i2, ConstraintAnchor.Strength.STRONG, 0, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016c A[PHI: r9
      0x016c: PHI (r9v14 boolean) = (r9v17 boolean), (r9v17 boolean), (r9v18 boolean) binds: [B:99:0x0164, B:84:0x0135, B:81:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010e A[PHI: r9 r24
      0x010e: PHI (r9v17 boolean) = (r9v18 boolean), (r9v22 boolean) binds: [B:81:0x010c, B:106:0x0178] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r24v1 int) = (r24v2 int), (r24v3 int) binds: [B:81:0x010c, B:106:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0142 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0144 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C2348061Goz r28, boolean r29, androidx.constraintlayout.solver.SolverVariable r30, androidx.constraintlayout.solver.SolverVariable r31, androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour r32, boolean r33, androidx.constraintlayout.solver.widgets.ConstraintAnchor r34, androidx.constraintlayout.solver.widgets.ConstraintAnchor r35, int r36, int r37, int r38, int r39, float r40, boolean r41, boolean r42, int r43, int r44, int r45, float r46, boolean r47) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.LIZLLL(X.1Goz, boolean, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.solver.widgets.ConstraintAnchor, androidx.constraintlayout.solver.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, int, int, int, float, boolean):void");
    }
}
