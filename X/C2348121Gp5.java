package X;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import java.util.ArrayList;

/* renamed from: X.1Gp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348121Gp5 {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final ArrayList<C2348161Gp9> LJ = new ArrayList<>();

    public C2348121Gp5(C2347971Goq c2347971Goq) {
        this.LIZ = c2347971Goq.LJJIJIIJIL;
        this.LIZIZ = c2347971Goq.LJJIJIL;
        this.LIZJ = c2347971Goq.LJIIJ();
        this.LIZLLL = c2347971Goq.LJI();
        ArrayList<ConstraintAnchor> arrayList = c2347971Goq.LJJIII;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.LJ.add(new C2348161Gp9(arrayList.get(i)));
        }
    }
}
