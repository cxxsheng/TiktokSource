package androidx.compose.ui.graphics.vector;

import X.AbstractC19916112pQ;
import X.C0EUY;
import X.C0F22;
import X.C0F4U;
import X.C0F8Z;
import X.C0FB6;
import X.C0FBA;
import X.C0FJY;
import X.C19916012pP;
import X.C19916312pS;
import X.C372470EcE;
import X.C389950FAo;
import X.InterfaceC388360F4l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class GroupComponent extends C0FB6 {
    public float[] LIZIZ;
    public final List<C0FB6> LIZJ = new ArrayList();
    public boolean LIZLLL = true;
    public long LJ;
    public List<? extends AbstractC19916112pQ> LJFF;
    public boolean LJI;
    public C0FJY LJII;
    public Function1<? super C0FB6, Unit> LJIIIIZZ;
    public final Function1<C0FB6, Unit> LJIIIZ;
    public String LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public float LJIILLIIL;
    public float LJIIZILJ;
    public boolean LJIJ;

    @Override // X.C0FB6
    public final Function1<C0FB6, Unit> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public GroupComponent() {
        int i = C0FBA.LJIIIIZZ;
        this.LJ = C0FBA.LJII;
        this.LJFF = C19916312pS.LIZ;
        this.LJI = true;
        this.LJIIIZ = new ALambdaS892S0100000_8(this, 59);
        this.LJIIJ = "";
        this.LJIILJJIL = 1.0f;
        this.LJIILL = 1.0f;
        this.LJIJ = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.LJIIJ);
        ArrayList arrayList = (ArrayList) this.LIZJ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            sb.append("\t");
            sb.append(obj.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override // X.C0FB6
    public final void LIZLLL(Function1<? super C0FB6, Unit> function1) {
        this.LJIIIIZZ = function1;
    }

    public final void LJFF(long j) {
        if (!this.LIZLLL) {
            return;
        }
        long j2 = C0FBA.LJII;
        if (j != j2) {
            long j3 = this.LJ;
            if (j3 == j2) {
                this.LJ = j;
                return;
            }
            List<AbstractC19916112pQ> list = C19916312pS.LIZ;
            if (C0FBA.LJI(j3) == C0FBA.LJI(j) && C0FBA.LJFF(j3) == C0FBA.LJFF(j) && C0FBA.LIZLLL(j3) == C0FBA.LIZLLL(j)) {
                return;
            }
            this.LIZLLL = false;
            this.LJ = j2;
        }
    }

    public final void LJI(C0FB6 c0fb6) {
        if (c0fb6 instanceof PathComponent) {
            PathComponent pathComponent = (PathComponent) c0fb6;
            C0F22 c0f22 = pathComponent.LIZIZ;
            if (this.LIZLLL && c0f22 != null) {
                if (c0f22 instanceof C0F4U) {
                    LJFF(((C0F4U) c0f22).LIZIZ);
                } else {
                    this.LIZLLL = false;
                    this.LJ = C0FBA.LJII;
                }
            }
            C0F22 c0f222 = pathComponent.LJI;
            if (this.LIZLLL && c0f222 != null) {
                if (c0f222 instanceof C0F4U) {
                    LJFF(((C0F4U) c0f222).LIZIZ);
                    return;
                } else {
                    this.LIZLLL = false;
                    this.LJ = C0FBA.LJII;
                    return;
                }
            }
            return;
        }
        if (!(c0fb6 instanceof GroupComponent)) {
            return;
        }
        GroupComponent groupComponent = (GroupComponent) c0fb6;
        if (groupComponent.LIZLLL && this.LIZLLL) {
            LJFF(groupComponent.LJ);
        } else {
            this.LIZLLL = false;
            this.LJ = C0FBA.LJII;
        }
    }

    @Override // X.C0FB6
    public final void LIZ(InterfaceC388360F4l interfaceC388360F4l) {
        if (this.LJIJ) {
            float[] fArrLIZ = this.LIZIZ;
            if (fArrLIZ == null) {
                fArrLIZ = C0EUY.LIZ();
                this.LIZIZ = fArrLIZ;
            } else {
                C0EUY.LJ(fArrLIZ);
            }
            C0EUY.LJIIIIZZ(fArrLIZ, this.LJIIL + this.LJIILLIIL, this.LJIILIIL + this.LJIIZILJ);
            C0EUY.LJFF(this.LJIIJJI, fArrLIZ);
            C0EUY.LJI(this.LJIILJJIL, this.LJIILL, 1.0f, fArrLIZ);
            C0EUY.LJIIIIZZ(fArrLIZ, -this.LJIIL, -this.LJIILIIL);
            this.LJIJ = false;
        }
        if (this.LJI) {
            if (!this.LJFF.isEmpty()) {
                C0FJY c0fjyLIZ = this.LJII;
                if (c0fjyLIZ == null) {
                    c0fjyLIZ = C0F8Z.LIZ();
                    this.LJII = c0fjyLIZ;
                }
                C19916012pP.LIZIZ(this.LJFF, c0fjyLIZ);
            }
            this.LJI = false;
        }
        C389950FAo c389950FAoLJJIJ = interfaceC388360F4l.LJJIJ();
        long jLIZIZ = c389950FAoLJJIJ.LIZIZ();
        c389950FAoLJJIJ.getCanvas().save();
        C372470EcE c372470EcE = c389950FAoLJJIJ.LIZ;
        float[] fArr = this.LIZIZ;
        if (fArr != null) {
            c372470EcE.LJ(fArr);
        }
        C0FJY c0fjy = this.LJII;
        if ((!this.LJFF.isEmpty()) && c0fjy != null) {
            c372470EcE.LIZ(c0fjy, 1);
        }
        ArrayList arrayList = (ArrayList) this.LIZJ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((C0FB6) arrayList.get(i)).LIZ(interfaceC388360F4l);
        }
        c389950FAoLJJIJ.getCanvas().restore();
        c389950FAoLJJIJ.LIZ(jLIZIZ);
    }

    public final void LJ(int i, C0FB6 c0fb6) {
        if (i < ((ArrayList) this.LIZJ).size()) {
            ((ArrayList) this.LIZJ).set(i, c0fb6);
        } else {
            ((ArrayList) this.LIZJ).add(c0fb6);
        }
        LJI(c0fb6);
        c0fb6.LIZLLL(this.LJIIIZ);
        LIZJ();
    }
}
