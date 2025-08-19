package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

/* renamed from: X.08OV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OV {
    public static C1673740tY1 LIZ(Fragment fragment, int i) {
        boolean z;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, z);
        if (viewModelProviderLIZ == null) {
            return null;
        }
        return (C1673740tY1) viewModelProviderLIZ.get(C1673740tY1.class);
    }
}
