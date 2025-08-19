package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* renamed from: X.1E9E, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E9E implements InterfaceC2280901E9l {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final /* synthetic */ FragmentManager LIZLLL;

    @Override // X.InterfaceC2280901E9l
    public final boolean LIZ(ArrayList<C2280761E8x> arrayList, ArrayList<Boolean> arrayList2) {
        Fragment fragment = this.LIZLLL.mPrimaryNav;
        if (fragment != null && this.LIZIZ < 0 && this.LIZ == null && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return false;
        }
        return this.LIZLLL.popBackStackState(arrayList, arrayList2, this.LIZ, this.LIZIZ, this.LIZJ);
    }

    public C1E9E(FragmentManager fragmentManager, String str, int i, int i2) {
        this.LIZLLL = fragmentManager;
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
