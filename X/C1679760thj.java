package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

/* renamed from: X.0thj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679760thj {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(FragmentActivity fragmentActivity, int i, int i2) {
        C1679780thl c1679780thl;
        C1681330tkG c1681330tkG;
        C1681330tkG c1681330tkG2;
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(fragmentActivity, null, true);
        if (viewModelProviderLIZIZ == null || (c1679780thl = (C1679780thl) viewModelProviderLIZIZ.get(C1679780thl.class)) == null || (c1681330tkG = c1679780thl.w) == null || !c1681330tkG.enableLongPress() || (c1681330tkG2 = c1679780thl.w) == null || !c1681330tkG2.LIZJ(i, i2)) {
            return false;
        }
        return true;
    }
}
