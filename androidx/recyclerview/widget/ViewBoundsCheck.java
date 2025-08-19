package androidx.recyclerview.widget;

import X.C2405441IzL;
import X.InterfaceC2405431IzK;
import android.view.View;

/* loaded from: classes50.dex */
public class ViewBoundsCheck {
    public final InterfaceC2405431IzK LIZ;
    public final C2405441IzL LIZIZ = new C2405441IzL();

    public ViewBoundsCheck(InterfaceC2405431IzK interfaceC2405431IzK) {
        this.LIZ = interfaceC2405431IzK;
    }

    public final boolean LIZ(View view) {
        C2405441IzL c2405441IzL = this.LIZIZ;
        int iLIZ = this.LIZ.LIZ();
        int iLIZJ = this.LIZ.LIZJ();
        int iLIZLLL = this.LIZ.LIZLLL(view);
        int iLIZIZ = this.LIZ.LIZIZ(view);
        c2405441IzL.LIZIZ = iLIZ;
        c2405441IzL.LIZJ = iLIZJ;
        c2405441IzL.LIZLLL = iLIZLLL;
        c2405441IzL.LJ = iLIZIZ;
        C2405441IzL c2405441IzL2 = this.LIZIZ;
        c2405441IzL2.LIZ = 24579;
        return c2405441IzL2.LIZ();
    }

    public View findOneViewWithinBoundFlags(int i, int i2, int i3, int i4) {
        int i5;
        int iLIZ = this.LIZ.LIZ();
        int iLIZJ = this.LIZ.LIZJ();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View childAt = this.LIZ.getChildAt(i);
            int iLIZLLL = this.LIZ.LIZLLL(childAt);
            int iLIZIZ = this.LIZ.LIZIZ(childAt);
            C2405441IzL c2405441IzL = this.LIZIZ;
            c2405441IzL.LIZIZ = iLIZ;
            c2405441IzL.LIZJ = iLIZJ;
            c2405441IzL.LIZLLL = iLIZLLL;
            c2405441IzL.LJ = iLIZIZ;
            if (i3 != 0) {
                c2405441IzL.LIZ = i3;
                if (c2405441IzL.LIZ()) {
                    return childAt;
                }
            }
            if (i4 != 0) {
                C2405441IzL c2405441IzL2 = this.LIZIZ;
                c2405441IzL2.LIZ = i4;
                if (c2405441IzL2.LIZ()) {
                    view = childAt;
                }
            }
            i += i5;
        }
        return view;
    }
}
