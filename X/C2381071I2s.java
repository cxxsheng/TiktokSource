package X;

import android.view.View;
import com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp;

/* renamed from: X.1I2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381071I2s {
    public final /* synthetic */ MomentPageShareAnimServiceImp LIZ;

    public C2381071I2s(MomentPageShareAnimServiceImp momentPageShareAnimServiceImp) {
        this.LIZ = momentPageShareAnimServiceImp;
    }

    public final void LIZ(boolean z, boolean z2) {
        InterfaceC2381131I2y interfaceC2381131I2y;
        C1404380mXZ c1404380mXZLJJJLZIJ;
        this.LIZ.LJI = false;
        InterfaceC2381091I2u interfaceC2381091I2u = this.LIZ.LIZJ;
        if (interfaceC2381091I2u != null && (c1404380mXZLJJJLZIJ = interfaceC2381091I2u.LJJJLZIJ(z2)) != null) {
            c1404380mXZLJJJLZIJ.LIZ();
        }
        InterfaceC2381091I2u interfaceC2381091I2u2 = this.LIZ.LIZJ;
        if (interfaceC2381091I2u2 != null) {
            interfaceC2381091I2u2.LJJLIIIIJ(z);
        }
        if (!z && (interfaceC2381131I2y = this.LIZ.LIZLLL) != null) {
            interfaceC2381131I2y.LIZ();
        }
    }

    public final void LIZIZ(boolean z, boolean z2) {
        InterfaceC2381131I2y interfaceC2381131I2y;
        C1404380mXZ c1404380mXZLJJJLZIJ;
        this.LIZ.LJI = false;
        InterfaceC2381091I2u interfaceC2381091I2u = this.LIZ.LIZJ;
        if (interfaceC2381091I2u != null && (c1404380mXZLJJJLZIJ = interfaceC2381091I2u.LJJJLZIJ(z2)) != null) {
            c1404380mXZLJJJLZIJ.LIZ();
        }
        InterfaceC2381091I2u interfaceC2381091I2u2 = this.LIZ.LIZJ;
        if (interfaceC2381091I2u2 != null) {
            interfaceC2381091I2u2.LJJLJ();
        }
        if (!z && (interfaceC2381131I2y = this.LIZ.LIZLLL) != null) {
            interfaceC2381131I2y.LIZ();
        }
    }

    public final void LIZJ(boolean z, boolean z2) {
        C1404380mXZ c1404380mXZLJJJLZIJ;
        if (!z) {
            InterfaceC2381091I2u interfaceC2381091I2u = this.LIZ.LIZJ;
            if (interfaceC2381091I2u != null) {
                interfaceC2381091I2u.LJJLIIIJLLLLLLLZ();
            }
            InterfaceC2381131I2y interfaceC2381131I2y = this.LIZ.LIZLLL;
            if (interfaceC2381131I2y != null) {
                interfaceC2381131I2y.onPrepare();
            }
        }
        InterfaceC2381091I2u interfaceC2381091I2u2 = this.LIZ.LIZJ;
        if (interfaceC2381091I2u2 != null && (c1404380mXZLJJJLZIJ = interfaceC2381091I2u2.LJJJLZIJ(z2)) != null) {
            View view = c1404380mXZLJJJLZIJ.LIZ;
            if (view != null) {
                view.setTransitionName("moment_skyline_transitionName_content");
            }
            View view2 = c1404380mXZLJJJLZIJ.LIZIZ;
            if (view2 != null) {
                view2.setTransitionName("moment_skyline_transitionName_avatar");
            }
            View view3 = c1404380mXZLJJJLZIJ.LIZJ;
            if (view3 != null) {
                view3.setTransitionName("moment_skyline_transitionName_page");
            }
        }
    }
}
