package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0Uyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794060Uyf {
    public static C787530Uo8 LIZ(Fragment fragment) {
        if (fragment.getActivity() != null) {
            return (C787530Uo8) ViewModelProviders.of(fragment).get("nearby_c2_live", C787530Uo8.class);
        }
        return null;
    }
}
